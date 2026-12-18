package nl.pluralsight.stagepass.model;
import java.math.BigDecimal;
public class ConcertSummary {

    private Long concertId;
    private String concertTitle;
    private Integer totalSeats;
    private Integer seatsBooked;
    private Integer availableSeats;
    private BigDecimal totalRevenue;

    public ConcertSummary(Long concertId, String concertTitle, Integer totalSeats, Integer seatsBooked, Integer availableSeats, BigDecimal totalRevenue) {
        this.concertId = concertId;
        this.concertTitle = concertTitle;
        this.totalSeats = totalSeats;
        this.seatsBooked = seatsBooked;
        this.availableSeats = availableSeats;
        this.totalRevenue = totalRevenue;
    }

    public Long getConcertId() {
        return concertId;
    }

    public String getConcertTitle() {
        return concertTitle;
    }

    public Integer getTotalSeats() {
        return totalSeats;
    }

    public Integer getSeatsBooked() {
        return seatsBooked;
    }

    public Integer getAvailableSeats() {
        return availableSeats;
    }

    public BigDecimal getTotalRevenue() {
        return totalRevenue;
    }
}
