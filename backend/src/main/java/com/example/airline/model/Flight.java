package com.example.airline.model;
import jakarta.persistence.*; import jakarta.validation.constraints.*; import java.time.*;
@Entity @Table(name="flights")
public class Flight {
  @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
  @NotBlank @Column(unique=true) private String code;
  @NotBlank private String name; @NotBlank private String source; @NotBlank private String destination;
  @NotNull private LocalDate travelDate; @NotNull private LocalTime departureTime; @NotNull private LocalTime arrivalTime;
  @Min(0) private int economySeats; @Min(0) private int businessSeats;
  @Positive private double economyFare; @Positive private double businessFare;
  public Long getId(){return id;} public void setId(Long id){this.id=id;} public String getCode(){return code;} public void setCode(String v){code=v;}
  public String getName(){return name;} public void setName(String v){name=v;} public String getSource(){return source;} public void setSource(String v){source=v;}
  public String getDestination(){return destination;} public void setDestination(String v){destination=v;} public LocalDate getTravelDate(){return travelDate;}
  public void setTravelDate(LocalDate v){travelDate=v;} public LocalTime getDepartureTime(){return departureTime;} public void setDepartureTime(LocalTime v){departureTime=v;}
  public LocalTime getArrivalTime(){return arrivalTime;} public void setArrivalTime(LocalTime v){arrivalTime=v;} public int getEconomySeats(){return economySeats;}
  public void setEconomySeats(int v){economySeats=v;} public int getBusinessSeats(){return businessSeats;} public void setBusinessSeats(int v){businessSeats=v;}
  public double getEconomyFare(){return economyFare;} public void setEconomyFare(double v){economyFare=v;} public double getBusinessFare(){return businessFare;}
  public void setBusinessFare(double v){businessFare=v;}
}