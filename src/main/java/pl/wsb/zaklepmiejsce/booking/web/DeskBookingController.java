package pl.wsb.zaklepmiejsce.booking.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.zaklepmiejsce.booking.application.DeskBookingService;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.booking.dto.DeskTypeRevenueResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class DeskBookingController {

    private final DeskBookingService service;

    public DeskBookingController(DeskBookingService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public DeskBookingResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/revenue-by-desk-type")
    public List<DeskTypeRevenueResponseDTO> revenueByDeskType() {
        return service.revenueByDeskType();
    }
}
