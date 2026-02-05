package com.flightBooking.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightBooking.entity.Passenger;

public interface PassengerRepository extends JpaRepository<Passenger, Integer>{
	
	@Query("select p from Passenger p where p.contactNumber=:contactNumber")
	Optional<Passenger> getPassengerByContactNo(String contactNumber);
	
	@Query("select p from Passenger p where p.booking.flight.id=:id")
	List<Passenger> getPassengerByFlightId(Integer id);

}
