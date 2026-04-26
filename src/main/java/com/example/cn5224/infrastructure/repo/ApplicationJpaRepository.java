package com.example.cn5224.infrastructure.repo;

import com.example.cn5224.infrastructure.entity.ApplicationEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ApplicationJpaRepository extends JpaRepository<ApplicationEntity, Long> {
}