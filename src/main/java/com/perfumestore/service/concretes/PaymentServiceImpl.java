package com.perfumestore.service.concretes;

import com.perfumestore.dto.request.PaymentRequest;
import com.perfumestore.dto.response.PaymentResponse;
import com.perfumestore.entity.MembershipPackage;
import com.perfumestore.entity.Payment;
import com.perfumestore.entity.User;
import com.perfumestore.exception.ResourceNotFoundException;
import com.perfumestore.mapper.PaymentMapper;
import com.perfumestore.repository.MembershipPackageRepository;
import com.perfumestore.repository.PaymentRepository;
import com.perfumestore.repository.UserRepository;
import com.perfumestore.service.abstracts.IPaymentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PaymentServiceImpl implements IPaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final MembershipPackageRepository membershipPackageRepository;
    private final PaymentMapper paymentMapper;

    public PaymentServiceImpl(PaymentRepository paymentRepository, UserRepository userRepository, MembershipPackageRepository membershipPackageRepository, PaymentMapper paymentMapper) {
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
        this.membershipPackageRepository = membershipPackageRepository;
        this.paymentMapper = paymentMapper;
    }

    @Override
    public List<PaymentResponse> getAllPayments() {
        return paymentRepository.findAll().stream()
                .map(paymentMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PaymentResponse getPaymentById(Long id) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        return paymentMapper.toResponse(payment);
    }

    @Override
    @Transactional
    public PaymentResponse createPayment(PaymentRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Payment payment = Payment.builder()
                .amount(request.getAmount())
                .paymentMethod(Payment.PaymentMethod.valueOf(request.getPaymentMethod().toUpperCase()))
                .status(Payment.PaymentStatus.COMPLETED)
                .transactionId(request.getTransactionId())
                .user(user)
                .build();

        if (request.getMembershipPackageId() != null) {
            MembershipPackage membershipPackage = membershipPackageRepository.findById(request.getMembershipPackageId())
                    .orElseThrow(() -> new ResourceNotFoundException("Membership package not found"));
            payment.setMembershipPackage(membershipPackage);
            user.setMembershipPackage(membershipPackage);
            userRepository.save(user);
        }

        Payment savedPayment = paymentRepository.save(payment);
        return paymentMapper.toResponse(savedPayment);
    }

    @Override
    @Transactional
    public PaymentResponse updatePayment(Long id, PaymentRequest request) {
        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Payment not found with id: " + id));
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(Payment.PaymentMethod.valueOf(request.getPaymentMethod().toUpperCase()));
        payment.setTransactionId(request.getTransactionId());
        Payment updatedPayment = paymentRepository.save(payment);
        return paymentMapper.toResponse(updatedPayment);
    }

    @Override
    public void deletePayment(Long id) {
        if (!paymentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Payment not found with id: " + id);
        }
        paymentRepository.deleteById(id);
    }

    @Override
    public List<PaymentResponse> getPaymentsByUserId(Long userId) {
        return paymentRepository.findByUserId(userId).stream()
                .map(paymentMapper::toResponse)
                .collect(Collectors.toList());
    }
}
