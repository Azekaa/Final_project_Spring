package com.supervillain.hr.controller;

import com.supervillain.hr.entity.MissionAssignment;
import com.supervillain.hr.entity.Mission;
import com.supervillain.hr.service.MissionService;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/missions")
public class MissionController {
    private final MissionService missionService;


    @GetMapping
    @PreAuthorize("hasAnyRole('USER','HR_MANAGER','ADMIN')")
    public List<Mission> all() {
        return missionService.findAllMissions();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HR_MANAGER','ADMIN')")
    public Mission create(@RequestBody Mission mission) {
        return missionService.createMission(mission);
    }

    @PostMapping("/assign")
    @PreAuthorize("hasAnyRole('HR_MANAGER','ADMIN')")
    public MissionAssignment assign(@RequestParam Long missionId, @RequestParam Long henchmanId) {
        return missionService.assign(missionId, henchmanId);
    }


}
