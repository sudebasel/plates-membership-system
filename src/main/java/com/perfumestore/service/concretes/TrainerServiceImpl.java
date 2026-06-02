package com.perfumestore.service.concretes;

import com.perfumestore.dto.request.TrainerRequest;
import com.perfumestore.dto.response.TrainerResponse;
import com.perfumestore.entity.Trainer;
import com.perfumestore.entity.User;
import com.perfumestore.exception.BusinessException;
import com.perfumestore.exception.ResourceNotFoundException;
import com.perfumestore.mapper.TrainerMapper;
import com.perfumestore.repository.TrainerRepository;
import com.perfumestore.service.abstracts.ITrainerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TrainerServiceImpl implements ITrainerService {

    private final TrainerRepository trainerRepository;
    private final TrainerMapper trainerMapper;

    public TrainerServiceImpl(TrainerRepository trainerRepository, TrainerMapper trainerMapper) {
        this.trainerRepository = trainerRepository;
        this.trainerMapper = trainerMapper;
    }

    @Override
    public List<TrainerResponse> getAllTrainers() {
        return trainerRepository.findAll().stream()
                .map(trainerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TrainerResponse getTrainerById(Long id) {
        Trainer trainer = trainerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));
        return trainerMapper.toResponse(trainer);
    }

    @Override
    public TrainerResponse createTrainer(TrainerRequest request) {
        if (trainerRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already exists");
        }
        Trainer trainer = trainerMapper.toEntity(request);
        Trainer savedTrainer = trainerRepository.save(trainer);
        return trainerMapper.toResponse(savedTrainer);
    }

    @Override
    public TrainerResponse updateTrainer(Long id, TrainerRequest request) {
        Trainer trainer = trainerRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Trainer not found with id: " + id));
        trainer.setFirstName(request.getFirstName());
        trainer.setLastName(request.getLastName());
        trainer.setSpecialization(request.getSpecialization());
        trainer.setExperienceYears(request.getExperienceYears());
        trainer.setGender(User.Gender.valueOf(request.getGender().toUpperCase()));
        trainer.setNotes(request.getNotes());
        trainer.setHourlyRate(request.getHourlyRate());
        Trainer updatedTrainer = trainerRepository.save(trainer);
        return trainerMapper.toResponse(updatedTrainer);
    }

    @Override
    public void deleteTrainer(Long id) {
        if (!trainerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Trainer not found with id: " + id);
        }
        trainerRepository.deleteById(id);
    }

    @Override
    public List<TrainerResponse> findByNameContaining(String name) {
        return trainerRepository.findByFirstNameContaining(name).stream()
                .map(trainerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TrainerResponse> findByGender(String gender) {
        return trainerRepository.findByGender(User.Gender.valueOf(gender.toUpperCase())).stream()
                .map(trainerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TrainerResponse> findByNotesContaining(String notes) {
        return trainerRepository.findByNotesContaining(notes).stream()
                .map(trainerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TrainerResponse> findByGenderAndNotesContaining(String gender, String notes) {
        return trainerRepository.findByGenderAndNotesContaining(User.Gender.valueOf(gender.toUpperCase()), notes).stream()
                .map(trainerMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<TrainerResponse> findByPriceLessThan(Double price) {
        return trainerRepository.findByHourlyRateLessThan(price).stream()
                .map(trainerMapper::toResponse)
                .collect(Collectors.toList());
    }
}
