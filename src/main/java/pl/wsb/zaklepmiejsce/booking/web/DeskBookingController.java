package pl.wsb.zaklepmiejsce.booking.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.zaklepmiejsce.booking.application.DeskBookingService;

@RestController
@RequestMapping("/api/bookings")
public class DeskBookingController {

    private final DeskBookingService service;

    public DeskBookingController(DeskBookingService service) {
        this.service = service;
    }
}
