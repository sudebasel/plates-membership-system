package com.perfumestore.repository;

import com.perfumestore.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    List<Reservation> findByUserId(Long userId);

    List<Reservation> findByTrainerId(Long trainerId);

    List<Reservation> findByPilatesServiceId(Long serviceId);

    List<Reservation> findByStatus(Reservation.ReservationStatus status);

    @Query("SELECT r FROM Reservation r WHERE r.trainer.id = :trainerId AND r.reservationDateTime = :dateTime AND r.status <> 'CANCELLED'")
    List<Reservation> findByTrainerAndDateTime(@Param("trainerId") Long trainerId, @Param("dateTime") LocalDateTime dateTime);

    @Query("SELECT r FROM Reservation r WHERE r.user.id = :userId AND r.reservationDateTime = :dateTime AND r.status <> 'CANCELLED'")
    List<Reservation> findByUserAndDateTime(@Param("userId") Long userId, @Param("dateTime") LocalDateTime dateTime);

    @Query("SELECT COUNT(r) FROM Reservation r WHERE r.reservationDateTime = :dateTime AND r.status <> 'CANCELLED'")
    Long countByDateTime(@Param("dateTime") LocalDateTime dateTime);
}
