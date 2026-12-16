package pl.wsb.zaklepmiejsce.booking.application;

public class BookingAlreadyCancelledException extends RuntimeException {

    public BookingAlreadyCancelledException(Long id) {
        super("Rezerwacja " + id + " jest anulowana, nie można zmienić jej statusu");
    }
}