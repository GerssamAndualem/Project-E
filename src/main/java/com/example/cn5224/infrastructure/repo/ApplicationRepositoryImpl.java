package com.example.cn5224.infrastructure.repo;

import com.example.cn5224.application.port.ApplicationRepository;
import com.example.cn5224.domain.model.TradeApplication;
import com.example.cn5224.domain.valueobject.ApplicantInfo;
import com.example.cn5224.infrastructure.entity.ApplicationEntity;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ApplicationRepositoryImpl implements ApplicationRepository {
    private final ApplicationJpaRepository jpaRepo;

    public ApplicationRepositoryImpl(ApplicationJpaRepository jpaRepo) {
        this.jpaRepo = jpaRepo;
    }

    @Override
    public void save(TradeApplication domainApp) {
        ApplicationEntity entity = new ApplicationEntity();

        // Ensure we update the existing record if it has an ID
        if (domainApp.getId() != null) {
            entity = jpaRepo.findById(domainApp.getId()).orElse(new ApplicationEntity());
        }

        // CRITICAL: Mapping the values to the Entity
        entity.setApplicantName(domainApp.getApplicantName());
        entity.setApplicantEmail(domainApp.getApplicantEmail());
        entity.setLicenseType(domainApp.getLicenseType());
        entity.setStatus(domainApp.getStatus().toString());
        entity.setReviewerName(domainApp.getReviewerName());
        entity.setApproverName(domainApp.getApproverName());

        jpaRepo.save(entity);
    }

    @Override
    public List<TradeApplication> findAll() {
        return jpaRepo.findAll().stream().map(this::toDomain).collect(Collectors.toList());
    }

    @Override
    public TradeApplication findById(Long id) {
        return jpaRepo.findById(id).map(this::toDomain).orElse(null);
    }

    private TradeApplication toDomain(ApplicationEntity entity) {
        // Re-bundling the individual database columns back into the Domain Object
        ApplicantInfo info = new ApplicantInfo(entity.getApplicantName(), entity.getApplicantEmail());
        TradeApplication domain = new TradeApplication(entity.getId(), entity.getLicenseType(), info, false);
        domain.review(entity.getReviewerName());
        domain.finalize(entity.getStatus(), entity.getApproverName());
        return domain;
    }
}