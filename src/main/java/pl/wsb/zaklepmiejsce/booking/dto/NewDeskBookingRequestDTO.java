package pl.wsb.zaklepmiejsce.booking.dto;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public class NewDeskBookingRequestDTO {

    @NotNull
    private Long deskId;

    @NotNull
    private Long userAccountId;

    @NotNull
    @FutureOrPresent
    private LocalDate bookingDate;

    @Size(max = 200)
    private String notes;

    public Long getDeskId() { return deskId; }
    public void setDeskId(Long deskId) { this.deskId = deskId; }

    public Long getUserAccountId() { return userAccountId; }
    public void setUserAccountId(Long userAccountId) { this.userAccountId = userAccountId; }

    public LocalDate getBookingDate() { return bookingDate; }
    public void setBookingDate(LocalDate bookingDate) { this.bookingDate = bookingDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}