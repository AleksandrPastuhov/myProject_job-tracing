package ru.vk.education.job.boot.web;

import org.springframework.web.bind.annotation.*;
import ru.vk.education.job.boot.web.dto.ResumeDto;
import ru.vk.education.job.boot.web.dto.VacancyDto;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.boot.service.ServiceVacancyBoot;

import java.util.List;

@RestController
public class JobController {
    private final ServiceVacancyBoot serviceVacancyBoot;

    public JobController(ServiceVacancyBoot serviceVacancyBoot) {
        this.serviceVacancyBoot = serviceVacancyBoot;
    }

    @PostMapping("job")
    public void addVacancy(@RequestBody VacancyDto vacancyDto) {
        serviceVacancyBoot.addVacancy(
                vacancyDto.name, vacancyDto.company, vacancyDto.tags, vacancyDto.exp
        );
    }

    //curl -X POST http://localhost:8080/job -H "Content-Type: application/json" -d "{\"name\":\"Java Developer\",\"company\":\"Google\",\"tags\":[\"java\",\"spring\"],\"exp\":3}"
    //curl -X POST http://localhost:8080/job -H "Content-Type: application/json" -d "{\"name\":\"Java Developer1\",\"company\":\"Google\",\"tags\":[\"java\",\"spring\", \"c++\"],\"exp\":1}"
    @GetMapping("job-list")
    public List<VacancyDto> getVacancies() {
        return mapToListVacancyDto(serviceVacancyBoot.list());
    }

    public List<VacancyDto> mapToListVacancyDto(List<Vacancy> vacancies) {
        return vacancies.stream().map(VacancyDto::new).toList();
    }
}
