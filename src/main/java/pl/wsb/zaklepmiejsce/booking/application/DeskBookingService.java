package pl.wsb.zaklepmiejsce.booking.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.zaklepmiejsce.account.repository.UserAccountRepository;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.booking.dto.DeskTypeRevenueResponseDTO;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.booking.entity.DeskBooking;
import pl.wsb.zaklepmiejsce.booking.repository.DeskBookingRepository;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;
import pl.wsb.zaklepmiejsce.desk.repository.DeskRepository;
import java.util.List;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.account.domain.UserAccount;
import pl.wsb.zaklepmiejsce.booking.dto.NewDeskBookingRequestDTO;
import pl.wsb.zaklepmiejsce.booking.entity.BookingStatus;
import pl.wsb.zaklepmiejsce.desk.entity.Desk;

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

    public List<DeskBookingResponseDTO> all() {
        return bookings.findAll().stream()
    public DeskBookingResponseDTO byId(Long id) {
        return DeskBookingResponseDTO.from(find(id));
    }

    public List<DeskTypeRevenueResponseDTO> revenueByDeskType() {
        return bookings.revenueByDeskType(PAID_STATUSES).stream().map(DeskTypeRevenueResponseDTO::from).toList();
    }

    public List<DeskBookingResponseDTO> byDeskType(DeskType deskType) {
        return bookings.findByDesk_DeskTypeOrderByBookingDateDesc(deskType).stream()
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
    public DeskBookingResponseDTO changeStatus(Long id, BookingStatus status) {
        DeskBooking booking = find(id);
        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingAlreadyCancelledException(id);
        }
        booking.changeStatus(status);
        return DeskBookingResponseDTO.from(booking);
    }

    private DeskBooking find(Long id) {
        return bookings.findById(id).orElseThrow(() -> new DeskBookingNotFoundException(id));
    }
}
