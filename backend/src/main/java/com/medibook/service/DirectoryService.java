package com.medibook.service;

import com.medibook.dto.Api.*;
import com.medibook.repository.*;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.mapper.Views;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public record DirectoryService(DoctorRepository doctors, SpecialtyRepository specialtyRepository) {
    public Results search(Long specialtyId, String name, int page, int size) {
        if (page < 0 || size < 1 || size > 100 || name.length() > 201 || (long)page*size > Integer.MAX_VALUE)
            throw new IllegalArgumentException();
        var result = doctors.search(specialtyId,name.strip(),PageRequest.of(page,size)).map(Views::card);
        return new Results(result.getContent(),result.getTotalPages(),result.getTotalElements());
    }

    public Profile profile(Long id) {
        var d = doctors.visible(id).orElseThrow(ResourceNotFoundException::new);
        return new Profile(Views.card(d),d.getBiography(),d.getProfessionalAddress());
    }

    public List<SpecialtyView> specialties() {
        return specialtyRepository.findByActiveTrueOrderByName().stream().map(s -> new SpecialtyView(s.getId(),s.getName())).toList();
    }
}
