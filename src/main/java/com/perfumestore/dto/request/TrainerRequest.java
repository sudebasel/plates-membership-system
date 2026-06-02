package com.perfumestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainerRequest {

    @NotBlank
    @Size(max = 50)
    private String firstName;

    @NotBlank
    @Size(max = 50)
    private String lastName;

    @NotBlank
    @Email
    @Size(max = 100)
    private String email;

    @NotBlank
    @Size(max = 100)
    private String specialization;

    @NotNull
    @Positive
    private Integer experienceYears;

    @NotNull
    private String gender;

    @Size(max = 500)
    private String notes;

    @NotNull
    @Positive
    private Double hourlyRate;
}
