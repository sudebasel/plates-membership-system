package com.perfumestore.service.abstracts;

import com.perfumestore.dto.request.ReservationRequest;
import com.perfumestore.dto.response.ReservationResponse;

import java.util.List;

public interface IReservationService {
    List<ReservationResponse> getAllReservations();
    ReservationResponse getReservationById(Long id);
    ReservationResponse createReservation(ReservationRequest request);
    ReservationResponse updateReservation(Long id, ReservationRequest request);
    void deleteReservation(Long id);
    List<ReservationResponse> getReservationsByUserId(Long userId);
    List<ReservationResponse> getReservationsByTrainerId(Long trainerId);
}
