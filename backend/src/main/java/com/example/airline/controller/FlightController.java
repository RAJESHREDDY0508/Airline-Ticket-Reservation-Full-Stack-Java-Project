package com.example.airline.controller;
import com.example.airline.model.Flight; import com.example.airline.service.BookingService;
import jakarta.validation.constraints.*; import org.springframework.format.annotation.DateTimeFormat; import org.springframework.web.bind.annotation.*;
import java.time.LocalDate; import java.util.List;
@RestController @RequestMapping("/api/flights")
public class FlightController {
  private final BookingService svc; public FlightController(BookingService s){this.svc=s;}
  @GetMapping public List<Flight> search(@RequestParam @NotBlank String source, @RequestParam @NotBlank String destination,
    @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date){ return svc.search(source,destination,date); }
}