package ru.vk.education.job.boot.sheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.vk.education.job.boot.service.ServiceResumeBoot;
import ru.vk.education.job.boot.service.ServiceVacancyBoot;
import ru.vk.education.job.core.domain.MatchVacancy;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.SkillBaseMatching;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class ScheduledTask {
    private final ServiceResumeBoot serviceResumeBoot;
    private final ServiceVacancyBoot serviceVacancyBoot;

    public ScheduledTask(ServiceResumeBoot serviceResumeBoot, ServiceVacancyBoot serviceVacancyBoot) {
        this.serviceResumeBoot = serviceResumeBoot;
        this.serviceVacancyBoot = serviceVacancyBoot;
    }

    @Scheduled(fixedRate = 5000)
    public void bestVacancy() {
        Map<String, MatchVacancy> matches = new HashMap<>();
        SkillBaseMatching skillBaseMatching = new SkillBaseMatching();
        for(Resume resume: serviceResumeBoot.list()) {
            List<MatchVacancy> matchVacancies = new ArrayList<>();
            for(Vacancy vacancy: serviceVacancyBoot.list()) {
                MatchVacancy matchVacancy = skillBaseMatching.match(resume, vacancy);
                if(matchVacancy.getScore() > 0) {
                    matchVacancies.add(matchVacancy);
                }
            }
            matchVacancies.sort((o1, o2) -> Double.compare(o2.getScore(), o1.getScore()));
            if(!matchVacancies.isEmpty())
                matches.put(resume.getName(), matchVacancies.get(0));
        }
        for(String nameResume: matches.keySet()) {
            if(matches.get(nameResume) != null )
                System.out.println(nameResume + ", лучшее предложение — " + matches.get(nameResume).getVacancy());
        }
    }
}
