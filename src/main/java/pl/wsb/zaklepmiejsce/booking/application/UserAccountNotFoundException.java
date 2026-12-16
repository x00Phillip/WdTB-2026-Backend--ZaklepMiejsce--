package pl.wsb.zaklepmiejsce.booking.application;

public class UserAccountNotFoundException extends RuntimeException {

    public UserAccountNotFoundException(Long id) {
        super("Nie znaleziono konta użytkownika o id " + id);
    }
}