package pl.wsb.zaklepmiejsce.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.zaklepmiejsce.booking.application.BookingAlreadyCancelledException;
import pl.wsb.zaklepmiejsce.booking.application.DeskAlreadyBookedException;
import pl.wsb.zaklepmiejsce.booking.application.DeskBookingNotFoundException;
import pl.wsb.zaklepmiejsce.booking.application.DeskNotFoundException;
import pl.wsb.zaklepmiejsce.booking.application.UserAccountNotFoundException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(DeskAlreadyBookedException.class)
    public ProblemDetail deskAlreadyBooked(DeskAlreadyBookedException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }

    @ExceptionHandler({DeskNotFoundException.class, UserAccountNotFoundException.class})
    public ProblemDetail notFound(RuntimeException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(DeskBookingNotFoundException.class)
    public ProblemDetail deskBookingNotFound(DeskBookingNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(BookingAlreadyCancelledException.class)
    public ProblemDetail alreadyCancelled(BookingAlreadyCancelledException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}