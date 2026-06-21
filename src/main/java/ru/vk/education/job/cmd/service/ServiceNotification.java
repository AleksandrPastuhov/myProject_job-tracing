package ru.vk.education.job.cmd.service;

import ru.vk.education.job.core.domain.MatchVacancy;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.SkillBaseMatching;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ServiceNotification implements Runnable{
    private final ServiceResumeCmd serviceResumeCmd;
    private final ServiceVacancyCmd serviceVacancyCmd;

    public ServiceNotification(ServiceResumeCmd serviceResumeCmd, ServiceVacancyCmd serviceVacancyCmd) {
        this.serviceResumeCmd = serviceResumeCmd;
        this.serviceVacancyCmd = serviceVacancyCmd;
    }

    @Override
    public void run() {
        Map<String, List<MatchVacancy>> matches = new HashMap<>();
        SkillBaseMatching skillBaseMatching = new SkillBaseMatching();
        for(Resume resume: serviceResumeCmd.list()) {
            List<MatchVacancy> matchVacancies = new ArrayList<>();
            for(Vacancy vacancy: serviceVacancyCmd.list()) {
                MatchVacancy matchVacancy = skillBaseMatching.match(resume, vacancy);
                if(matchVacancy.getScore() > 0) {
                    matchVacancies.add(matchVacancy);
                }
            }
            matchVacancies.sort((o1, o2) -> Double.compare(o2.getScore(), o1.getScore()));
            matches.put(resume.getName(), matchVacancies);
        }
        for(String nameResume: matches.keySet()) {
            if(matches.get(nameResume).get(0) != null )
                System.out.println(nameResume + ", лучшее предложение — " + matches.get(nameResume).get(0).getVacancy());
        }
    }
}
