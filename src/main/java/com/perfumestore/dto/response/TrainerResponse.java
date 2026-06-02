package com.perfumestore.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainerResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String specialization;
    private Integer experienceYears;
    private String gender;
    private String notes;
    private Double hourlyRate;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
