package com.perfumestore.service.abstracts;

import com.perfumestore.dto.request.MembershipPackageRequest;
import com.perfumestore.dto.response.MembershipPackageResponse;

import java.util.List;

public interface IMembershipPackageService {
    List<MembershipPackageResponse> getAllPackages();
    MembershipPackageResponse getPackageById(Long id);
    MembershipPackageResponse createPackage(MembershipPackageRequest request);
    MembershipPackageResponse updatePackage(Long id, MembershipPackageRequest request);
    void deletePackage(Long id);
    List<MembershipPackageResponse> findByNameContaining(String name);
    List<MembershipPackageResponse> findByPriceLessThan(Double price);
}
