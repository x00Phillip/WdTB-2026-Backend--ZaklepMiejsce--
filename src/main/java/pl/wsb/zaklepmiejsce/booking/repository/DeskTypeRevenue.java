package pl.wsb.zaklepmiejsce.booking.repository;

import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.math.BigDecimal;

public interface DeskTypeRevenue {

    DeskType getDeskType();

    long getBookings();

    BigDecimal getTotalFees();
}
