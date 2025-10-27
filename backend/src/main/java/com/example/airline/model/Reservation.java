package com.example.airline.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.*;
@Entity @Table(name="reservations")
public class Reservation {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank @Column(unique=true) private String pnr;
  @ManyToOne(optional=false) private Flight flight;
  @NotBlank private String passengerName; @NotBlank private String gender; @Min(0) private int age;
  @NotBlank private String seatClass; @Positive private double farePaid;
  private LocalDateTime bookedAt = LocalDateTime.now(); private boolean cancelled=false;
  public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getPnr(){return pnr;} public void setPnr(String v){pnr=v;}
  public Flight getFlight(){return flight;} public void setFlight(Flight v){flight=v;} public String getPassengerName(){return passengerName;}
  public void setPassengerName(String v){passengerName=v;} public String getGender(){return gender;} public void setGender(String v){gender=v;}
  public int getAge(){return age;} public void setAge(int v){age=v;} public String getSeatClass(){return seatClass;} public void setSeatClass(String v){seatClass=v;}
  public double getFarePaid(){return farePaid;} public void setFarePaid(double v){farePaid=v;} public LocalDateTime getBookedAt(){return bookedAt;}
  public void setBookedAt(LocalDateTime v){bookedAt=v;} public boolean isCancelled(){return cancelled;} public void setCancelled(boolean v){cancelled=v;}
}