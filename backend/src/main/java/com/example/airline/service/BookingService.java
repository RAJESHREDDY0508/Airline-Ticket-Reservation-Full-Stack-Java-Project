package com.example.airline.service;
import com.example.airline.model.*; import com.example.airline.repo.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate; import java.util.*;
@Service
public class BookingService {
  private final FlightRepository flightRepo; private final ReservationRepository resRepo; private final Random rnd=new Random();
  public BookingService(FlightRepository f, ReservationRepository r){this.flightRepo=f; this.resRepo=r;}
  public List<Flight> search(String src,String dst,LocalDate date){ return flightRepo.findBySourceIgnoreCaseAndDestinationIgnoreCaseAndTravelDate(src,dst,date); }
  @Transactional public Reservation book(String code, LocalDate date, String name, int age, String gender, String seatClass){
    Flight flight = flightRepo.findByCodeAndTravelDate(code,date); if(flight==null) throw new IllegalArgumentException("Flight not found");
    double fare = "BUSINESS".equalsIgnoreCase(seatClass)?flight.getBusinessFare():flight.getEconomyFare();
    Reservation r=new Reservation(); r.setFlight(flight); r.setPassengerName(name); r.setAge(age); r.setGender(gender);
    r.setSeatClass(seatClass.toUpperCase()); r.setFarePaid(fare); r.setPnr(genPNR()); return resRepo.save(r);
  }
  public Reservation byPnr(String pnr){ return resRepo.findByPnr(pnr).orElseThrow(()->new IllegalArgumentException("PNR not found")); }
  @Transactional public Reservation cancel(String pnr){ Reservation r=byPnr(pnr); r.setCancelled(true); return resRepo.save(r); }
  private String genPNR(){ String p; do{ p="PNR"+(100000+rnd.nextInt(900000)); }while(resRepo.existsByPnr(p)); return p; }
}