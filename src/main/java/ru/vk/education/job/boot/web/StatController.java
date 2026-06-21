package ru.vk.education.job.boot.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vk.education.job.boot.web.dto.VacancyDto;
import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.core.service.ServiceStat;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("stat")
public class StatController {
    private final ServiceStat serviceStat;

    public StatController(ServiceStat serviceStat) {
        this.serviceStat = serviceStat;
    }

    @GetMapping("exp")
    public List<VacancyDto> getVacancyExp(@RequestParam Byte exp) {
        return mapToListVacancyDto(serviceStat.executeExp(exp));
    }

    @GetMapping("match")
    public Map<String, Integer> getResumeAndCountMatch(@RequestParam Integer minQuantityMatch) {
        return serviceStat.executeMatch(minQuantityMatch);
    }

    @GetMapping("top-skills")
    public List<String> getTopSkills(@RequestParam Integer limitSkills) {
        return serviceStat.executeTopSkills(limitSkills);
    }

    public List<VacancyDto> mapToListVacancyDto(List<Vacancy> vacancies) {
        return vacancies.stream().map(VacancyDto::new).toList();
    }
}
