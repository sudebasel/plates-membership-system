package com.perfumestore.mapper;

import com.perfumestore.dto.request.MembershipPackageRequest;
import com.perfumestore.dto.response.MembershipPackageResponse;
import com.perfumestore.entity.MembershipPackage;
import org.springframework.stereotype.Component;

@Component
public class MembershipPackageMapper {

    public MembershipPackageResponse toResponse(MembershipPackage membershipPackage) {
        if (membershipPackage == null) return null;
        return MembershipPackageResponse.builder()
                .id(membershipPackage.getId())
                .name(membershipPackage.getName())
                .description(membershipPackage.getDescription())
                .packageType(membershipPackage.getPackageType() != null ? membershipPackage.getPackageType().name() : null)
                .price(membershipPackage.getPrice())
                .durationMonths(membershipPackage.getDurationMonths())
                .sessionCount(membershipPackage.getSessionCount())
                .hasPersonalTrainer(membershipPackage.getHasPersonalTrainer())
                .createdAt(membershipPackage.getCreatedAt())
                .updatedAt(membershipPackage.getUpdatedAt())
                .build();
    }

    public MembershipPackage toEntity(MembershipPackageRequest request) {
        if (request == null) return null;
        return MembershipPackage.builder()
                .name(request.getName())
                .description(request.getDescription())
                .packageType(request.getPackageType() != null ? MembershipPackage.PackageType.valueOf(request.getPackageType()) : null)
                .price(request.getPrice())
                .durationMonths(request.getDurationMonths())
                .sessionCount(request.getSessionCount())
                .hasPersonalTrainer(request.getHasPersonalTrainer())
                .build();
    }
}
