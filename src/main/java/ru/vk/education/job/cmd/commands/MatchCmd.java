package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.core.domain.MatchVacancy;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.SkillBaseMatching;
import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.cmd.service.ServiceResumeCmd;
import ru.vk.education.job.cmd.service.ServiceVacancyCmd;

import java.util.ArrayList;
import java.util.List;

public class MatchCmd implements Command {
    private final ServiceVacancyCmd serviceVacancyCmd;
    private final ServiceResumeCmd serviceResumeCmd;

    public MatchCmd(ServiceResumeCmd serviceResumeCmd, ServiceVacancyCmd serviceVacancyCmd) {
        this.serviceVacancyCmd = serviceVacancyCmd;
        this.serviceResumeCmd = serviceResumeCmd;
    }

    @Override
    public String name() {
        return "suggest";
    }

    @Override
    public void execute(List<String> args) {
        Resume resume = serviceResumeCmd.getResume(nameResume(args));
        if(resume == null) return;

        SkillBaseMatching skillBaseMatching = new SkillBaseMatching();
        List<MatchVacancy> matchVacancies = new ArrayList<>();
        for(Vacancy vacancy: serviceVacancyCmd.list()) {
            MatchVacancy matchVacancy = skillBaseMatching.match(resume, vacancy);
            if(matchVacancy.getScore() > 0) {
                matchVacancies.add(matchVacancy);
            }
        }

        matchVacancies = matchVacancies.stream()
                .sorted(((o1, o2) -> Double.compare(o2.getScore(), o1.getScore())))
                .limit(2)
                .toList();

        for(MatchVacancy matchVacancy: matchVacancies) {
            System.out.println(matchVacancy.getVacancy());
        }
    }

    public String nameResume(List<String> args) {
        return args.get(0);
    }
}
