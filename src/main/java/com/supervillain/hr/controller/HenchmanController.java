package com.supervillain.hr.controller;

import com.supervillain.hr.entity.Henchman;
import com.supervillain.hr.entity.HenchmanRating;
import com.supervillain.hr.service.HenchmanService;
import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/henchmen")
public class HenchmanController {
    private final HenchmanService henchmanService;


    @GetMapping
    @PreAuthorize("hasAnyRole('USER','HR_MANAGER','ADMIN')")
    public List<Henchman> all() {
        return henchmanService.findAll();
    }

    @GetMapping("/rating")
    @PreAuthorize("hasAnyRole('USER','HR_MANAGER','ADMIN')")
    public List<HenchmanRating> rating() {
        return henchmanService.getRatings();
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('HR_MANAGER','ADMIN')")
    public Henchman create(@RequestBody Henchman henchman) {
        return henchmanService.create(henchman);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public void delete(@PathVariable Long id) {
        henchmanService.deleteById(id);
    }
}
