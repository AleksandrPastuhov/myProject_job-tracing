package ru.vk.education.job.boot.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.boot.repository.ResumeRepository;
import ru.vk.education.job.boot.repository.VacancyRepository;
import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.core.service.ServiceVacancy;

import java.util.List;
import java.util.UUID;

@Service
public class ServiceVacancyBoot implements ServiceVacancy {
    private final VacancyRepository vacancyRepository;

    public ServiceVacancyBoot(VacancyRepository vacancyRepository) {
        this.vacancyRepository = vacancyRepository;
    }

    public void addVacancy(String name, String company, List<String>tags, byte exp) {
        vacancyRepository.addVacancy(new Vacancy(name, company, tags, exp));
    }

    @Override
    public List<Vacancy> list() {
        return vacancyRepository.list();
    }
}
