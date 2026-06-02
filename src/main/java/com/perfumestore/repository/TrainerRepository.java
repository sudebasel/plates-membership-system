package com.perfumestore.repository;

import com.perfumestore.entity.Trainer;
import com.perfumestore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainerRepository extends JpaRepository<Trainer, Long> {

    List<Trainer> findByFirstNameContaining(String name);

    List<Trainer> findByLastNameContaining(String name);

    List<Trainer> findBySpecializationContaining(String specialization);

    List<Trainer> findByGender(User.Gender gender);

    List<Trainer> findByNotesContaining(String notes);

    List<Trainer> findByGenderAndNotesContaining(User.Gender gender, String notes);

    List<Trainer> findByHourlyRateLessThan(Double price);

    boolean existsByEmail(String email);
}
