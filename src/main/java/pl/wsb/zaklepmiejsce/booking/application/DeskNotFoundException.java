package pl.wsb.zaklepmiejsce.booking.application;

public class DeskNotFoundException extends RuntimeException {

  public DeskNotFoundException(Long id) {
    super("Nie znaleziono biurka o id " + id);
  }
}