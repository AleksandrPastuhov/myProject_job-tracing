package ru.vk.education.job.boot.web.dto;

import ru.vk.education.job.core.domain.Vacancy;

import java.util.ArrayList;
import java.util.List;

public class VacancyDto {
    public String name;
    public String company;
    public List<String> tags;
    public byte exp;

    public VacancyDto(String name, String company, List<String> tags, byte exp) {
        this.name = name;
        this.company = company;
        this.tags = new ArrayList<>(tags);
        this.exp = exp;
    }

    public VacancyDto(Vacancy vacancy) {
        this.name = vacancy.getName();
        this.company = vacancy.getCompany();
        this.tags = new ArrayList<>(vacancy.getTags());
        this.exp = vacancy.getExp();
    }

    public VacancyDto(){};
}
