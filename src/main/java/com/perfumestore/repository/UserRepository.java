package com.perfumestore.repository;

import com.perfumestore.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    List<User> findByFirstNameContaining(String name);

    List<User> findByLastNameContaining(String name);

    List<User> findByGender(User.Gender gender);

    List<User> findByNotesContaining(String notes);

    List<User> findByGenderAndNotesContaining(User.Gender gender, String notes);

    boolean existsByEmail(String email);

    Optional<User> findByEmail(String email);
}
