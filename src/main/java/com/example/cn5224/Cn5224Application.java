package com.example.cn5224;

import com.example.cn5224.infrastructure.entity.ApproverEntity;
import com.example.cn5224.infrastructure.entity.ReviewerEntity;
import com.example.cn5224.infrastructure.repo.ApproverJpaRepository;
import com.example.cn5224.infrastructure.repo.ReviewerJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Cn5224Application {

    public static void main(String[] args) {
        SpringApplication.run(Cn5224Application.class, args);
    }

    /**
     * This "seeds" the database with a staff member so we can
     * actually use the Reviewer and Approver entities.
     */
    @Bean
    CommandLineRunner initStaff(ReviewerJpaRepository revRepo, ApproverJpaRepository appRepo) {
        return args -> {
            // Create a Reviewer if none exists
            if (revRepo.count() == 0) {
                ReviewerEntity rev = new ReviewerEntity();
                rev.setName("Officer Sarah (Primary Reviewer)");
                revRepo.save(rev);
                System.out.println("Hired Reviewer: Sarah");
            }

            // Create an Approver if none exists
            if (appRepo.count() == 0) {
                ApproverEntity admin = new ApproverEntity();
                admin.setName("Manager Mike (Chief Approver)");
                appRepo.save(admin);
                System.out.println("Hired Approver: Mike");
            }
        };
    }
}