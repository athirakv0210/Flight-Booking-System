package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Flight;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.FlightRepository;

@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepository flightRepository;
	
	public Flight addFlight(Flight flight) {
		return flightRepository.save(flight);
	}
	
	public List<Flight> getAllFlight(){
		List<Flight> f=flightRepository.findAll();
		if(!f.isEmpty()) {
			return f;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Flight getFlightById(Integer id) {
		Optional<Flight> opt=flightRepository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public List<Flight> getFlightBySourceAndDestination(String source,String destination){
		List<Flight> f=flightRepository.getFlightBySourceAndDestination(source, destination);
		if(!f.isEmpty()) {
			return f;
		}
		else {
			throw new NoRecordAvailableException("No Matching Record Available");
		}
	}
	
	public List<Flight> getFlightByAirine(String airline){
		List<Flight> f=flightRepository.getFlightByAirine(airline);
		if(!f.isEmpty()) {
			return f;
		}
		else {
			throw new NoRecordAvailableException("No Matching Record Available");
		}
	}
	
	public Flight updateFlight(Flight flight) {
		if(flight.getId()==null) {
			throw new IdNotFoundException("Id Not Existing");
		}
		Optional<Flight> opt=flightRepository.findById(flight.getId());
		if(opt.isPresent()) {
			return flightRepository.save(flight);
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public String deleteFlight(Integer id) {
		Optional<Flight> opt=flightRepository.findById(id);
		if(opt.isPresent()) {
			flightRepository.delete(opt.get());
			return "Deleted Flight ID : "+id;
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public Page<Flight> getFlightByPaginationAndSorting(int pn,int ps,String field)
	{
		Page<Flight> flights=flightRepository.findAll(PageRequest.of(pn, ps, Sort.by(field).ascending()));
		if(!flights.isEmpty())
		{
			return flights;
		}
		else
		{
			throw new NoRecordAvailableException("No record in db");
		}
	}
}
