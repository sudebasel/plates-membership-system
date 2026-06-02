package com.perfumestore.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReservationRequest {

    @NotNull
    private LocalDateTime reservationDateTime;

    @NotNull
    @Positive
    private Integer participantCount;

    @NotNull
    private Long userId;

    private Long trainerId;

    @NotNull
    private Long serviceId;
}
