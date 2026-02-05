package com.flightBooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightBooking.dao.FlightDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Flight;

@Service
public class FlightService {
	
	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight){
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight Record Added");
		response.setData(flightDao.addFlight(flight));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlight(){
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Flight Details Are Fetched");
		response.setData(flightDao.getAllFlight());
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Integer id){
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight Found");
		response.setData(flightDao.getFlightById(id));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightBySourceAndDestination(String source,String destination){
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Flight Details Are Fetched");
		response.setData(flightDao.getFlightBySourceAndDestination(source, destination));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightByAirine(String airline){
		ResponseStructure<List<Flight>> response=new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Flight Details Are Fetched");
		response.setData(flightDao.getFlightByAirine(airline));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight){
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight Record Updated Successfully");
		response.setData(flightDao.updateFlight(flight));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id){
		ResponseStructure<String> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.OK.value());
        response.setMessage("Flight deleted successfully");
        response.setData(flightDao.deleteFlight(id));
        
        return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightByPaginationAndSorting(Integer pn,Integer ps,String field)
	{
		ResponseStructure<Page<Flight>> response=new ResponseStructure<Page<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching Records Retrived");
		response.setData(flightDao.getFlightByPaginationAndSorting(pn, ps, field));
		return new ResponseEntity<ResponseStructure<Page<Flight>>>(response,HttpStatus.OK);
	}
}
