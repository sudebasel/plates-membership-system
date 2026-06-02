package com.perfumestore.controller;

import com.perfumestore.dto.request.PilatesServiceRequest;
import com.perfumestore.dto.response.PilatesServiceResponse;
import com.perfumestore.service.abstracts.IPilatesServiceService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
public class PilatesServiceController {

    private final IPilatesServiceService pilatesServiceService;

    public PilatesServiceController(IPilatesServiceService pilatesServiceService) {
        this.pilatesServiceService = pilatesServiceService;
    }

    @GetMapping
    public ResponseEntity<List<PilatesServiceResponse>> getAllServices() {
        return ResponseEntity.ok(pilatesServiceService.getAllServices());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PilatesServiceResponse> getServiceById(@PathVariable Long id) {
        return ResponseEntity.ok(pilatesServiceService.getServiceById(id));
    }

    @PostMapping
    public ResponseEntity<PilatesServiceResponse> createService(@Valid @RequestBody PilatesServiceRequest request) {
        return ResponseEntity.ok(pilatesServiceService.createService(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PilatesServiceResponse> updateService(@PathVariable Long id, @Valid @RequestBody PilatesServiceRequest request) {
        return ResponseEntity.ok(pilatesServiceService.updateService(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteService(@PathVariable Long id) {
        pilatesServiceService.deleteService(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<PilatesServiceResponse>> findByNameContaining(@RequestParam String name) {
        return ResponseEntity.ok(pilatesServiceService.findByNameContaining(name));
    }

    @GetMapping("/search/price-less-than")
    public ResponseEntity<List<PilatesServiceResponse>> findByPriceLessThan(@RequestParam Double price) {
        return ResponseEntity.ok(pilatesServiceService.findByPriceLessThan(price));
    }
}
