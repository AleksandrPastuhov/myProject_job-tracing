package ru.vk.education.job.core.domain;

public class MatchVacancy {
    private final Resume resume;
    private final Vacancy vacancy;
    private final double score;

    public MatchVacancy(Resume resume, Vacancy vacancy, double score) {
        this.resume = resume;
        this.vacancy = vacancy;
        this.score = score;
    }

    public double getScore() {
        return score;
    }

    public Vacancy getVacancy() {
        return vacancy;
    }
}
