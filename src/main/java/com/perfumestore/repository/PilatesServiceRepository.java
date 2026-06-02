package com.perfumestore.repository;

import com.perfumestore.entity.PilatesService;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PilatesServiceRepository extends JpaRepository<PilatesService, Long> {

    List<PilatesService> findByNameContaining(String name);

    List<PilatesService> findByPriceLessThan(Double price);

    Optional<PilatesService> findByName(String name);
}
