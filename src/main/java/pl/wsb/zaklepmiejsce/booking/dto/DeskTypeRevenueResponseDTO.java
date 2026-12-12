package pl.wsb.zaklepmiejsce.booking.dto;

import pl.wsb.zaklepmiejsce.booking.repository.DeskTypeRevenue;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.math.BigDecimal;

public class DeskTypeRevenueResponseDTO {

    private final DeskType deskType;
    private final long bookings;
    private final BigDecimal totalFees;

    public DeskTypeRevenueResponseDTO(DeskType deskType, long bookings, BigDecimal totalFees) {
        this.deskType = deskType;
        this.bookings = bookings;
        this.totalFees = totalFees;
    }

    public static DeskTypeRevenueResponseDTO from(DeskTypeRevenue row) {
        return new DeskTypeRevenueResponseDTO(row.getDeskType(), row.getBookings(), row.getTotalFees());
    }

    public DeskType getDeskType() {
        return deskType;
    }

    public long getBookings() {
        return bookings;
    }

    public BigDecimal getTotalFees() {
        return totalFees;
    }
}
