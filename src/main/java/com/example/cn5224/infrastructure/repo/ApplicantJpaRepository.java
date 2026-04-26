package com.example.cn5224.infrastructure.repo;

import com.example.cn5224.infrastructure.entity.ApplicantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface ApplicantJpaRepository extends JpaRepository<ApplicantEntity, Long> {
    Optional<ApplicantEntity> findByEmail(String email);
}