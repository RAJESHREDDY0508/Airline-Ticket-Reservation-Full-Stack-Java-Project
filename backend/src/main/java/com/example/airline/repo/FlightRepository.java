package com.example.airline.repo;
import com.example.airline.model.Flight;
import java.time.LocalDate; import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
public interface FlightRepository extends JpaRepository<Flight,Long>{
  List<Flight> findBySourceIgnoreCaseAndDestinationIgnoreCaseAndTravelDate(String source,String destination,LocalDate date);
  Flight findByCodeAndTravelDate(String code, LocalDate date);
}