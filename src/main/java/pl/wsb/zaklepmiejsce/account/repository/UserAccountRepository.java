package pl.wsb.zaklepmiejsce.account.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.zaklepmiejsce.account.domain.UserAccount;

import java.time.LocalDate;
import java.util.List;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    @Query("""
            select distinct u
            from DeskBooking b join b.userAccount u
            where b.bookingDate between :from and :to
            """)
    List<UserAccount> withBookingBetween(@Param("from") LocalDate from, @Param("to") LocalDate to);
}
