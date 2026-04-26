package com.example.cn5224.infrastructure.repo;

import com.example.cn5224.infrastructure.entity.ApproverEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ApproverJpaRepository extends JpaRepository<ApproverEntity, Long> {
}