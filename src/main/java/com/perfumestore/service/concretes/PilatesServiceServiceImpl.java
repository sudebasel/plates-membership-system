package com.perfumestore.service.concretes;

import com.perfumestore.dto.request.PilatesServiceRequest;
import com.perfumestore.dto.response.PilatesServiceResponse;
import com.perfumestore.entity.PilatesService;
import com.perfumestore.exception.ResourceNotFoundException;
import com.perfumestore.mapper.PilatesServiceMapper;
import com.perfumestore.repository.PilatesServiceRepository;
import com.perfumestore.service.abstracts.IPilatesServiceService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PilatesServiceServiceImpl implements IPilatesServiceService {

    private final PilatesServiceRepository pilatesServiceRepository;
    private final PilatesServiceMapper pilatesServiceMapper;

    public PilatesServiceServiceImpl(PilatesServiceRepository pilatesServiceRepository, PilatesServiceMapper pilatesServiceMapper) {
        this.pilatesServiceRepository = pilatesServiceRepository;
        this.pilatesServiceMapper = pilatesServiceMapper;
    }

    @Override
    public List<PilatesServiceResponse> getAllServices() {
        return pilatesServiceRepository.findAll().stream()
                .map(pilatesServiceMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public PilatesServiceResponse getServiceById(Long id) {
        PilatesService pilatesService = pilatesServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        return pilatesServiceMapper.toResponse(pilatesService);
    }

    @Override
    public PilatesServiceResponse createService(PilatesServiceRequest request) {
        PilatesService pilatesService = pilatesServiceMapper.toEntity(request);
        PilatesService savedService = pilatesServiceRepository.save(pilatesService);
        return pilatesServiceMapper.toResponse(savedService);
    }

    @Override
    public PilatesServiceResponse updateService(Long id, PilatesServiceRequest request) {
        PilatesService pilatesService = pilatesServiceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));
        pilatesService.setName(request.getName());
        pilatesService.setDescription(request.getDescription());
        pilatesService.setDurationMinutes(request.getDurationMinutes());
        pilatesService.setPrice(request.getPrice());
        pilatesService.setMaxParticipants(request.getMaxParticipants());
        PilatesService updatedService = pilatesServiceRepository.save(pilatesService);
        return pilatesServiceMapper.toResponse(updatedService);
    }

    @Override
    public void deleteService(Long id) {
        if (!pilatesServiceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Service not found with id: " + id);
        }
        pilatesServiceRepository.deleteById(id);
    }

    @Override
    public List<PilatesServiceResponse> findByNameContaining(String name) {
        return pilatesServiceRepository.findByNameContaining(name).stream()
                .map(pilatesServiceMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<PilatesServiceResponse> findByPriceLessThan(Double price) {
        return pilatesServiceRepository.findByPriceLessThan(price).stream()
                .map(pilatesServiceMapper::toResponse)
                .collect(Collectors.toList());
    }
}
