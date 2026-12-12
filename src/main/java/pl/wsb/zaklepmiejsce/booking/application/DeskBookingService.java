package pl.wsb.zaklepmiejsce.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.zaklepmiejsce.account.repository.UserAccountRepository;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.booking.dto.DeskTypeRevenueResponseDTO;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.booking.repository.DeskBookingRepository;
import pl.wsb.zaklepmiejsce.desk.repository.DeskRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class DeskBookingService {

    private static final List<BookingStatus> PAID_STATUSES = List.of(BookingStatus.CONFIRMED, BookingStatus.CHECKED_IN);

    private final DeskBookingRepository bookings;
    private final DeskRepository desks;
    private final UserAccountRepository accounts;

    public DeskBookingService(DeskBookingRepository bookings, DeskRepository desks, UserAccountRepository accounts) {
        this.bookings = bookings;
        this.desks = desks;
        this.accounts = accounts;
    }

    public DeskBookingResponseDTO byId(Long id) {
        return DeskBookingResponseDTO.from(find(id));
    }

    public List<DeskTypeRevenueResponseDTO> revenueByDeskType() {
        return bookings.revenueByDeskType(PAID_STATUSES).stream().map(DeskTypeRevenueResponseDTO::from).toList();
    }

    private DeskBooking find(Long id) {
        return bookings.findById(id).orElseThrow(() -> new DeskBookingNotFoundException(id));
    }
}
