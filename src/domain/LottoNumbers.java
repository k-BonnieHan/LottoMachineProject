package domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * 로또 한 장의 숫자 6개 뽑기
 * 유효성 검증및 관리
 * @author shhan
 */
public class LottoNumbers {
	
	public static final int LOTTO_SIZE = 6;
	private final List<LottoNumber> numbers;

	/**
	 * 당첨번호 개수 검증
	 * 숫자 중복 검증
	 * @param numbers
	 */
	public LottoNumbers(List<LottoNumber> numbers) {
		validateSize(numbers);
		validateDuplicate(numbers);

		List<LottoNumber> sortedNumbers = new ArrayList<>(numbers);
		sortedNumbers.sort(Comparator.comparingInt(LottoNumber::getNumber));
		this.numbers = Collections.unmodifiableList(sortedNumbers);
	}

	/**
	 * 당첨번호 개수 검증
	 * @param numbers
	 */
	private void validateSize(List<LottoNumber> numbers) {
		if (numbers.size() != LOTTO_SIZE) {
			throw new IllegalArgumentException(String.format("로또 번호는 %d개여야 합니다.", LOTTO_SIZE));
		}
	}

	/**
	 * 숫자 중복 검증
	 * @param numbers
	 */
	private void validateDuplicate(List<LottoNumber> numbers) {
		long distinctCount = numbers.stream().distinct().count();
		if (distinctCount != LOTTO_SIZE) {
			throw new IllegalArgumentException("중복된 번호가 존재합니다.");
		}
	}

	/**
	 * 당첨 번호와 대조하여 일치하는 숫자의 개수를 반환
	 * @param winningNumbers
	 * @return
	 */
	public int countMatch(WinningNumbers winningNumbers) {
	    // 내부 데이터인 numbers를 직접 사용하므로 캡슐화가 유지됨
	    return (int) numbers.stream()
	            .filter(winningNumbers::contains)
	            .count();
	}

	public List<LottoNumber> getNumbers() {
		return numbers;
	}
	
	public boolean contains(LottoNumber number) {
	    return numbers.contains(number);
	}
	
	@Override
	public String toString() {
	    return numbers.toString();
	}
}