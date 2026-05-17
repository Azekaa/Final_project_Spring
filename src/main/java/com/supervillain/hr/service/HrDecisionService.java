package com.supervillain.hr.service;

import com.supervillain.hr.entity.Henchman;
import com.supervillain.hr.entity.SeveranceCase;
import com.supervillain.hr.integration.BossIntelClient;
import com.supervillain.hr.repo.PerformanceReviewRepository;
import com.supervillain.hr.repo.SeveranceCaseRepository;
import java.time.LocalDate;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class HrDecisionService {
    private final PerformanceReviewRepository reviewRepository;
    private final SeveranceCaseRepository severanceCaseRepository;
    private final BossIntelClient bossIntelClient;


    public SeveranceCase evaluateForSeverance(Henchman henchman, String reason) {
        double average = reviewRepository.findByHenchmanId(henchman.getId())
                .stream()
                .mapToInt(r -> r.getScore())
                .average()
                .orElse(0.0);

        List<String> guidelines = bossIntelClient.getDefenseGuidelines();
        boolean highPolicyRisk = guidelines.stream().anyMatch(g -> g.contains("Valorant"));

        String recommendation = (average < 45 || highPolicyRisk)
                ? "TERMINATE_CONTRACT"
                : "RETRAIN_AND_REASSIGN";

        SeveranceCase severanceCase = new SeveranceCase();
        severanceCase.setHenchman(henchman);
        severanceCase.setReason(reason);
        severanceCase.setRecommendation(recommendation);
        severanceCase.setOpenedOn(LocalDate.now());
        return severanceCaseRepository.save(severanceCase);
    }
}
