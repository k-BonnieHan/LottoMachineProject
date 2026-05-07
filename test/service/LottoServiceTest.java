package service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import domain.LottoNumber;
import domain.LottoNumbers;
import domain.LottoWinningResult;
import domain.RankEnum;
import domain.WinningNumbers;
import dto.LottoBuyDto;

class LottoServiceTest {

	private LottoService lottoService;

	@BeforeEach
	void setUp() {
		lottoService = new LottoService();
	}

	@Test
	@DisplayName("로또 구매 서비스(수량, 잔돈, 티켓 발행) 통합 검증")
	void testBuyTickets() throws Exception {
		// 1. 정상 케이스 (14,500원 구매 시 14장 발행 확인)
		BigDecimal amount = new BigDecimal("14500");
		LottoBuyDto result = lottoService.buyTickets(amount);

		assertAll(() -> assertEquals(14, result.getCount(), "구매 수량이 14개여야 합니다."),
				() -> assertEquals(500, result.getChanges(), "잔돈이 500원이어야 합니다."),
				() -> assertEquals(14, result.getTickets().size(), "실제 발행된 티켓 수도 14개여야 합니다."));

		// 2. 예외 케이스: 0원 혹은 1,000원 미만
		assertAll(() -> assertThrows(Exception.class, () -> lottoService.buyTickets(BigDecimal.ZERO)),
				() -> assertThrows(Exception.class, () -> lottoService.buyTickets(new BigDecimal("999"))));
	}

	@Test
	@DisplayName("당첨 결과 객체(LottoWinningResult) 판별 로직 검증")
	void testGetLottoRank_WithWinningResult() {
		// 1. 당첨 번호 설정 (1~6, 보너스 7)
		WinningNumbers winningNumbers = new WinningNumbers(Arrays.asList(1, 2, 3, 4, 5, 6), 7);

		List<LottoNumbers> myLottos = new ArrayList<>();
		myLottos.add(new LottoNumbers(convertToLottoNumbers(Arrays.asList(1, 2, 3, 4, 5, 6)))); // 1등
		myLottos.add(new LottoNumbers(convertToLottoNumbers(Arrays.asList(1, 2, 3, 4, 5, 7)))); // 2등
		myLottos.add(new LottoNumbers(convertToLottoNumbers(Arrays.asList(20, 21, 22, 23, 24, 25)))); // 꽝

		LottoBuyDto buyDto = new LottoBuyDto(myLottos, 3, 0);

		// 실행: 이제 Map이 아닌 LottoWinningResult 객체를 반환받음
		LottoWinningResult result = lottoService.getLottoRank(buyDto, winningNumbers);

		// 검증: 객체의 getCount(int 반환) 메서드로 안전하게 검증
		assertAll(() -> assertEquals(1, result.getCount(RankEnum.FIRST), "1등 당첨 수가 일치해야 합니다."),
				() -> assertEquals(1, result.getCount(RankEnum.SECOND), "2등 당첨 수가 일치해야 합니다."),
				() -> assertEquals(1, result.getCount(RankEnum.MISS), "꽝 개수가 일치해야 합니다."));
	}

//	@Test
//	@DisplayName("수익률 계산 및 결과 문구(손해/수익/본전) 통합 검증")
//	void testGetWinningStatistics_WithOpinion() {
//	    // 1. 손해 케이스 (10,000원 구매, 당첨 없음 -> 수익률 0.0)
//	    LottoWinningResult looseResult = new LottoWinningResult();
//	    LottoStatisticsDto looseDto = lottoService.getWinningStatistics(looseResult, new BigDecimal("10000"));
//
//	    assertAll(
//	        () -> assertEquals(0.0, looseDto.getYield(), "수익률은 0.0이어야 합니다."),
//	        () -> assertEquals("(기준이 1이기 때문에 결과적으로 손해라는 의미임)", 
//	                           lottoService.getOpinion(looseDto.getYield()), "손해 문구가 일치해야 합니다.")
//	    );
//
//	    // 2. 수익 케이스 (1,000원 구매, 5등 1개 당첨 -> 수익률 5.0)
//	    LottoWinningResult winResult = new LottoWinningResult();
//	    winResult.add(RankEnum.FIFTH);
//	    LottoStatisticsDto winDto = lottoService.getWinningStatistics(winResult, new BigDecimal("1000"));
//
//	    assertAll(
//	        () -> assertEquals(5.0, winDto.getYield(), "수익률은 5.0이어야 합니다."),
//	        () -> assertEquals("(기준이 1이기 때문에 수익이라는 의미임)", 
//	                           lottoService.getOpinion(winDto.getYield()), "수익 문구가 일치해야 합니다.")
//	    );
//
//	    // 3. 본전 케이스 (5,000원 구매, 5등 1개 당첨 -> 수익률 1.0)
//	    LottoWinningResult evenResult = new LottoWinningResult();
//	    evenResult.add(RankEnum.FIFTH);
//	    LottoStatisticsDto evenDto = lottoService.getWinningStatistics(evenResult, new BigDecimal("5000"));
//
//	    assertAll(
//	        () -> assertEquals(1.0, evenDto.getYield(), "수익률은 1.0이어야 합니다."),
//	        () -> assertEquals("(기준이 1이기 때문에 본전이라는 의미임)", 
//	                           lottoService.getOpinion(evenDto.getYield()), "본전 문구가 일치해야 합니다.")
//	    );
//	}

