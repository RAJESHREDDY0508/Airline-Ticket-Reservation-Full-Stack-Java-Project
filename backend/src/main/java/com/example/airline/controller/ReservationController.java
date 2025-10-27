package com.example.airline.controller;
import com.example.airline.model.Reservation; import com.example.airline.service.BookingService;
import jakarta.validation.constraints.*; import org.springframework.format.annotation.DateTimeFormat; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import java.time.LocalDate; import java.util.Map;
@RestController @RequestMapping("/api/reservations")
public class ReservationController {
  private final BookingService svc; public ReservationController(BookingService s){this.svc=s;}
  public record BookRequest(@NotBlank String flightCode, @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate date,
                            @NotBlank String passengerName, @Min(0) int age, @NotBlank String gender, @NotBlank String seatClass){}
  @PostMapping public Reservation book(@RequestBody BookRequest req){ return svc.book(req.flightCode(), req.date(), req.passengerName(), req.age(), req.gender(), req.seatClass()); }
  @GetMapping("/{pnr}") public Reservation byPnr(@PathVariable String pnr){ return svc.byPnr(pnr); }
  @DeleteMapping("/{pnr}") public ResponseEntity<Map<String,Object>> cancel(@PathVariable String pnr){ var r=svc.cancel(pnr); return ResponseEntity.ok(Map.of("pnr",r.getPnr(),"cancelled",r.isCancelled())); }
}