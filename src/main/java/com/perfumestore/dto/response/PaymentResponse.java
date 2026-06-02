package com.perfumestore.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentResponse {

    private Long id;
    private Double amount;
    private String paymentMethod;
    private String status;
    private String transactionId;
    private UserResponse user;
    private MembershipPackageResponse membershipPackage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
