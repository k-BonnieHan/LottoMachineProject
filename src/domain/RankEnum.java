package domain;

public enum RankEnum {
	FIRST(6, 2_000_000_000, "6개 일치"), 
	SECOND(5, 30_000_000, "5개 일치, 보너스 볼 일치"), // 보너스 일치
	THIRD(5, 1_500_000, "5개 일치"), 
	FOURTH(4, 50_000, "4개 일치"), 
	FIFTH(3, 5_000, "3개 일치"), 
	MISS(0, 0, "꽝");

	private final int matchCount;
	private final int winningPrice;
	private final String message;

	RankEnum(int matchCount, int winningPrice, String message) {
		this.matchCount = matchCount;
		this.winningPrice = winningPrice;
		this.message = message;
	}


	public int getMatchCount() {
		return matchCount;
	}

	public int getWinningPrice() {
		return winningPrice;
	}

	public String getMessage() {
		return message;
	}

		// 보너스 번호 여부까지 받아서 판별
	public static RankEnum valueOf(int matchCount, boolean matchBonus) {
		if (matchCount == 6)
			return FIRST;
		if (matchCount == 5 && matchBonus)
			return SECOND;
		if (matchCount == 5)
			return THIRD;
		if (matchCount == 4)
			return FOURTH;
		if (matchCount == 3)
			return FIFTH;
		return MISS;
	}

}