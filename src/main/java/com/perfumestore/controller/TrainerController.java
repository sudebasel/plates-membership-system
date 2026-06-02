package com.perfumestore.controller;

import com.perfumestore.dto.request.TrainerRequest;
import com.perfumestore.dto.response.TrainerResponse;
import com.perfumestore.service.abstracts.ITrainerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController {

    private final ITrainerService trainerService;

    public TrainerController(ITrainerService trainerService) {
        this.trainerService = trainerService;
    }

    @GetMapping
    public ResponseEntity<List<TrainerResponse>> getAllTrainers() {
        return ResponseEntity.ok(trainerService.getAllTrainers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TrainerResponse> getTrainerById(@PathVariable Long id) {
        return ResponseEntity.ok(trainerService.getTrainerById(id));
    }

    @PostMapping
    public ResponseEntity<TrainerResponse> createTrainer(@Valid @RequestBody TrainerRequest request) {
        return ResponseEntity.ok(trainerService.createTrainer(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TrainerResponse> updateTrainer(@PathVariable Long id, @Valid @RequestBody TrainerRequest request) {
        return ResponseEntity.ok(trainerService.updateTrainer(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTrainer(@PathVariable Long id) {
        trainerService.deleteTrainer(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<TrainerResponse>> findByNameContaining(@RequestParam String name) {
        return ResponseEntity.ok(trainerService.findByNameContaining(name));
    }

    @GetMapping("/search/gender")
    public ResponseEntity<List<TrainerResponse>> findByGender(@RequestParam String gender) {
        return ResponseEntity.ok(trainerService.findByGender(gender));
    }

    @GetMapping("/search/notes")
    public ResponseEntity<List<TrainerResponse>> findByNotesContaining(@RequestParam String notes) {
        return ResponseEntity.ok(trainerService.findByNotesContaining(notes));
    }

    @GetMapping("/search/gender-notes")
    public ResponseEntity<List<TrainerResponse>> findByGenderAndNotesContaining(@RequestParam String gender, @RequestParam String notes) {
        return ResponseEntity.ok(trainerService.findByGenderAndNotesContaining(gender, notes));
    }

    @GetMapping("/search/price-less-than")
    public ResponseEntity<List<TrainerResponse>> findByPriceLessThan(@RequestParam Double price) {
        return ResponseEntity.ok(trainerService.findByPriceLessThan(price));
    }
}
