package com.flightBooking.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;

public interface BookingRepository extends JpaRepository<Booking, Integer>{
	
	@Query("select b from Booking b where b.flight.airline=:airline")
	List<Booking> getBookingByFlight(String airline);
	
	@Query("select b from Booking b where DATE(b.bookingDate)=:bookingDate")
	List<Booking> getBookingByDate(LocalDate  bookingDate);
	
	@Query("select b from Booking b where b.status=:status")
	List<Booking> getBookingByStatus(BookingStatus status);
	
	@Query("select b.passenger from Booking b where b.id = :id")
	List<Passenger> getAllPassengersInABooking(Integer id);
	
	@Query("select b.payment from Booking b where b.id = :id")
	List<Payment> getPaymentDetailsOfABooking(Integer id);
}
