package com.example.airline.repo;
import com.example.airline.model.Reservation;
import java.util.Optional; import org.springframework.data.jpa.repository.JpaRepository;
public interface ReservationRepository extends JpaRepository<Reservation,Long>{
  Optional<Reservation> findByPnr(String pnr);
  boolean existsByPnr(String pnr);
}