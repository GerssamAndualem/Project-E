package com.example.cn5224.infrastructure.repo;

import com.example.cn5224.infrastructure.entity.ReviewerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReviewerJpaRepository extends JpaRepository<ReviewerEntity, Long> {
}