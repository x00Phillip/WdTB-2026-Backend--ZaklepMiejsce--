package pl.wsb.zaklepmiejsce.booking.application;

public class DeskBookingNotFoundException extends RuntimeException {

    public DeskBookingNotFoundException(Long id) {
        super("Nie ma rezerwacji o id " + id);
    }
}
