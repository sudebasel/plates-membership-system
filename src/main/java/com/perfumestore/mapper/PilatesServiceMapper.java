package com.perfumestore.mapper;

import com.perfumestore.dto.request.PilatesServiceRequest;
import com.perfumestore.dto.response.PilatesServiceResponse;
import com.perfumestore.entity.PilatesService;
import org.springframework.stereotype.Component;

@Component
public class PilatesServiceMapper {

    public PilatesServiceResponse toResponse(PilatesService pilatesService) {
        if (pilatesService == null) return null;
        return PilatesServiceResponse.builder()
                .id(pilatesService.getId())
                .name(pilatesService.getName())
                .description(pilatesService.getDescription())
                .durationMinutes(pilatesService.getDurationMinutes())
                .price(pilatesService.getPrice())
                .maxParticipants(pilatesService.getMaxParticipants())
                .createdAt(pilatesService.getCreatedAt())
                .updatedAt(pilatesService.getUpdatedAt())
                .build();
    }

    public PilatesService toEntity(PilatesServiceRequest request) {
        if (request == null) return null;
        return PilatesService.builder()
                .name(request.getName())
                .description(request.getDescription())
                .durationMinutes(request.getDurationMinutes())
                .price(request.getPrice())
                .maxParticipants(request.getMaxParticipants())
                .build();
    }
}
