package com.perfumestore.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PilatesServiceResponse {

    private Long id;
    private String name;
    private String description;
    private Integer durationMinutes;
    private Double price;
    private Integer maxParticipants;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
