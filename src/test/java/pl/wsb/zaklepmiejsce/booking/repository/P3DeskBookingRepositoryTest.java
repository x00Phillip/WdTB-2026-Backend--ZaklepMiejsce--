package pl.wsb.zaklepmiejsce.booking.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.tuple;

@DataJpaTest
class P3DeskBookingRepositoryTest {

    @Autowired
    private DeskBookingRepository bookings;

    @Test
    @Sql("/sql/p3.sql")
    @DisplayName("P3 Które typy biurek przynoszą najwięcej? Typ biurka, liczba opłaconych rezerwacji (CONFIRMED i CHECKED_IN), suma opłat dziennych, od największej kwoty")
    void p3RevenueByDeskType() {
        List<DeskTypeRevenue> revenue = bookings.revenueByDeskType(
                List.of(BookingStatus.CONFIRMED, BookingStatus.CHECKED_IN));

        assertThat(revenue)
                .extracting(DeskTypeRevenue::getDeskType, DeskTypeRevenue::getBookings)
                .containsExactly(
                        tuple(DeskType.HOT_DESK, 3L),
                        tuple(DeskType.STANDING_DESK, 1L),
                        tuple(DeskType.SILENT_ZONE, 1L));
        assertThat(revenue)
                .extracting(DeskTypeRevenue::getTotalFees)
                .usingElementComparator(BigDecimal::compareTo)
                .containsExactly(new BigDecimal("60.00"), new BigDecimal("35.00"), new BigDecimal("25.00"));
    }
}
