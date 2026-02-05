package com.flightBooking.dao;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.BookingRepository;

@Repository
public class BookingDao {
	
	@Autowired
	private BookingRepository bookingRepository;
	
	public Booking createBooking(Booking booking) {
		return bookingRepository.save(booking);
	}
	
	public Booking getBookingById(Integer id) {
		Optional<Booking> opt=bookingRepository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public List<Booking> getAllBooking(){
		List<Booking> b=bookingRepository.findAll();
		if(!b.isEmpty()) {
			return b;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public List<Booking> getBookingByFlight(String airline){
		List<Booking> b=bookingRepository.getBookingByFlight(airline);
		if(!b.isEmpty()) {
			return b;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public List<Booking> getBookingByDate(LocalDate  bookingDate){
		List<Booking> b=bookingRepository.getBookingByDate(bookingDate);
		if(!b.isEmpty()) {
			return b;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public List<Booking> getBookingByStatus(BookingStatus status){
		List<Booking> b=bookingRepository.getBookingByStatus(status);
		if(!b.isEmpty()) {
			return b;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public List<Passenger>  getAllPassengersInABooking(Integer id){
		List<Passenger> p=bookingRepository.getAllPassengersInABooking(id);
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public List<Payment> getPaymentDetailsOfABooking(Integer id){
		List<Payment> p=bookingRepository.getPaymentDetailsOfABooking(id);
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Booking updateBookingStatus(Integer id,BookingStatus status) {
		if(id==null) {
			throw new IdNotFoundException("Booking Id Not Existing");
		}
		Optional<Booking> opt=bookingRepository.findById(id);
		if(opt.isPresent()) {
			Booking booking=opt.get();
			booking.setStatus(status);
			return bookingRepository.save(booking);
		}
		else {
			throw new IdNotFoundException("Booking Id Not Existing");
		}
	}
	
	public String deleteBooking(Integer id) {
		Optional<Booking> opt=bookingRepository.findById(id);
		if(opt.isPresent()) {
			bookingRepository.delete(opt.get());
			return "Deleted Booking ID : "+id;
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public Page<Booking> getBookingsByPaginationAndSorting(int pn,int ps,String field)
	{
		Page<Booking> bookings=bookingRepository.findAll(PageRequest.of(pn, ps, Sort.by(field).ascending()));
		if(!bookings.isEmpty())
		{
			return bookings;
		}
		else
		{
			throw new NoRecordAvailableException("No record in db");
		}
	}
}
