package com.perfumestore.service.concretes;

import com.perfumestore.dto.request.ReservationRequest;
import com.perfumestore.dto.response.ReservationResponse;
import com.perfumestore.entity.*;
import com.perfumestore.exception.BusinessException;
import com.perfumestore.exception.ResourceNotFoundException;
import com.perfumestore.mapper.ReservationMapper;
import com.perfumestore.repository.ReservationRepository;
import com.perfumestore.repository.TrainerRepository;
import com.perfumestore.repository.PilatesServiceRepository;
import com.perfumestore.repository.UserRepository;
import com.perfumestore.service.abstracts.IReservationService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationServiceImpl implements IReservationService {

    private final ReservationRepository reservationRepository;
    private final UserRepository userRepository;
    private final TrainerRepository trainerRepository;
    private final PilatesServiceRepository pilatesServiceRepository;
    private final ReservationMapper reservationMapper;

    public ReservationServiceImpl(ReservationRepository reservationRepository, UserRepository userRepository, TrainerRepository trainerRepository, PilatesServiceRepository pilatesServiceRepository, ReservationMapper reservationMapper) {
        this.reservationRepository = reservationRepository;
        this.userRepository = userRepository;
        this.trainerRepository = trainerRepository;
        this.pilatesServiceRepository = pilatesServiceRepository;
        this.reservationMapper = reservationMapper;
    }

    @Override
    public List<ReservationResponse> getAllReservations() {
        return reservationRepository.findAll().stream()
                .sorted(Comparator.comparing(this::getPriority).reversed())
                .map(reservationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public ReservationResponse getReservationById(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));
        return reservationMapper.toResponse(reservation);
    }

    @Override
    @Transactional
    public ReservationResponse createReservation(ReservationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        PilatesService pilatesService = pilatesServiceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Service not found"));

        List<Reservation> existingReservations = reservationRepository.findByUserAndDateTime(user.getId(), request.getReservationDateTime());
        if (!existingReservations.isEmpty()) {
            throw new BusinessException("You already have a reservation at this time");
        }

        if (request.getTrainerId() != null) {
            List<Reservation> trainerReservations = reservationRepository.findByTrainerAndDateTime(request.getTrainerId(), request.getReservationDateTime());
            if (!trainerReservations.isEmpty()) {
                throw new BusinessException("Trainer is not available at this time");
            }
        }

        Long currentCount = reservationRepository.countByDateTime(request.getReservationDateTime());
        if (currentCount >= pilatesService.getMaxParticipants()) {
            throw new BusinessException("Session is full at this time");
        }

        Reservation reservation = Reservation.builder()
                .reservationDateTime(request.getReservationDateTime())
                .status(Reservation.ReservationStatus.PENDING)
                .participantCount(request.getParticipantCount())
                .user(user)
                .pilatesService(pilatesService)
                .build();

        if (request.getTrainerId() != null) {
            Trainer trainer = trainerRepository.findById(request.getTrainerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Trainer not found"));
            reservation.setTrainer(trainer);
        }

        Reservation savedReservation = reservationRepository.save(reservation);
        return reservationMapper.toResponse(savedReservation);
    }

    @Override
    @Transactional
    public ReservationResponse updateReservation(Long id, ReservationRequest request) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Reservation not found with id: " + id));

        PilatesService pilatesService = pilatesServiceRepository.findById(request.getServiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Service not found"));

        if (request.getTrainerId() != null) {
            List<Reservation> trainerReservations = reservationRepository.findByTrainerAndDateTime(request.getTrainerId(), request.getReservationDateTime());
            if (!trainerReservations.isEmpty() && !trainerReservations.get(0).getId().equals(id)) {
                throw new BusinessException("Trainer is not available at this time");
            }
            Trainer trainer = trainerRepository.findById(request.getTrainerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Trainer not found"));
            reservation.setTrainer(trainer);
        }

        reservation.setReservationDateTime(request.getReservationDateTime());
        reservation.setParticipantCount(request.getParticipantCount());
        reservation.setPilatesService(pilatesService);

        Reservation updatedReservation = reservationRepository.save(reservation);
        return reservationMapper.toResponse(updatedReservation);
    }

    @Override
    public void deleteReservation(Long id) {
        if (!reservationRepository.existsById(id)) {
            throw new ResourceNotFoundException("Reservation not found with id: " + id);
        }
        reservationRepository.deleteById(id);
    }

    @Override
    public List<ReservationResponse> getReservationsByUserId(Long userId) {
        return reservationRepository.findByUserId(userId).stream()
                .sorted(Comparator.comparing(this::getPriority).reversed())
                .map(reservationMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<ReservationResponse> getReservationsByTrainerId(Long trainerId) {
        return reservationRepository.findByTrainerId(trainerId).stream()
                .map(reservationMapper::toResponse)
                .collect(Collectors.toList());
    }

    private int getPriority(Reservation reservation) {
        if (reservation.getUser() != null && reservation.getUser().getMembershipPackage() != null) {
            MembershipPackage.PackageType type = reservation.getUser().getMembershipPackage().getPackageType();
            if (type == MembershipPackage.PackageType.PLATINUM) return 3;
            if (type == MembershipPackage.PackageType.GOLD) return 2;
            if (type == MembershipPackage.PackageType.STANDARD) return 1;
        }
        return 0;
    }
}
