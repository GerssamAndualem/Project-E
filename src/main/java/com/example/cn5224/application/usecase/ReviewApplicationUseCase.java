package com.example.cn5224.application.usecase;

import com.example.cn5224.application.port.ApplicationRepository;
import com.example.cn5224.domain.model.TradeApplication;
import org.springframework.stereotype.Service;

@Service
public class ReviewApplicationUseCase {
    private final ApplicationRepository repo;

    public ReviewApplicationUseCase(ApplicationRepository repo) {
        this.repo = repo;
    }

    public void execute(Long id) {
        TradeApplication app = repo.findById(id);
        if (app != null) {
            app.review("Officer Sarah");
            repo.save(app);
        }
    }
}