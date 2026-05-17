package com.supervillain.hr.controller;

import com.supervillain.hr.entity.SeveranceCase;
import com.supervillain.hr.service.HenchmanService;
import com.supervillain.hr.service.HrDecisionService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/severance")
public class SeveranceController {
    private final HrDecisionService hrDecisionService;
    private final HenchmanService henchmanService;

    @PostMapping("/evaluate/{henchmanId}")
    @PreAuthorize("hasAnyRole('HR_MANAGER','ADMIN')")
    public SeveranceCase evaluate(@PathVariable Long henchmanId, @RequestParam String reason) {
        return hrDecisionService.evaluateForSeverance(henchmanService.findById(henchmanId), reason);
    }
}
