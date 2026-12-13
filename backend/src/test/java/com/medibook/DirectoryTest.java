package com.medibook;

import com.medibook.repository.*;
import com.medibook.exception.ResourceNotFoundException;
import com.medibook.service.DirectoryService;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

class DirectoryTest {
    private final DoctorRepository doctors = mock(DoctorRepository.class);
    private final DirectoryService service = new DirectoryService(doctors,mock(SpecialtyRepository.class));

    @Test void rejectsOversizedPages() {
        assertThrows(IllegalArgumentException.class, () -> service.search(null,"",0,101));
        verifyNoInteractions(doctors);
    }

    @Test void missingProfile() {
        assertThrows(ResourceNotFoundException.class, () -> service.profile(99L));
        verify(doctors).visible(99L);
    }
}
