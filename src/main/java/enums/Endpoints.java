package enums;

public enum Endpoints {

    AUTH("/api/authenticate"),
    ADD_CINEMA_HALL("MovieAPI/CinemaHallService/addCinemaHall"),
    GET_CINEMA_HALL_LIST("/api/cinemaHall/list"),
    DELETE_CINEMA_HALL("/api/cinemaHall/delete/{id}"),
    UPDATE_TICKET_PRICE("/api/ticket/updatePrice");

    private final String path;

    Endpoints(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
