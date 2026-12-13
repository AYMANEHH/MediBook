package com.medibook.repository;

import com.medibook.entity.Doctor;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.domain.*;
import java.util.Optional;

public interface DoctorRepository extends JpaRepository<Doctor,Long> {
    String PUBLIC = "select d from Doctor d where d.active and d.user.enabled and d.specialty.active ";

    @EntityGraph(attributePaths = {"user","specialty"})
    @Query(PUBLIC + """
        and (:specialtyId is null or d.specialty.id = :specialtyId)
        and locate(lower(:name), lower(concat(d.user.firstName, ' ', d.user.lastName))) > 0
        order by d.id
        """)
    Page<Doctor> search(Long specialtyId, String name, Pageable pageable);

    @EntityGraph(attributePaths = {"user","specialty"})
    @Query(PUBLIC + "and d.id = :id")
    Optional<Doctor> visible(Long id);
}
