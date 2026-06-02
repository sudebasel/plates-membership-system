package com.perfumestore.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationResponse {

    private Long id;
    private LocalDateTime reservationDateTime;
    private String status;
    private Integer participantCount;
    private UserResponse user;
    private TrainerResponse trainer;
    private PilatesServiceResponse pilatesService;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
