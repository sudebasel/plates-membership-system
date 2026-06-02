package com.perfumestore.service.abstracts;

import com.perfumestore.dto.request.PaymentRequest;
import com.perfumestore.dto.response.PaymentResponse;

import java.util.List;

public interface IPaymentService {
    List<PaymentResponse> getAllPayments();
    PaymentResponse getPaymentById(Long id);
    PaymentResponse createPayment(PaymentRequest request);
    PaymentResponse updatePayment(Long id, PaymentRequest request);
    void deletePayment(Long id);
    List<PaymentResponse> getPaymentsByUserId(Long userId);
}
