package pl.wsb.zaklepmiejsce.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.zaklepmiejsce.booking.application.DeskBookingService;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.booking.dto.NewDeskBookingRequestDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/bookings")
public class DeskBookingController {

    private final DeskBookingService service;

    public DeskBookingController(DeskBookingService service) {
        this.service = service;
    }

    @GetMapping
    public List<DeskBookingResponseDTO> all() {
        return service.all();
    }

    @PostMapping
    public ResponseEntity<DeskBookingResponseDTO> book(@Valid @RequestBody NewDeskBookingRequestDTO request) {
        DeskBookingResponseDTO saved = service.book(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }
}