package com.medibook.repository;

import com.medibook.entity.Specialty;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SpecialtyRepository extends JpaRepository<Specialty,Long> {
    List<Specialty> findByActiveTrueOrderByName();
}
