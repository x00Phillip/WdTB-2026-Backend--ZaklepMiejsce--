package pl.wsb.zaklepmiejsce.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.zaklepmiejsce.account.repository.UserAccountRepository;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.booking.repository.DeskBookingRepository;
import pl.wsb.zaklepmiejsce.desk.repository.DeskRepository;

@Service
@Transactional(readOnly = true)
public class DeskBookingService {

    private final DeskBookingRepository bookings;
    private final DeskRepository desks;
    private final UserAccountRepository accounts;

    public DeskBookingService(DeskBookingRepository bookings, DeskRepository desks, UserAccountRepository accounts) {
        this.bookings = bookings;
        this.desks = desks;
        this.accounts = accounts;
    }

    private DeskBooking find(Long id) {
        return bookings.findById(id).orElseThrow(() -> new DeskBookingNotFoundException(id));
    }
}
