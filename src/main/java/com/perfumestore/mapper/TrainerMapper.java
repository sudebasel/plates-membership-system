package com.perfumestore.mapper;

import com.perfumestore.dto.request.TrainerRequest;
import com.perfumestore.dto.response.TrainerResponse;
import com.perfumestore.entity.Trainer;
import com.perfumestore.entity.User;
import org.springframework.stereotype.Component;

@Component
public class TrainerMapper {

    public TrainerResponse toResponse(Trainer trainer) {
        if (trainer == null) return null;
        return TrainerResponse.builder()
                .id(trainer.getId())
                .firstName(trainer.getFirstName())
                .lastName(trainer.getLastName())
                .email(trainer.getEmail())
                .specialization(trainer.getSpecialization())
                .experienceYears(trainer.getExperienceYears())
                .gender(trainer.getGender() != null ? trainer.getGender().name() : null)
                .notes(trainer.getNotes())
                .hourlyRate(trainer.getHourlyRate())
                .createdAt(trainer.getCreatedAt())
                .updatedAt(trainer.getUpdatedAt())
                .build();
    }

    public Trainer toEntity(TrainerRequest request) {
        if (request == null) return null;
        return Trainer.builder()
                .firstName(request.getFirstName())
                .lastName(request.getLastName())
                .email(request.getEmail())
                .specialization(request.getSpecialization())
                .experienceYears(request.getExperienceYears())
                .gender(request.getGender() != null ? User.Gender.valueOf(request.getGender()) : null)
                .notes(request.getNotes())
                .hourlyRate(request.getHourlyRate())
                .build();
    }
}
