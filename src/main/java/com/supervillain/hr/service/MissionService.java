package com.supervillain.hr.service;

import com.supervillain.hr.entity.Henchman;
import com.supervillain.hr.entity.Mission;
import com.supervillain.hr.entity.MissionAssignment;
import com.supervillain.hr.repo.HenchmanRepository;
import com.supervillain.hr.repo.MissionAssignmentRepository;
import com.supervillain.hr.repo.MissionRepository;
import java.time.LocalDate;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@Service
public class MissionService {
    private final MissionRepository missionRepository;
    private final HenchmanRepository henchmanRepository;
    private final MissionAssignmentRepository assignmentRepository;


    public List<Mission> findAllMissions() {
        return missionRepository.findAll();
    }

    public Mission createMission(Mission mission) {
        return missionRepository.save(mission);
    }

    public MissionAssignment assign(Long missionId, Long henchmanId) {
        Mission mission = missionRepository.findById(missionId).orElseThrow();
        Henchman henchman = henchmanRepository.findById(henchmanId).orElseThrow();
        MissionAssignment assignment = new MissionAssignment();
        assignment.setMission(mission);
        assignment.setHenchman(henchman);
        assignment.setAssignedOn(LocalDate.now());
        assignment.setOutcome("PENDING");
        return assignmentRepository.save(assignment);
    }
}
