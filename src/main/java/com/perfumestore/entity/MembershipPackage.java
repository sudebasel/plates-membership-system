package com.perfumestore.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "membership_packages")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MembershipPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PackageType packageType;

    @Column(nullable = false)
    private Double price;

    @Column(nullable = false)
    private Integer durationMonths;

    @Column(nullable = false)
    private Integer sessionCount;

    @Column(nullable = false)
    private Boolean hasPersonalTrainer;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "membershipPackage", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<User> users;

    public enum PackageType {
        STANDARD, GOLD, PLATINUM
    }
}
