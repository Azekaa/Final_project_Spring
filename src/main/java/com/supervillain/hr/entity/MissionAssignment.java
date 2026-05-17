package com.supervillain.hr.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import java.time.LocalDate;
import lombok.*;

@Entity
@Getter
@Setter
public class MissionAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @JsonIgnore
    @ManyToOne(optional = false)
    private Henchman henchman;

    @JsonIgnore
    @ManyToOne(optional = false)
    private Mission mission;

    private LocalDate assignedOn;
    private String outcome;


}
