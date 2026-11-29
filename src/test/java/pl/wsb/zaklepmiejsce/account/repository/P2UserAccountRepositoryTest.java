package pl.wsb.zaklepmiejsce.account.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import pl.wsb.zaklepmiejsce.account.domain.UserAccount;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2UserAccountRepositoryTest {

    @Autowired
    private UserAccountRepository accounts;

    @Test
    @Sql("/sql/p2.sql")
    @DisplayName("P2 Którzy użytkownicy mają co najmniej jedną rezerwację biurka w podanym okresie? Każde konto tylko raz")
    void p2UsersWithBookingInPeriod() {
        List<UserAccount> found = accounts.withBookingBetween(LocalDate.of(2026, 11, 1), LocalDate.of(2026, 11, 30));

        assertThat(found)
                .extracting(UserAccount::getEmail)
                .containsExactlyInAnyOrder(
                        "s623888@student.wroclaw.merito.pl",
                        "s401566@student.wroclaw.merito.pl",
                        "wrx81888@student.wroclaw.merito.pl");
    }
}
