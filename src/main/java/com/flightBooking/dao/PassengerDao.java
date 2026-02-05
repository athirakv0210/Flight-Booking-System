package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Passenger;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.PassengerRepository;

@Repository
public class PassengerDao {
	
	@Autowired
	private PassengerRepository passengerRepository;
	
	public Passenger addPassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}
	
	public List<Passenger> getAllPassenger(){
		List<Passenger> p=passengerRepository.findAll();
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Passenger getPassengerById(Integer id) {
		Optional<Passenger> opt=passengerRepository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new IdNotFoundException("Id Bot Existing");
		}
	}
	
	public Passenger getPassengerByContactNo(String contactNumber) {
		Optional<Passenger> opt=passengerRepository.getPassengerByContactNo(contactNumber);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Passenger updatePassengerInfo(Passenger passenger) {
		if(passenger.getId()==null) {
			throw new IdNotFoundException("Id Not Existing");
		}
		Optional<Passenger> opt=passengerRepository.findById(passenger.getId());
		if(opt.isPresent()) {
			return passengerRepository.save(passenger);
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public List<Passenger> getPassengerByFlightId(Integer id){
		List<Passenger> p=passengerRepository.getPassengerByFlightId(id);
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Page<Passenger> getPassengerByPaginationAndSorting(int pn,int ps,String field)
	{
		Page<Passenger> passengers=passengerRepository.findAll(PageRequest.of(pn, ps, Sort.by(field).ascending()));
		if(!passengers.isEmpty())
		{
			return passengers;
		}
		else
		{
			throw new NoRecordAvailableException("No record in db");
		}
	}
}
