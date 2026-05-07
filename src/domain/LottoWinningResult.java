package domain;

import java.util.EnumMap;
import java.util.Map;

/**
 * 당첨 결과를 관리하는 도메인
 */
public class LottoWinningResult {
	private final Map<RankEnum, Integer> result = new EnumMap<>(RankEnum.class);

	/**
	 * 등수별 당첨횟수 추가
	 */
	public LottoWinningResult() {
		// 모든 등수를 0으로 초기화하여 null 포인트 예외를 원천 차단
		for (RankEnum rank : RankEnum.values()) {
			result.put(rank, 0);
		}
	}

	/**
	 * 해당 등수에 당첨횟수 누적
	 * @param rank
	 */
	public void add(RankEnum rank) {
		result.put(rank, result.get(rank) + 1);
	}

	/**
	 * 당첨횟수 반환
	 * @param rank
	 * @return 해당 등수의 당첨횟수
	 */
	public int getCount(RankEnum rank) {
		return result.getOrDefault(rank, 0);
	}

	/**
	 * 등수별 당첨횟수 map 반환
	 * @return
	 */
	public Map<RankEnum, Integer> getAllResults() {
		return java.util.Collections.unmodifiableMap(result);
	}
}