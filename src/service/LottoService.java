package service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;

import domain.LottoMachine;
import domain.LottoNumber;
import domain.LottoNumbers;
import domain.LottoWinningResult;
import domain.RankEnum;
import domain.WinningNumbers;
import dto.LottoBuyDto;
import dto.LottoStatisticsDto;


import org.springframework.stereotype.Service;

/**
 * 1. 구매 금액 체크 후 구매 개수에 맞는 로또 티켓 생성 
 * 2. 구매한 로또 번호 중 당첨이 있는지, 몇 등인지 확인
 * 3. 구매한 로또 티켓들의 당첨 통계
 * @author shhan
 *
 */
@Service
public class LottoService {

	private static final BigDecimal LOTTO_PRICE = BigDecimal.valueOf(1000);

	/**
	 * 구매 금액 체크 하여 개수만큼 티켓 생성하고 티켓 개수, 잔돈, 구매한 티켓목록을 리턴한다.
	 * 
	 * @param buyAmount
	 * @return 티켓 개수, 잔돈, 구매한 티켓목록
	 * @throws Exception
	 */
	public LottoBuyDto buyTickets(BigDecimal buyAmount) throws Exception {

		// 체크사항 1 : 0이상의 수
		if (buyAmount.compareTo(BigDecimal.ZERO) <= 0) {
			throw new Exception(String.format("구매한 금액이 없습니다. [구매금액 : %s]", buyAmount));
		}

		if (buyAmount.compareTo(BigDecimal.valueOf(1000)) < 0) {
			throw new Exception(String.format("복권을 구매할 수 있는 금액이 아닙니다. [구매금액 : %s]", buyAmount));
		}

		// 체크사항 2 : 1000의 배수가 아니면 내림, 나머지는 잔돈(changes)처리
		int buyCount = buyAmount.divide(LOTTO_PRICE, RoundingMode.DOWN).intValue();
		int changes = buyAmount.remainder(LOTTO_PRICE).intValue();

		// 구매한 만큼 티켓 생성
		List<LottoNumbers> tickets = new ArrayList<>();
		for (int i = 0; i < buyCount; i++) {
			tickets.add(LottoMachine.issueTicket());
		}

		return new LottoBuyDto(tickets, buyCount, changes);
	}

	/**
	 * 당첨 결과 확인
	 * 
	 * @param myLottos
	 * @param winningNumbers
	 * @return
	 */
	public LottoWinningResult getLottoRank(LottoBuyDto myTickets, WinningNumbers winningNumbers) {
		LottoWinningResult winningResult = new LottoWinningResult();

		// 1. 라운드별 일치 숫자 구하기
		for (LottoNumbers ticket : myTickets.getTickets()) {
			
			// 1-1. 당첨 번호 일치 개수 및 보너스 포함 여부 확인
			int matchCount = ticket.countMatch(winningNumbers); // 보너스번호 제외 당첨번호에서 일치 몇개인지
			
			LottoNumber bonusNumber = winningNumbers.getBonusNumber();
			boolean matchBonus = ticket.contains(bonusNumber); // 보너스번호 일치하는지

			// 1-2. 현재 라운드의 등수확인
			RankEnum myRank = RankEnum.valueOf(matchCount, matchBonus);

			// 1-3. 각 등수에 당첨횟수 누적
			winningResult.add(myRank);
		}

		return winningResult;
	}

	/**
	 * 통계처리
	 * 
	 * @param winResult
	 * @param buyAmount
	 */
	public LottoStatisticsDto getWinningStatistics(LottoWinningResult winResult, BigDecimal buyAmount) {
		long totalWinAmount = 0L;
		for (RankEnum rank : RankEnum.values()) {
			totalWinAmount += (long) rank.getWinningPrice() * winResult.getCount(rank);
		}

		double yield = (double) totalWinAmount / buyAmount.doubleValue();
		return new LottoStatisticsDto(winResult, yield);
	}
}