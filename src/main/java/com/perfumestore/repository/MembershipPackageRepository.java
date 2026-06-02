package com.perfumestore.repository;

import com.perfumestore.entity.MembershipPackage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MembershipPackageRepository extends JpaRepository<MembershipPackage, Long> {

    List<MembershipPackage> findByNameContaining(String name);

    List<MembershipPackage> findByPriceLessThan(Double price);

    List<MembershipPackage> findByPackageType(MembershipPackage.PackageType packageType);

    Optional<MembershipPackage> findByName(String name);
}
