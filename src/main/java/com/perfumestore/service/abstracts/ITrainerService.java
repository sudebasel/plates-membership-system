package com.perfumestore.service.abstracts;

import com.perfumestore.dto.request.TrainerRequest;
import com.perfumestore.dto.response.TrainerResponse;

import java.util.List;

public interface ITrainerService {
    List<TrainerResponse> getAllTrainers();
    TrainerResponse getTrainerById(Long id);
    TrainerResponse createTrainer(TrainerRequest request);
    TrainerResponse updateTrainer(Long id, TrainerRequest request);
    void deleteTrainer(Long id);
    List<TrainerResponse> findByNameContaining(String name);
    List<TrainerResponse> findByGender(String gender);
    List<TrainerResponse> findByNotesContaining(String notes);
    List<TrainerResponse> findByGenderAndNotesContaining(String gender, String notes);
    List<TrainerResponse> findByPriceLessThan(Double price);
}
