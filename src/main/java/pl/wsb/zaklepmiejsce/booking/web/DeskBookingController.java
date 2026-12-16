package pl.wsb.zaklepmiejsce.booking.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.zaklepmiejsce.booking.application.DeskBookingService;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.booking.dto.NewDeskBookingRequestDTO;

import java.net.URI;
import pl.wsb.zaklepmiejsce.desk.entity.DeskType;
import pl.wsb.zaklepmiejsce.booking.dto.DeskBookingResponseDTO;
import pl.wsb.zaklepmiejsce.booking.dto.DeskTypeRevenueResponseDTO;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import pl.wsb.zaklepmiejsce.booking.dto.ChangeBookingStatusRequestDTO;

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
    @GetMapping("/{id}")
    public DeskBookingResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/revenue-by-desk-type")
    public List<DeskTypeRevenueResponseDTO> revenueByDeskType() {
        return service.revenueByDeskType();
    }

    @GetMapping("/search")
    public List<DeskBookingResponseDTO> byDeskType(@RequestParam DeskType deskType) {
        return service.byDeskType(deskType);
    }
    @PatchMapping("/{id}/status")
    public DeskBookingResponseDTO changeStatus(@PathVariable Long id,
                                               @Valid @RequestBody ChangeBookingStatusRequestDTO request) {
        return service.changeStatus(id, request.getStatus());
    }
}
