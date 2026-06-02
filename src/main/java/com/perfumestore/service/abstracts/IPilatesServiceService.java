package com.perfumestore.service.abstracts;

import com.perfumestore.dto.request.PilatesServiceRequest;
import com.perfumestore.dto.response.PilatesServiceResponse;

import java.util.List;

public interface IPilatesServiceService {
    List<PilatesServiceResponse> getAllServices();
    PilatesServiceResponse getServiceById(Long id);
    PilatesServiceResponse createService(PilatesServiceRequest request);
    PilatesServiceResponse updateService(Long id, PilatesServiceRequest request);
    void deleteService(Long id);
    List<PilatesServiceResponse> findByNameContaining(String name);
    List<PilatesServiceResponse> findByPriceLessThan(Double price);
}
