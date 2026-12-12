package pl.wsb.zaklepmiejsce.booking.dto;

import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.time.LocalDate;

public class DeskBookingResponseDTO {

    private final Long id;
    private final String deskCode;
    private final DeskType deskType;
    private final String userEmail;
    private final LocalDate bookingDate;
    private final BookingStatus status;
    private final String notes;

    public DeskBookingResponseDTO(Long id, String deskCode, DeskType deskType, String userEmail, LocalDate bookingDate,
                                  BookingStatus status, String notes) {
        this.id = id;
        this.deskCode = deskCode;
        this.deskType = deskType;
        this.userEmail = userEmail;
        this.bookingDate = bookingDate;
        this.status = status;
        this.notes = notes;
    }

    public static DeskBookingResponseDTO from(DeskBooking b) {
        return new DeskBookingResponseDTO(b.getId(), b.getDesk().getCode(), b.getDesk().getDeskType(), b.getUserEmail(),
                b.getBookingDate(), b.getStatus(), b.getNotes());
    }

    public Long getId() {
        return id;
    }

    public String getDeskCode() {
        return deskCode;
    }

    public DeskType getDeskType() {
        return deskType;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public LocalDate getBookingDate() {
        return bookingDate;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public String getNotes() {
        return notes;
    }
}
