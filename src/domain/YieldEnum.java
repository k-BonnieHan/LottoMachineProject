package domain;

public enum YieldEnum {
	
	POSITIVE("(기준이 1이기 때문에 수익이라는 의미임)"),
	NEGATIVE("(기준이 1이기 때문에 결과적으로 손해라는 의미임)"),
	UNCHANGED("(기준이 1이기 때문에 본전이라는 의미임)");

	private final String message;
	
	YieldEnum(String message) {
		this.message = message;
	}
	
	public String getMessage() {
        return message;
    }
	
	public static YieldEnum getResult(double yield) {
        if (yield > 1.0) {
            return POSITIVE;
        }
        if (yield < 1.0) {
            return NEGATIVE;
        }
        return UNCHANGED;
    }
}
