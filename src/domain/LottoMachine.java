package domain;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/**
 * 로또 번호를 생성
 * @author shhan
 *
 */
public class LottoMachine {
	
	/**
	 * 1~45 범위 셋팅하여 6자리수 뽑기
	 * @return
	 */
	public static LottoNumbers issueTicket() {
		List<Integer> pool = IntStream.rangeClosed(1, 45) // 1부터 45
				            .boxed() // int --> Integer형
				            .collect(Collectors.toList());
		Collections.shuffle(pool);
		
		List<LottoNumber> pickedNumbers = pool.subList(0, LottoNumbers.LOTTO_SIZE).stream()
                .map(LottoNumber::new) // int -> LottoNumber 객체화
                .collect(Collectors.toList());
        
        // 당첨 6개숫자 리턴
        return new LottoNumbers(pickedNumbers);
	}

}