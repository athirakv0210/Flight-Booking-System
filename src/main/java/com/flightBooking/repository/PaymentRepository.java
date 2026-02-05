package com.flightBooking.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.flightBooking.entity.ModeOfTransaction;
import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Integer>{
	
	@Query("select p from Payment p where p.status=:status")
	List<Payment> getPaymentByStatus(PaymentStatus status);
	
	@Query("select p from Payment p where p.modeOfTransaction=:modeOfTransaction")
	List<Payment> getPaymentByModeOfTransaction(ModeOfTransaction modeOfTransaction);

	@Query("select p from Payment p where p.booking.id=:id")
	Optional<Payment> getPaymentByBooking(Integer id);
	
	@Query("select p from Payment p where p.amount>:amount")
	List<Payment> fetchPaymentWhereAmountIsGreaterThanAValue(Double amount);
}
