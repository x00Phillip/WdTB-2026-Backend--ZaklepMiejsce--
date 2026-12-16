package pl.wsb.zaklepmiejsce.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.zaklepmiejsce.account.repository.UserAccountRepository;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.booking.repository.DeskBookingRepository;
import pl.wsb.zaklepmiejsce.desk.repository.DeskRepository;
import java.util.List;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.account.domain.UserAccount;
import pl.wsb.zaklepmiejsce.booking.dto.NewDeskBookingRequestDTO;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.desk.entity.Desk;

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

    public List<DeskBookingResponseDTO> all() {
        return bookings.findAll().stream()
                .map(DeskBookingResponseDTO::from)
                .toList();
    }

    @Transactional
    public DeskBookingResponseDTO book(NewDeskBookingRequestDTO request) {
        Desk desk = desks.findById(request.getDeskId())
                .orElseThrow(() -> new DeskNotFoundException(request.getDeskId()));

        UserAccount account = accounts.findById(request.getUserAccountId())
                .orElseThrow(() -> new UserAccountNotFoundException(request.getUserAccountId()));

        if (bookings.existsByDesk_IdAndBookingDateAndStatusNot(
                desk.getId(), request.getBookingDate(), BookingStatus.CANCELLED)) {
            throw new DeskAlreadyBookedException(desk.getCode(), request.getBookingDate());
        }

        DeskBooking booking = new DeskBooking(
                desk.getCode(),
                account.getEmail(),
                request.getBookingDate(),
                BookingStatus.CONFIRMED,
                request.getNotes(),
                desk,
                account);

        DeskBooking saved = bookings.save(booking);
        return DeskBookingResponseDTO.from(saved);
    }

    private DeskBooking find(Long id) {
        return bookings.findById(id).orElseThrow(() -> new DeskBookingNotFoundException(id));
    }
}