	/**
	 * List<Integer> -> List<LottoNumber> 변환 헬퍼 메서드
	 */
	private List<LottoNumber> convertToLottoNumbers(List<Integer> numbers) {
		return numbers.stream().map(LottoNumber::new).collect(java.util.stream.Collectors.toList());
	}

//	@Test
//	private void mapTest() {
//		Map<String, Object> map1 = new HashMap<String, Object>();
//		map1.put("name", "a");
//		map1.put("address", "123123");
//
//		Map<String, Object> map2 = new HashMap<String, Object>();
//		map2.put("name", "a");
//		map2.put("address", "234234");
//
//		boolean isEqual = map1.get("name").equals(map2.get("name"));
//		if (isEqual) {
//			System.out.print("하나하나 호출해서 비교하는 방식 ::" + isEqual);
//		}
//
//		MapClass mapClass1 = new MapClass(map1);
//		MapClass mapClass2 = new MapClass(map2);
//
//		boolean isEqualNew = mapClass1.equals(mapClass2);
//		System.out.print("객체 생성 후 내부 equals로 비교하는 방식 ::" + isEqualNew);
//		
//		boolean isSameName = mapClass1.isSameName(mapClass2);
//		System.out.print("비교 2개이상 일때 첫번째 객체::" + isSameName);
//		boolean isSameAddress = mapClass1.isSameAddress(mapClass2);
//		System.out.print("비교 2개이상 일때 두번째 객체::" + isSameAddress);
//
//	}

	@Test
    @DisplayName("MapClass 개별 속성 및 전체 동등성 테스트")
    public void mapTest() { // JUnit 테스트는 반드시 public이어야 합니다.
        // 1. 데이터 준비
        Map<String, Object> map1 = new HashMap<>();
        map1.put("name", "a");
        map1.put("address", "123123");

        Map<String, Object> map2 = new HashMap<>();
        map2.put("name", "a");
        map2.put("address", "234234"); // 주소만 다름

        // 2. 객체 생성
        MapClass mapClass1 = new MapClass(map1);
        MapClass mapClass2 = new MapClass(map2);

        // 3. 검증 (Assertion)
        
        // [테스트 1] 전체 equals 검증 (현재 name만 비교하도록 오버라이딩 되어 있음)
        assertTrue(mapClass1.equals(mapClass2), "이름이 같으므로 전체 equals는 true여야 합니다.");

        // [테스트 2] 개별 속성: 이름 비교 (같아야 함)
        assertTrue(mapClass1.isSameName(mapClass2), "이름(name)은 서로 일치해야 합니다.");

        // [테스트 3] 개별 속성: 주소 비교 (달라야 함)
        assertFalse(mapClass1.isSameAddress(mapClass2), "주소(address)는 서로 달라야 합니다.");
        
        // 결과 확인용 출력 (선택 사항)
        System.out.println("Name matched: " + mapClass1.isSameName(mapClass2));
        System.out.println("Address matched: " + mapClass1.isSameAddress(mapClass2));
    }
	
	private static class MapClass {

		public final String name;
		public final String address;

		public MapClass(Map<String, Object> input) {
			this.name = (String) input.get("name");
			this.address = (String) input.get("address");
		}

		@Override
		public boolean equals(Object object) {
			if (this == object)
				return true;
			if (object == null || getClass() != object.getClass())
				return false;
			MapClass that = (MapClass) object;
		
			return this.name.equals(that.name);
		}
		
		@Override
		public int hashCode() {
			return Objects.hash(this.name);
		}

		// 객체종류가 2개 이상일때
		public boolean isSameName(MapClass other) {
			return Objects.equals(this.name, other.name);
		}

		public boolean isSameAddress(MapClass other) {
			return Objects.equals(this.address, other.address);
		}
	}
}