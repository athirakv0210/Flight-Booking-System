package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.ModeOfTransaction;
import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentStatus;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.PaymentRepository;

@Repository
public class PaymentDao {
	
	@Autowired
	private PaymentRepository paymentRepository;
	
	public Payment recordPayment(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	public List<Payment> getAllPayment(){
		List<Payment> p=paymentRepository.findAll();
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Payment getPaymentById(Integer id) {
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public List<Payment> getPaymentByStatus(PaymentStatus status){
		List<Payment> p=paymentRepository.getPaymentByStatus(status);
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public List<Payment> getPaymentByModeOfTransaction(ModeOfTransaction modeOfTransaction){
		List<Payment> p=paymentRepository.getPaymentByModeOfTransaction(modeOfTransaction);
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Payment getPaymentByBooking(Integer id) {
		Optional<Payment> opt=paymentRepository.getPaymentByBooking(id);
		if(opt.isPresent()) {
			return opt.get();
		}
		else {
			throw new IdNotFoundException("Id Not Existing");
		}
	}
	
	public Payment updatePaymentStatus(Integer id,PaymentStatus status) {
		if(id==null) {
			throw new IdNotFoundException("Payment id not existing");
		}
		Optional<Payment> opt=paymentRepository.findById(id);
		if(opt.isPresent()) {
			Payment payment=opt.get();
			payment.setStatus(status);
			return paymentRepository.save(payment);
		}
		else {
			throw new IdNotFoundException("Payment id not existing");
		}
	}
	
	public List<Payment> fetchPaymentWhereAmountIsGreaterThanAValue(Double amount){
		List<Payment> p=paymentRepository.fetchPaymentWhereAmountIsGreaterThanAValue(amount);
		if(!p.isEmpty()) {
			return p;
		}
		else {
			throw new NoRecordAvailableException("No Record Available");
		}
	}
	
	public Page<Payment> getPaymentsByPaginationAndSorting(int pn,int ps,String field)
	{
		Page<Payment> payments=paymentRepository.findAll(PageRequest.of(pn, ps, Sort.by(field).ascending()));
		if(!payments.isEmpty())
		{
			return payments;
		}
		else
		{
			throw new NoRecordAvailableException("No record in db");
		}
	}
}
