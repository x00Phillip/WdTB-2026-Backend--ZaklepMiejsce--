package pl.wsb.zaklepmiejsce.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface DeskBookingRepository extends JpaRepository<DeskBooking, Long> {

    List<DeskBooking> findByDesk_Code(String code);

    List<DeskBooking> findByUserAccount_Email(String email);

    List<DeskBooking> findByDesk_DeskTypeOrderByBookingDateDesc(DeskType deskType);

    boolean existsByDesk_IdAndBookingDateAndStatusNot(Long deskId, LocalDate bookingDate, BookingStatus status);

    @Query("""
            select d.deskType as deskType, count(b) as bookings, sum(d.dailyFee) as totalFees
            from DeskBooking b join b.desk d
            where b.status in :statuses
            group by d.deskType
            order by sum(d.dailyFee) desc
            """)
    List<DeskTypeRevenue> revenueByDeskType(@Param("statuses") Collection<BookingStatus> statuses);

}