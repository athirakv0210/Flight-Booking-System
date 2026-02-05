package com.flightBooking.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking){
		return bookingService.createBooking(booking);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id){
		return bookingService.getBookingById(id);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBooking(){
		return bookingService.getAllBooking();
	}
	
	@GetMapping("/flight/{airline}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlight(@PathVariable String airline){
		return bookingService.getBookingByFlight(airline);
	}
	
	@GetMapping("/date/{bookingDate}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDate  bookingDate){
		return bookingService.getBookingByDate(bookingDate);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable BookingStatus status){
		return bookingService.getBookingByStatus(status);
	}
	
	@GetMapping("/passengers/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(@PathVariable Integer id){
		return bookingService.getAllPassengersInABooking(id);
	}
	
	@GetMapping("/payment/{id}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentDetailsOfABooking(@PathVariable Integer id){
		return bookingService.getPaymentDetailsOfABooking(id);
	}
	
	@PutMapping("/status/{id}")
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(@PathVariable Integer id,@RequestParam BookingStatus status){
		return bookingService.updateBookingStatus(id, status);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Integer id){
		return bookingService.deleteBooking(id);
	}
	
	@GetMapping("/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingsByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field )
	{
		return bookingService.getBookingsByPaginationAndSorting(pageNumber, pageSize, field);
	}
}
