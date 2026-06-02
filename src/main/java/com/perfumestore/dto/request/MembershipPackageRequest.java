package com.perfumestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembershipPackageRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 500)
    private String description;

    @NotNull
    private String packageType;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    @Positive
    private Integer durationMonths;

    @NotNull
    @Positive
    private Integer sessionCount;

    @NotNull
    private Boolean hasPersonalTrainer;
}
