package com.flightBooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightBooking.dao.BookingDao;
import com.flightBooking.dao.PassengerDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Booking;
import com.flightBooking.entity.Passenger;
import com.flightBooking.repository.BookingRepository;

@Service
public class PassengerService {
	
	@Autowired
	private PassengerDao passengerDao;
	
	 @Autowired
	 private BookingRepository bookingRepository;

	
	
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger){
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		if (passenger.getBooking() == null || passenger.getBooking().getId() == null) {
	        response.setStatusCode(HttpStatus.BAD_REQUEST.value());
	        response.setMessage("Booking information is missing");
	        response.setData(null);
	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
		Integer bookingId = passenger.getBooking().getId();
		 Booking existingBooking = bookingRepository.findById(bookingId).orElse(null);
	        if (existingBooking == null) {
	            response.setStatusCode(HttpStatus.NOT_FOUND.value());
	            response.setMessage("Booking not found with id: " + bookingId);
	            response.setData(null);
	            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
	        }
	        passenger.setBooking(existingBooking);
		Passenger savePassenger=passengerDao.addPassenger(passenger);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger Details Are Added");
		response.setData(savePassenger);
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(){
		ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Passenger Details Are Fetched");
		response.setData(passengerDao.getAllPassenger());
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id){
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger Details Are Fetched");
		response.setData(passengerDao.getPassengerById(id));
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerByContactNo(String contactNumber){
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger Details Are Fetched");
		response.setData(passengerDao.getPassengerByContactNo(contactNumber));
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassengerInfo(Passenger passenger){
		ResponseStructure<Passenger> response=new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger Record Updated Successfully");
		response.setData(passengerDao.updatePassengerInfo(passenger));
		return new ResponseEntity<ResponseStructure<Passenger>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByFlightId(Integer id){
		ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger Details Are Fetched");
		response.setData(passengerDao.getPassengerByFlightId(id));
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(Integer pn,Integer ps,String field)
	{
		ResponseStructure<Page<Passenger>> response=new ResponseStructure<Page<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching Records Retrived");
		response.setData(passengerDao.getPassengerByPaginationAndSorting(pn, ps, field));
		return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response,HttpStatus.OK);
	}
}
