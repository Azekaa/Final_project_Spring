package com.supervillain.hr.repo;

import com.supervillain.hr.entity.Henchman;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HenchmanRepository extends JpaRepository<Henchman, Long> {
}
