package ru.vk.education.job.cmd.service;

import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.core.service.ServiceVacancy;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ServiceVacancyCmd implements ServiceVacancy {
    private final Map<String, Vacancy> vacancies = new ConcurrentHashMap<>();

    public Vacancy addVacancy(String name, String company, List<String> tags, Byte exp) {
        if(!vacancies.containsKey(name)) {
            Vacancy newVacancy = new Vacancy(name, company, tags, exp);
            vacancies.put(name, newVacancy);
            return newVacancy;
        } else {
            return vacancies.get(name);
        }
    }

    @Override
    public List<Vacancy> list(){
        return vacancies.values().stream().toList();
    }
}
