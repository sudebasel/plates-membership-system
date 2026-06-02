package com.perfumestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {

    @NotNull
    @Positive
    private Double amount;

    @NotBlank
    private String paymentMethod;

    @NotBlank
    @Size(max = 100)
    private String transactionId;

    @NotNull
    private Long userId;

    private Long membershipPackageId;
}
