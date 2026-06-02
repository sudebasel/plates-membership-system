package com.perfumestore.mapper;

import com.perfumestore.dto.response.PaymentResponse;
import com.perfumestore.entity.Payment;
import org.springframework.stereotype.Component;

@Component
public class PaymentMapper {

    private final UserMapper userMapper;
    private final MembershipPackageMapper membershipPackageMapper;

    public PaymentMapper(UserMapper userMapper, MembershipPackageMapper membershipPackageMapper) {
        this.userMapper = userMapper;
        this.membershipPackageMapper = membershipPackageMapper;
    }

    public PaymentResponse toResponse(Payment payment) {
        if (payment == null) return null;
        return PaymentResponse.builder()
                .id(payment.getId())
                .amount(payment.getAmount())
                .paymentMethod(payment.getPaymentMethod() != null ? payment.getPaymentMethod().name() : null)
                .status(payment.getStatus() != null ? payment.getStatus().name() : null)
                .transactionId(payment.getTransactionId())
                .user(userMapper.toResponse(payment.getUser()))
                .membershipPackage(membershipPackageMapper.toResponse(payment.getMembershipPackage()))
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }
}
