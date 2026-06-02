package com.perfumestore.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembershipPackageResponse {

    private Long id;
    private String name;
    private String description;
    private String packageType;
    private Double price;
    private Integer durationMonths;
    private Integer sessionCount;
    private Boolean hasPersonalTrainer;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
