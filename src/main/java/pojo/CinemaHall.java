package pojo;

public class CinemaHall {
    private String cinemaHallName;
    private String screenName;
    private String movieName;
    private String startTime;
    private String endTime;
    private int totalSeats;
    private String seatStatus;
    private double ticketPrice;
    private String city;

    public CinemaHall(String cinemaHallName, String screenName, String movieName,
                      String startTime, String endTime, int totalSeats,
                      String seatStatus, double ticketPrice, String city) {
        this.cinemaHallName = cinemaHallName;
        this.screenName = screenName;
        this.movieName = movieName;
        this.startTime = startTime;
        this.endTime = endTime;
        this.totalSeats = totalSeats;
        this.seatStatus = seatStatus;
        this.ticketPrice = ticketPrice;
        this.city = city;
    }

    public String getCinemaHallName() {
        return cinemaHallName;
    }

    public void setCinemaHallName(String cinemaHallName) {
        this.cinemaHallName = cinemaHallName;
    }

    public String getScreenName() {
        return screenName;
    }

    public void setScreenName(String screenName) {
        this.screenName = screenName;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }

    public String getSeatStatus() {
        return seatStatus;
    }

    public void setSeatStatus(String seatStatus) {
        this.seatStatus = seatStatus;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }
}
