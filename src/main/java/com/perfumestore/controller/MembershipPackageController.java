package com.perfumestore.controller;

import com.perfumestore.dto.request.MembershipPackageRequest;
import com.perfumestore.dto.response.MembershipPackageResponse;
import com.perfumestore.service.abstracts.IMembershipPackageService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/membership-packages")
public class MembershipPackageController {

    private final IMembershipPackageService membershipPackageService;

    public MembershipPackageController(IMembershipPackageService membershipPackageService) {
        this.membershipPackageService = membershipPackageService;
    }

    @GetMapping
    public ResponseEntity<List<MembershipPackageResponse>> getAllPackages() {
        return ResponseEntity.ok(membershipPackageService.getAllPackages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MembershipPackageResponse> getPackageById(@PathVariable Long id) {
        return ResponseEntity.ok(membershipPackageService.getPackageById(id));
    }

    @PostMapping
    public ResponseEntity<MembershipPackageResponse> createPackage(@Valid @RequestBody MembershipPackageRequest request) {
        return ResponseEntity.ok(membershipPackageService.createPackage(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<MembershipPackageResponse> updatePackage(@PathVariable Long id, @Valid @RequestBody MembershipPackageRequest request) {
        return ResponseEntity.ok(membershipPackageService.updatePackage(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePackage(@PathVariable Long id) {
        membershipPackageService.deletePackage(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search/name")
    public ResponseEntity<List<MembershipPackageResponse>> findByNameContaining(@RequestParam String name) {
        return ResponseEntity.ok(membershipPackageService.findByNameContaining(name));
    }

    @GetMapping("/search/price-less-than")
    public ResponseEntity<List<MembershipPackageResponse>> findByPriceLessThan(@RequestParam Double price) {
        return ResponseEntity.ok(membershipPackageService.findByPriceLessThan(price));
    }
}
