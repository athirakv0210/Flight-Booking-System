package com.flightBooking.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import com.flightBooking.dao.BookingDao;
import com.flightBooking.dao.PaymentDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Booking;
import com.flightBooking.entity.ModeOfTransaction;
import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentStatus;

@Service
public class PaymentService {
	
	@Autowired
	private PaymentDao paymentDao;
	
	@Autowired
	private BookingDao bookingDao;
	
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(Payment payment){
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		if (payment.getBooking() == null || payment.getBooking().getId() == null) {
            response.setStatusCode(HttpStatus.BAD_REQUEST.value());
            response.setMessage("Booking information is missing");
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }
		Integer bookingId = payment.getBooking().getId();
        Booking existingBooking = bookingDao.getBookingById(bookingId); 
        if (existingBooking == null) {
            response.setStatusCode(HttpStatus.NOT_FOUND.value());
            response.setMessage("Booking not found with id: " + bookingId);
            response.setData(null);
            return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
        }
        payment.setBooking(existingBooking);
        Payment savedPayment = paymentDao.recordPayment(payment);
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment Details Recorded");
		response.setData(savedPayment);
		
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Payment Details are Fetched");
		response.setData(paymentDao.getAllPayment());
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id){
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment Details are Fetched");
		response.setData(paymentDao.getPaymentById(id));
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(PaymentStatus status){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Payment Details are Fetched");
		response.setData(paymentDao.getPaymentByStatus(status));
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(ModeOfTransaction modeOfTransaction){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Payment Details are Fetched");
		response.setData(paymentDao.getPaymentByModeOfTransaction(modeOfTransaction));
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getPaymentByBooking(Integer id){
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment Details are Fetched");
		response.setData(paymentDao.getPaymentByBooking(id));
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Integer id,PaymentStatus status){
		ResponseStructure<Payment> response=new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment Status Updated Fetched");
		response.setData(paymentDao.updatePaymentStatus(id, status));
		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> fetchPaymentWhereAmountIsGreaterThanAValue(Double amount){
		ResponseStructure<List<Payment>> response=new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("All Payment Details are Fetched");
		response.setData(paymentDao.fetchPaymentWhereAmountIsGreaterThanAValue(amount));
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentsByPaginationAndSorting(Integer pn,Integer ps,String field)
	{
		ResponseStructure<Page<Payment>> response=new ResponseStructure<Page<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Matching Records Retrived");
		response.setData(paymentDao.getPaymentsByPaginationAndSorting(pn, ps, field));
		return new ResponseEntity<ResponseStructure<Page<Payment>>>(response,HttpStatus.OK);
	}
}
