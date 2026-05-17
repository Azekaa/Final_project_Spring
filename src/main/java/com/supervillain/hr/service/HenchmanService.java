package com.supervillain.hr.service;

import com.supervillain.hr.entity.Henchman;
import com.supervillain.hr.entity.HenchmanRating;
import com.supervillain.hr.entity.PerformanceReview;
import com.supervillain.hr.repo.HenchmanRatingRepository;
import com.supervillain.hr.repo.PerformanceReviewRepository;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.supervillain.hr.repo.HenchmanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@Service
public class HenchmanService {
    private final HenchmanRepository henchmanRepository;
    private final PerformanceReviewRepository performanceReviewRepository;
    private final HenchmanRatingRepository henchmanRatingRepository;

    public List<Henchman> findAll() {
        return henchmanRepository.findAll();
    }

    public Henchman create(Henchman henchman) {
        if (henchman.getStatus() == null || henchman.getStatus().isBlank()) {
            henchman.setStatus("ACTIVE");
        }
        return henchmanRepository.save(henchman);
    }

    public Henchman findById(Long id) {
        return henchmanRepository.findById(id).orElseThrow();
    }

    public void deleteById(Long id) {
        Henchman henchman = henchmanRepository.findById(id).orElseThrow();
        henchmanRepository.delete(henchman);
    }

    public List<PerformanceReview> findReviewsByHenchmanId(Long henchmanId) {
        henchmanRepository.findById(henchmanId).orElseThrow();
        return performanceReviewRepository.findByHenchmanId(henchmanId);
    }

    public PerformanceReview addReview(Long henchmanId, int score, String notes, LocalDate reviewedOn) {
        Henchman henchman = henchmanRepository.findById(henchmanId).orElseThrow();
        PerformanceReview review = new PerformanceReview();
        review.setHenchman(henchman);
        review.setScore(score);
        review.setNotes(notes);
        review.setReviewedOn(reviewedOn != null ? reviewedOn : LocalDate.now());
        return performanceReviewRepository.save(review);
    }

    public List<HenchmanRating> getRatings() {
        List<HenchmanRating> ratings = new ArrayList<>(henchmanRepository.findAll().stream()
                .sorted(Comparator.comparing(Henchman::getCodeName))
                .map(henchman -> {
                    HenchmanRating rating = new HenchmanRating();
                    rating.setHenchman(henchman);
                    rating.setAverageScore(performanceReviewRepository.findByHenchmanId(henchman.getId())
                            .stream()
                            .mapToInt(r -> r.getScore())
                            .average()
                            .orElse(0.0));
                    return rating;
                })
                .sorted(Comparator.comparingDouble(HenchmanRating::getAverageScore).reversed())
                .toList());

        for (int i = 0; i < ratings.size(); i++) {
            HenchmanRating rating = ratings.get(i);
            rating.setRankPosition(i + 1);
            rating.setCalculatedAt(LocalDateTime.now());
        }
        henchmanRatingRepository.deleteAllInBatch();
        henchmanRatingRepository.saveAll(ratings);
        return henchmanRatingRepository.findAllByOrderByRankPositionAsc();
    }
}
