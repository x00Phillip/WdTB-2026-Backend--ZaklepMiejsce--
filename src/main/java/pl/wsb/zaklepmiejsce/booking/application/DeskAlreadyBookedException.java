package pl.wsb.zaklepmiejsce.booking.application;

import java.time.LocalDate;

public class DeskAlreadyBookedException extends RuntimeException {

    public DeskAlreadyBookedException(String deskCode, LocalDate date) {
        super("Biurko " + deskCode + " jest już zarezerwowane w dniu " + date);
    }
}