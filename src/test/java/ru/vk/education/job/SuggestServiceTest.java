package ru.vk.education.job;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.vk.education.job.boot.service.ServiceResumeBoot;
import ru.vk.education.job.boot.service.SuggestService;
import ru.vk.education.job.boot.service.ServiceVacancyBoot;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class SuggestServiceTest {

    @Mock
    ServiceResumeBoot serviceResumeBoot;
    @Mock
    ServiceVacancyBoot serviceVacancyBoot;

    @InjectMocks
    SuggestService suggestService;

    @Test
    void testGetBestVacancy1() {
        when(serviceResumeBoot.getResume("alice"))
                .thenReturn(new Resume("alice", List.of("java", "spring"), (byte) 3));
        when(serviceVacancyBoot.list())
                .thenReturn(List.of(
                        new Vacancy("Java Developer", "Google", List.of("java", "spring"), (byte) 3),
                        new Vacancy("Go Developer", "Google", List.of("Go", "docker"), (byte) 6)
                ));

        List<Vacancy> listSuggestVacancy = suggestService.getBestVacancy("alice");
        assertEquals("Java Developer", listSuggestVacancy.get(0).getName());
        assertEquals("Google", listSuggestVacancy.get(0).getCompany());
        assertEquals("java", listSuggestVacancy.get(0).getTags().get(0));
        assertEquals("spring", listSuggestVacancy.get(0).getTags().get(1));
        assertEquals(3, listSuggestVacancy.get(0).getExp());
        verify(serviceResumeBoot, times(1)).getResume("alice");
        verify(serviceVacancyBoot, times(1)).list();
    }

    @Test
    void testGetBestVacancy2() {
        when(serviceResumeBoot.getResume("alice"))
                .thenReturn(new Resume("alice", List.of("java", "spring"), (byte) 3));
        when(serviceVacancyBoot.list())
                .thenReturn(List.of());

        List<Vacancy> listSuggestVacancy = suggestService.getBestVacancy("alice");
        assertTrue(listSuggestVacancy.isEmpty());
        verify(serviceResumeBoot, times(1)).getResume("alice");
        verify(serviceVacancyBoot, times(1)).list();
    }

    @Test
    void testGetBestVacancy3() {
        when(serviceResumeBoot.getResume("alice"))
                .thenReturn(new Resume("alice", List.of("java", "spring"), (byte) 3));
        when(serviceVacancyBoot.list())
                .thenReturn(List.of(
                        new Vacancy("Java Developer", "Google", List.of("java", "spring"), (byte) 3)
                ));

        List<Vacancy> listSuggestVacancy = suggestService.getBestVacancy("alice");
        assertEquals("Java Developer", listSuggestVacancy.get(0).getName());
        assertEquals("Google", listSuggestVacancy.get(0).getCompany());
        assertEquals("java", listSuggestVacancy.get(0).getTags().get(0));
        assertEquals("spring", listSuggestVacancy.get(0).getTags().get(1));
        assertEquals(3, listSuggestVacancy.get(0).getExp());
        verify(serviceResumeBoot, times(1)).getResume("alice");
        verify(serviceVacancyBoot, times(1)).list();
    }

    @Test
    void testGetBestVacancy4() {
        when(serviceResumeBoot.getResume("alice"))
                .thenReturn(null);

        List<Vacancy> listSuggestVacancy = suggestService.getBestVacancy("alice");
        assertTrue(listSuggestVacancy.isEmpty());
        verify(serviceResumeBoot, times(1)).getResume("alice");
    }
}
