package com.supervillain.hr.repo;

import com.supervillain.hr.entity.PerformanceReview;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PerformanceReviewRepository extends JpaRepository<PerformanceReview, Long> {
    List<PerformanceReview> findByHenchmanId(Long henchmanId);
}
