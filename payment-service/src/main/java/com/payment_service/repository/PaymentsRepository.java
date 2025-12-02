package com.payment_service.repository;

import com.payment_service.entity.Payments;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PaymentsRepository extends JpaRepository<Payments, Long> {


    Payments findByPaymentIntentId(String paymentIntentId);
    Payments findTopByBookingIdOrderByIdDesc(Long bookingId);
    List<Payments> findByBookingIdOrderByIdDesc(Long bookingId);
}