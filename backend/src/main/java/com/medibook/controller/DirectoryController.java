package com.medibook.controller;

import com.medibook.dto.Api.*;
import com.medibook.service.DirectoryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public record DirectoryController(DirectoryService service) {
    @GetMapping("/doctors")
    public Results doctors(@RequestParam(required=false) Long specialtyId, @RequestParam(defaultValue="") String name,
                           @RequestParam(defaultValue="0") int page, @RequestParam(defaultValue="6") int size) {
        return service.search(specialtyId,name,page,size);
    }

    @GetMapping("/doctors/{id}")
    public Profile profile(@PathVariable Long id) { return service.profile(id); }

    @GetMapping("/specialties")
    public List<SpecialtyView> specialties() { return service.specialties(); }
}
