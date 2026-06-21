package ru.vk.education.job.core.domain;

public class SkillBaseMatching implements MatchingStrategy {
    @Override
    public MatchVacancy match(Resume resume, Vacancy vacancy) {
        long overlap = resume.calculateSkillsOverlapTags(vacancy);
        double score = vacancy.isEnoughExp(resume) ? overlap: overlap / 2.0;
        return new MatchVacancy(resume, vacancy, score);
    }
}
