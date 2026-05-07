package domain;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 최종 당첨 번호(6개 번호+ 보너스 번호)
 * 보너스번호의 유효성 검증
 * @author shhan
 *
 */
public class WinningNumbers {
	private final LottoNumbers winningTicket;
    private final LottoNumber bonusNumber;

    public WinningNumbers(List<Integer> numbers, int bonusNumber) {
    	validateBonusDuplicate(numbers, bonusNumber);

    	// 1. 당첨 번호 리스트를 객체 리스트로 변환하여 LottoNumbers 생성
        List<LottoNumber> lottoNumbers = numbers.stream()
                .map(LottoNumber::new)
                .collect(Collectors.toList());
        this.winningTicket = new LottoNumbers(lottoNumbers);

        // 2. 보너스 번호
        LottoNumber bonus = new LottoNumber(bonusNumber);
        
        this.bonusNumber = bonus;
    }

    /**
     * 보너스 번호가 당첨 번호와 중복되는지 검증
     */
    private void validateBonusDuplicate(List<Integer> numbers, int bonusNumber) {
        if (numbers.contains(bonusNumber)) {
            throw new IllegalArgumentException("보너스 번호는 당첨 번호와 중복될 수 없습니다.");
        }
    }

    public LottoNumber getBonusNumber() {
        return bonusNumber;
    }

    public boolean contains(LottoNumber number) {
        return winningTicket.contains(number);
    }
    
}