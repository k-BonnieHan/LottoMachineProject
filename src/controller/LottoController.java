package controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import domain.LottoWinningResult;
import domain.WinningNumbers;
import dto.LottoBuyDto;
import dto.LottoPlayRequest;
import dto.LottoPlayResponse;
import dto.LottoStatisticsDto;
import service.LottoService;

/**
 * 로또 REST API 컨트롤러
 * 
 * @author shhan
 */
@RestController
@RequestMapping("/api/lotto")
public class LottoController {

	private final LottoService lottoService;

	public LottoController(LottoService lottoService) {
		this.lottoService = lottoService;
	}

	@PostMapping("/play")
	public ResponseEntity<?> playLotto(@RequestBody LottoPlayRequest request) {
		try {
			// 1. 유효성 체크 및 로또 구매 처리
			LottoBuyDto myTickets = lottoService.buyTickets(request.getBuyAmount());

			// 2. 당첨번호 객체 생성
			WinningNumbers winningNumbers = new WinningNumbers(request.getWinningNumbers(), request.getBonusNumber());

			// 3. 로또 등수/당첨금액 확인
			LottoWinningResult winTotal = lottoService.getLottoRank(myTickets, winningNumbers);

			// 4. 통계 구하기
			LottoStatisticsDto statistics = lottoService.getWinningStatistics(winTotal, request.getBuyAmount());

			// 5. 응답 결과 생성
			LottoPlayResponse response = new LottoPlayResponse(myTickets, statistics);

			return ResponseEntity.ok(response);

		} catch (Exception e) {
			return ResponseEntity.badRequest().body("[ERROR] " + e.getMessage());
		}
	}
}