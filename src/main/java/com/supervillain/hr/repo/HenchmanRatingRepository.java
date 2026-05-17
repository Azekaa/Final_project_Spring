package com.supervillain.hr.repo;

import com.supervillain.hr.entity.HenchmanRating;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HenchmanRatingRepository extends JpaRepository<HenchmanRating, Long> {
    List<HenchmanRating> findAllByOrderByRankPositionAsc();
}
