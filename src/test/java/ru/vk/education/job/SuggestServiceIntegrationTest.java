package ru.vk.education.job;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.springframework.web.service.registry.ImportHttpServices;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import ru.vk.education.job.boot.TestAppBoot;
import ru.vk.education.job.boot.repository.ResumeRepository;
import ru.vk.education.job.boot.repository.VacancyRepository;
import ru.vk.education.job.boot.service.ServiceResumeBoot;
import ru.vk.education.job.boot.service.ServiceVacancyBoot;
import ru.vk.education.job.boot.service.SuggestService;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.Vacancy;

import javax.sql.DataSource;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@Testcontainers
@SpringBootTest(classes = TestAppBoot.class)
public class SuggestServiceIntegrationTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:18");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
    }

    @Autowired
    ResumeRepository resumeRepository;

    @Autowired
    VacancyRepository vacancyRepository;

    @Autowired
    SuggestService suggestService;

    @Test
    void testGetBestVacancy() {
        resumeRepository.addResume(new Resume("alice", List.of("java", "spring"), (byte) 3));
        vacancyRepository.addVacancy(new Vacancy("Java Developer", "Google", List.of("java", "spring"), (byte) 3));
        vacancyRepository.addVacancy(new Vacancy("Java Developer1", "Google1", List.of("java", "spring"), (byte) 6));
        List<Vacancy> listSuggestVacancy = suggestService.getBestVacancy("alice");
        assertEquals("Java Developer", listSuggestVacancy.get(0).getName());
        assertEquals("Google", listSuggestVacancy.get(0).getCompany());
        assertEquals("java", listSuggestVacancy.get(0).getTags().get(0));
        assertEquals("spring", listSuggestVacancy.get(0).getTags().get(1));
        assertEquals(3, listSuggestVacancy.get(0).getExp());
    }
}
