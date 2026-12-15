package pl.wsb.zaklepmiejsce.booking.web;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pl.wsb.zaklepmiejsce.booking.application.DeskBookingNotFoundException;
import pl.wsb.zaklepmiejsce.booking.application.BookingAlreadyCancelledException;

@RestControllerAdvice
public class ApiErrors {

    @ExceptionHandler(DeskBookingNotFoundException.class)
    public ProblemDetail notFound(DeskBookingNotFoundException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, e.getMessage());
    }

    @ExceptionHandler(BookingAlreadyCancelledException.class)
    public ProblemDetail alreadyCancelled(BookingAlreadyCancelledException e) {
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, e.getMessage());
    }
}
