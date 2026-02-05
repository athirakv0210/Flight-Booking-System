package com.flightBooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightBooking.entity.Flight;

public interface FlightRepository  extends JpaRepository<Flight, Integer>{
	
	@Query("select f from Flight f where f.source=:source and f.destination=:destination")
	List<Flight> getFlightBySourceAndDestination(String source,String destination);
	
	@Query("select f from Flight f where f.airline=:airline")
	List<Flight> getFlightByAirine(String airline);
	
	

}
