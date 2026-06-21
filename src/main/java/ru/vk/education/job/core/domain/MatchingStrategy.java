package ru.vk.education.job.core.domain;

public interface MatchingStrategy {
    MatchVacancy match(Resume resume, Vacancy vacancy);
}
