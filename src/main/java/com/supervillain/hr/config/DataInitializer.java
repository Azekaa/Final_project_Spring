package com.supervillain.hr.config;

import com.supervillain.hr.entity.Henchman;
import com.supervillain.hr.entity.Mission;
import com.supervillain.hr.entity.PerformanceReview;
import com.supervillain.hr.repo.HenchmanRepository;
import com.supervillain.hr.repo.MissionRepository;
import com.supervillain.hr.repo.PerformanceReviewRepository;
import java.time.LocalDate;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seed(HenchmanRepository henchmanRepository,
                           MissionRepository missionRepository,
                           PerformanceReviewRepository reviewRepository) {
        return args -> {
            if (henchmanRepository.count() > 0) {
                return;
            }

            Henchman viper = new Henchman();
            viper.setCodeName("Viper");
            viper.setSpecialty("Poison");
            viper.setStatus("ACTIVE");
            viper = henchmanRepository.save(viper);

            Henchman Brute = new Henchman();
            Brute.setCodeName("Brute");
            Brute.setSpecialty("Ranged combat");
            Brute.setStatus("PROBATION");
            Brute = henchmanRepository.save(Brute);

            Mission m1 = new Mission();
            m1.setMissionName("Vault Echo");
            m1.setThreatLevel("RED");
            missionRepository.save(m1);

            PerformanceReview review = new PerformanceReview();
            review.setHenchman(Brute);
            review.setScore(38);
            review.setNotes("Failed extraction protocol.");
            review.setReviewedOn(LocalDate.now().minusDays(3));
            reviewRepository.save(review);
        };
    }
}
