package com.perfumestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PilatesServiceRequest {

    @NotBlank
    @Size(max = 100)
    private String name;

    @NotBlank
    @Size(max = 500)
    private String description;

    @NotNull
    @Positive
    private Integer durationMinutes;

    @NotNull
    @Positive
    private Double price;

    @NotNull
    @Positive
    private Integer maxParticipants;
}
