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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.ModeOfTransaction;
import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentStatus;
import com.flightBooking.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {
	
	@Autowired
	private PaymentService paymentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(@RequestBody Payment payment){
		return paymentService.recordPayment(payment);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(){
		return paymentService.getAllPayment();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(@PathVariable Integer id){
		return paymentService.getPaymentById(id);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(@PathVariable PaymentStatus status){
		return paymentService.getPaymentByStatus(status);
	}
	
	@GetMapping("/modeOfTransaction/{modeOfTransaction}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(@PathVariable ModeOfTransaction modeOfTransaction){
		return paymentService.getPaymentByModeOfTransaction(modeOfTransaction);
	}
	
	@GetMapping("/bookingId/{id}")
	public ResponseEntity<ResponseStructure<Payment>> getPaymentByBooking(@PathVariable Integer id){
		return paymentService.getPaymentByBooking(id);
	}
	
	@PutMapping("/status/{id}/{status}")
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(@PathVariable Integer id,@PathVariable PaymentStatus status){
		return paymentService.updatePaymentStatus(id, status);
	}
	
	@GetMapping("/amount/greater/{amount}")
	public ResponseEntity<ResponseStructure<List<Payment>>> fetchPaymentWhereAmountIsGreaterThanAValue(@PathVariable Double amount){
		return paymentService.fetchPaymentWhereAmountIsGreaterThanAValue(amount);
	}
	
	@GetMapping("/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentsByPaginationAndSorting(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field )
	{
		return paymentService.getPaymentsByPaginationAndSorting(pageNumber, pageSize, field);
	}
}
