package ru.vk.education.job.boot.web;

import org.springframework.web.bind.annotation.*;
import ru.vk.education.job.boot.service.SuggestService;
import ru.vk.education.job.boot.web.dto.VacancyDto;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.List;

@RestController
public class SuggestController {
    private final SuggestService suggestService;

    public SuggestController(SuggestService suggestService) {
        this.suggestService = suggestService;
    }

    @GetMapping("suggest")
    public List<VacancyDto> getBestVacancy(@RequestParam String nameResume) {
        return mapToListVacancyDto(suggestService.getBestVacancy(nameResume));
    }

    public List<VacancyDto> mapToListVacancyDto(List<Vacancy> vacancies) {
        return vacancies.stream().map(VacancyDto::new).toList();
    }
}
