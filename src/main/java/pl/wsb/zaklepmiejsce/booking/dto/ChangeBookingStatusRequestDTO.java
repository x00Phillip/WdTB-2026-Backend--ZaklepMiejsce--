package pl.wsb.zaklepmiejsce.booking.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;

public class ChangeBookingStatusRequestDTO {

    @NotNull
    private BookingStatus status;

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }
}