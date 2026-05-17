package com.supervillain.hr.entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Henchman {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codeName;
    private String specialty;
    private String status;

    @OneToMany(mappedBy = "henchman", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<PerformanceReview> reviews = new ArrayList<>();

    @OneToMany(mappedBy = "henchman", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<MissionAssignment> assignments = new ArrayList<>();
}