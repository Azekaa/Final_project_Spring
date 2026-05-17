package com.supervillain.hr.controller;

import com.supervillain.hr.entity.PerformanceReview;
import com.supervillain.hr.service.HenchmanService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/reviews")
public class ReviewController {
    private final HenchmanService henchmanService;

    @GetMapping("/henchman/{henchmanId}")
    @PreAuthorize("hasAnyRole('USER','HR_MANAGER','ADMIN')")
    public List<PerformanceReview> byHenchman(@PathVariable Long henchmanId) {
        return henchmanService.findReviewsByHenchmanId(henchmanId);
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HR_MANAGER','ADMIN')")
    public PerformanceReview create(@RequestParam Long henchmanId, @Valid @RequestBody CreateReviewRequest request) {
        return henchmanService.addReview(henchmanId, request.score(), request.notes(), request.reviewedOn());
    }

    public record CreateReviewRequest(
            @NotNull @Min(0) @Max(100) Integer score,
            String notes,
            LocalDate reviewedOn
    ) {
    }
}
