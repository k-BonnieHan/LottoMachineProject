package dto;

import domain.LottoWinningResult;

public class LottoStatisticsDto {
	private final LottoWinningResult winResult;
	private final double yield;

	public LottoStatisticsDto(LottoWinningResult winResult, double yield) {
		this.winResult = winResult;
		this.yield = yield;
	}

	public LottoWinningResult getWinResult() {
		return winResult;
	}

	public double getYield() {
		return yield;
	}
}