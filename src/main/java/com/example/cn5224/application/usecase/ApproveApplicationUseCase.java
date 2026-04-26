package com.example.cn5224.application.usecase;

import com.example.cn5224.application.port.ApplicationRepository;
import com.example.cn5224.domain.model.TradeApplication;
import org.springframework.stereotype.Service;

@Service
public class ApproveApplicationUseCase {
    private final ApplicationRepository repo;

    public ApproveApplicationUseCase(ApplicationRepository repo) {
        this.repo = repo;
    }

    public void execute(Long id, String status) {
        TradeApplication app = repo.findById(id);
        if (app != null) {
            // Updated names: Sarah for review, Mike for final approval
            app.review("Sarah");
            app.finalize(status, "Mike");
            repo.save(app);
        }
    }
}
