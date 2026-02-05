package com.flightBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Passenger;
import com.flightBooking.service.PassengerService;

@RestController
@RequestMapping("/passenger")
public class PassengerController {
	
	@Autowired
	private PassengerService passengerService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(@RequestBody Passenger passenger){
		return passengerService.addPassenger(passenger);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(){
		return passengerService.getAllPassenger();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(@PathVariable Integer id){
		return passengerService.getPassengerById(id);
	}
	
	@GetMapping("/contactNumber/{contactNumber}")
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerByContactNo(@PathVariable String contactNumber){
		return passengerService.getPassengerByContactNo(contactNumber);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Passenger>> updatePassengerInfo(@RequestBody Passenger passenger){
		return passengerService.updatePassengerInfo(passenger);
	}
	
	@GetMapping("/flight/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByFlightId(@PathVariable Integer id){
		return passengerService.getPassengerByFlightId(id);
	}
	
	@GetMapping("/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field )
	{
		return passengerService.getPassengerByPaginationAndSorting(pageNumber, pageSize, field);
	}
}
