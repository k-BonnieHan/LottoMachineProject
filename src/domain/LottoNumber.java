package domain;

import java.util.Objects;

public class LottoNumber {

	public static final int MIN_NUMBER = 1;
	public static final int MAX_NUMBER = 45;
	private final int number;

	public LottoNumber(int number) {
		validateRange(number);
		this.number = number;
	}

	/**
	 * 로또 숫자 범위 체크
	 * @param number
	 */
	private void validateRange(int number) {
		if (number < MIN_NUMBER || number > MAX_NUMBER) {
			throw new IllegalArgumentException(String.format("로또 번호는 %d~%d 사이여야 합니다.", MIN_NUMBER, MAX_NUMBER));
		}
	}

	public int getNumber() {
		return number;
	}

	/**
	 * Integer 타입으로 사용할때는 hash주소가 다르므로, hash도 override해야함.
	 */
	@Override
    public boolean equals(Object object) { //hash값을 비교하기 때문에, equals랑 hash랑 한쌍으로 overriding해주기
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        LottoNumber that = (LottoNumber) object;
        return number == that.number; // 객체의 주소가 달라도 "숫자"가 같으면 true
    }
	
	@Override
	public int hashCode() {
		return Objects.hash(number);
	}

	@Override
	public String toString() {
	    return String.valueOf(this.number);
	}

}
