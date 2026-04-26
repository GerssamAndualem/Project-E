package com.example.cn5224.application.usecase;

import com.example.cn5224.application.port.ApplicationRepository;
import com.example.cn5224.domain.model.TradeApplication;
import com.example.cn5224.domain.valueobject.ApplicantInfo;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class SubmitApplicationUseCase {
    private final ApplicationRepository repo;

    public SubmitApplicationUseCase(ApplicationRepository repo) {
        this.repo = repo;
    }

    public void execute(String license, String name, String email, boolean priority) {
        // Create the Info object with the user's name and email
        ApplicantInfo info = new ApplicantInfo(name, email);
        // Create the application domain object
        TradeApplication app = new TradeApplication(null, license, info, priority);
        // Save it to the database through the repository
        repo.save(app);
    }

    public List<TradeApplication> getAll() {
        return repo.findAll();
    }
}