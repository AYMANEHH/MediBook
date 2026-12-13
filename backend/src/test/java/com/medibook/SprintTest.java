package com.medibook;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.*;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(properties={"spring.datasource.url=${TEST_DB_URL:jdbc:postgresql://localhost:5432/medibook_test}"})
@ActiveProfiles("test")
@AutoConfigureMockMvc
@Transactional
class SprintTest {
    @Autowired MockMvc mvc;
    @Autowired ObjectMapper json;
    @Autowired JdbcTemplate db;
    @Autowired BCryptPasswordEncoder encoder;

    static final String FORM = """
        {"email":"test@example.test","firstName":"Nora","lastName":"Demo",
         "phone":"0000000000","password":"TestCase123","role":"ADMIN"}
        """;
    static final String LOGIN = """
        {"email":"test@example.test","password":"TestCase123"}
        """;

    ResultActions send(String action,String body) throws Exception {
        return mvc.perform(post("/api/auth/"+action).contentType(MediaType.APPLICATION_JSON).content(body));
    }

    @Test void registration() throws Exception {
        send("register",FORM).andExpect(status().isCreated()).andExpect(jsonPath("$.roles[0]").value("PATIENT"))
            .andExpect(jsonPath("$.password").doesNotExist()).andExpect(jsonPath("$.passwordHash").doesNotExist());
        assertTrue(encoder.matches("TestCase123",db.queryForObject("""
            select password_hash from users u join patients p on u.id=p.user_id where email='test@example.test'
            """,String.class)));
    }

    @Test void duplicate() throws Exception {
        send("register",FORM).andExpect(status().isCreated());
        send("register",FORM.replace("test@","TEST@")).andExpect(status().isConflict());
    }

    @Test void invalid() throws Exception {
        send("register",FORM.replace("test@","").replace("TestCase123","short"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.errors.email").exists())
                .andExpect(jsonPath("$.errors.password").exists());
    }

    @Test void loginAndMe() throws Exception {
        send("register",FORM).andExpect(status().isCreated());
        var result = send("login",LOGIN).andExpect(status().isOk()).andReturn();
        String jwt = json.readTree(result.getResponse().getContentAsString()).get("token").asText();
        mvc.perform(get("/api/auth/me").header("Authorization","Bearer "+jwt))
            .andExpect(status().isOk()).andExpect(jsonPath("$.firstName").value("Nora"));
    }

    @Test void wrongPassword() throws Exception {
        send("register",FORM);
        send("login",LOGIN.replace("123","124")).andExpect(status().isUnauthorized());
    }

    @Test void privateRoute() throws Exception {
        mvc.perform(get("/api/auth/me")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/auth/me").header("Authorization","Bearer fake")).andExpect(status().isUnauthorized());
    }

    long doctor(String name, String specialty, boolean active) {
        Long user = db.queryForObject("""
            insert into users(first_name,last_name,email,phone,password_hash) values(?,'Demo',?,'000000',?) returning id
            """,Long.class,name,name+"@example.test",encoder.encode(java.util.UUID.randomUUID().toString()));
        Long spec = db.queryForObject("insert into specialties(name) values(?) returning id",Long.class,specialty);
        return db.queryForObject("""
            insert into doctors(user_id,specialty_id,professional_address,city,consultation_price,years_of_experience,active)
            values(?,?,'Cabinet','Rabat',300,7,?) returning id
            """,Long.class,user,spec,active);
    }

    @Test void directory() throws Exception {
        doctor("Ali","A",true);
        doctor("Amal","B",false);
        mvc.perform(get("/api/doctors?size=1")).andExpect(status().isOk()).andExpect(jsonPath("$.totalElements").value(1))
            .andExpect(jsonPath("$.content[0].email").doesNotExist()).andExpect(jsonPath("$.content[0].name").value("Ali Demo"));
    }

    @Test void search() throws Exception {
        doctor("Lina","A",true);
        doctor("Lila","B",true);
        long spec = db.queryForObject("select id from specialties where name='B'",Long.class);
        mvc.perform(get("/api/specialties")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2));
        mvc.perform(get("/api/doctors?name=LI&size=1&specialtyId="+spec)).andExpect(status().isOk())
            .andExpect(jsonPath("$.totalElements").value(1)).andExpect(jsonPath("$.content[0].name").value("Lila Demo"));
        mvc.perform(get("/api/doctors?name=Lina&specialtyId="+spec)).andExpect(jsonPath("$.totalElements").value(0));
    }

    @Test void profile() throws Exception {
        mvc.perform(get("/api/doctors/"+doctor("Samir","A",true))).andExpect(status().isOk())
                .andExpect(jsonPath("$.professionalAddress").value("Cabinet"))
                .andExpect(jsonPath("$.doctor.email").doesNotExist());
    }

    @Test void notFound() throws Exception {
        mvc.perform(get("/api/doctors/-1")).andExpect(status().isNotFound());
        mvc.perform(get("/api/doctors/"+doctor("Ali","A",false))).andExpect(status().isNotFound());
    }
}
