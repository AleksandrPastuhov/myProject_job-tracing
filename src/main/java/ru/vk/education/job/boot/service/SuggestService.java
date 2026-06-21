package ru.vk.education.job.boot.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.core.domain.MatchVacancy;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.SkillBaseMatching;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.ArrayList;
import java.util.List;

@Service
public class SuggestService {
    private final ServiceResumeBoot serviceResumeBoot;
    private final ServiceVacancyBoot serviceVacancyBoot;

    public SuggestService(ServiceResumeBoot serviceResumeBoot, ServiceVacancyBoot serviceVacancyBoot) {
        this.serviceResumeBoot = serviceResumeBoot;
        this.serviceVacancyBoot = serviceVacancyBoot;
    }

    public List<Vacancy> getBestVacancy(String nameResume) {
        Resume resume = serviceResumeBoot.getResume(nameResume);
        if (resume == null) return List.of();

        SkillBaseMatching skillBaseMatching = new SkillBaseMatching();
        List<MatchVacancy> matchVacancies = new ArrayList<>();
        for(Vacancy vacancy: serviceVacancyBoot.list()) {
            MatchVacancy matchVacancy = skillBaseMatching.match(resume, vacancy);
            if(matchVacancy.getScore() > 0) {
                matchVacancies.add(matchVacancy);
            }
        }
        return matchVacancies.stream()
                .sorted(((o1, o2) -> Double.compare(o2.getScore(), o1.getScore())))
                .limit(2)
                .map(MatchVacancy::getVacancy)
                .toList();
    }
}
