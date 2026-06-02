package com.perfumestore.service.concretes;

import com.perfumestore.dto.request.MembershipPackageRequest;
import com.perfumestore.dto.response.MembershipPackageResponse;
import com.perfumestore.entity.MembershipPackage;
import com.perfumestore.exception.ResourceNotFoundException;
import com.perfumestore.mapper.MembershipPackageMapper;
import com.perfumestore.repository.MembershipPackageRepository;
import com.perfumestore.service.abstracts.IMembershipPackageService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MembershipPackageServiceImpl implements IMembershipPackageService {

    private final MembershipPackageRepository membershipPackageRepository;
    private final MembershipPackageMapper membershipPackageMapper;

    public MembershipPackageServiceImpl(MembershipPackageRepository membershipPackageRepository, MembershipPackageMapper membershipPackageMapper) {
        this.membershipPackageRepository = membershipPackageRepository;
        this.membershipPackageMapper = membershipPackageMapper;
    }

    @Override
    public List<MembershipPackageResponse> getAllPackages() {
        return membershipPackageRepository.findAll().stream()
                .map(membershipPackageMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public MembershipPackageResponse getPackageById(Long id) {
        MembershipPackage membershipPackage = membershipPackageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership package not found with id: " + id));
        return membershipPackageMapper.toResponse(membershipPackage);
    }

    @Override
    public MembershipPackageResponse createPackage(MembershipPackageRequest request) {
        MembershipPackage membershipPackage = membershipPackageMapper.toEntity(request);
        MembershipPackage savedPackage = membershipPackageRepository.save(membershipPackage);
        return membershipPackageMapper.toResponse(savedPackage);
    }

    @Override
    public MembershipPackageResponse updatePackage(Long id, MembershipPackageRequest request) {
        MembershipPackage membershipPackage = membershipPackageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Membership package not found with id: " + id));
        membershipPackage.setName(request.getName());
        membershipPackage.setDescription(request.getDescription());
        membershipPackage.setPackageType(MembershipPackage.PackageType.valueOf(request.getPackageType().toUpperCase()));
        membershipPackage.setPrice(request.getPrice());
        membershipPackage.setDurationMonths(request.getDurationMonths());
        membershipPackage.setSessionCount(request.getSessionCount());
        membershipPackage.setHasPersonalTrainer(request.getHasPersonalTrainer());
        MembershipPackage updatedPackage = membershipPackageRepository.save(membershipPackage);
        return membershipPackageMapper.toResponse(updatedPackage);
    }

    @Override
    public void deletePackage(Long id) {
        if (!membershipPackageRepository.existsById(id)) {
            throw new ResourceNotFoundException("Membership package not found with id: " + id);
        }
        membershipPackageRepository.deleteById(id);
    }

    @Override
    public List<MembershipPackageResponse> findByNameContaining(String name) {
        return membershipPackageRepository.findByNameContaining(name).stream()
                .map(membershipPackageMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<MembershipPackageResponse> findByPriceLessThan(Double price) {
        return membershipPackageRepository.findByPriceLessThan(price).stream()
                .map(membershipPackageMapper::toResponse)
                .collect(Collectors.toList());
    }
}
