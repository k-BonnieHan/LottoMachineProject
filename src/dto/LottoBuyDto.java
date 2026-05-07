package dto;

import java.util.List;

import domain.LottoNumbers;

public class LottoBuyDto {
    private final List<LottoNumbers> tickets;
    private final int count;
    private final int changes;

    public LottoBuyDto(List<LottoNumbers> tickets, int count, int changes) {
        this.tickets = tickets;
        this.count = count;
        this.changes = changes;
    }

	public List<LottoNumbers> getTickets() {
		return tickets;
	}

	public int getCount() {
		return count;
	}

	public int getChanges() {
		return changes;
	}
}
