package com.medibook.mapper;

import com.medibook.dto.Api.*;
import com.medibook.entity.*;

public final class Views {
    private Views() {}
    public static Account account(User u) {
        return new Account(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail(), u.roles());
    }
    public static Card card(Doctor d) {
        var u = d.getUser();
        return new Card(d.getId(), u.getFirstName()+" "+u.getLastName(), d.getSpecialty().getName(),
                d.getCity(), d.getProfileImage(), d.getYearsOfExperience(), d.getConsultationPrice());
    }
}
