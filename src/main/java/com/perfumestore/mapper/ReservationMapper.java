package com.perfumestore.mapper;

import com.perfumestore.dto.response.ReservationResponse;
import com.perfumestore.entity.Reservation;
import org.springframework.stereotype.Component;

@Component
public class ReservationMapper {

    private final UserMapper userMapper;
    private final TrainerMapper trainerMapper;
    private final PilatesServiceMapper pilatesServiceMapper;

    public ReservationMapper(UserMapper userMapper, TrainerMapper trainerMapper, PilatesServiceMapper pilatesServiceMapper) {
        this.userMapper = userMapper;
        this.trainerMapper = trainerMapper;
        this.pilatesServiceMapper = pilatesServiceMapper;
    }

    public ReservationResponse toResponse(Reservation reservation) {
        if (reservation == null) return null;
        return ReservationResponse.builder()
                .id(reservation.getId())
                .reservationDateTime(reservation.getReservationDateTime())
                .status(reservation.getStatus() != null ? reservation.getStatus().name() : null)
                .participantCount(reservation.getParticipantCount())
                .user(userMapper.toResponse(reservation.getUser()))
                .trainer(trainerMapper.toResponse(reservation.getTrainer()))
                .pilatesService(pilatesServiceMapper.toResponse(reservation.getPilatesService()))
                .createdAt(reservation.getCreatedAt())
                .updatedAt(reservation.getUpdatedAt())
                .build();
    }
}
