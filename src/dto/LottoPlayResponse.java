package dto;

public class LottoPlayResponse {
    private LottoBuyDto buyResult;
    private LottoStatisticsDto statistics;

    public LottoPlayResponse(LottoBuyDto buyResult, LottoStatisticsDto statistics) {
        this.buyResult = buyResult;
        this.statistics = statistics;
    }

    public LottoBuyDto getBuyResult() {
        return buyResult;
    }

    public void setBuyResult(LottoBuyDto buyResult) {
        this.buyResult = buyResult;
    }

    public LottoStatisticsDto getStatistics() {
        return statistics;
    }

    public void setStatistics(LottoStatisticsDto statistics) {
        this.statistics = statistics;
    }
}
