package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.cmd.service.ServiceVacancyCmd;

import java.util.Comparator;
import java.util.List;

public class VacancyListCmd implements Command {
    private final ServiceVacancyCmd serviceVacancyCmd;

    public VacancyListCmd(ServiceVacancyCmd serviceVacancyCmd) {
        this.serviceVacancyCmd = serviceVacancyCmd;
    }

    @Override
    public String name() {
        return "job-list";
    }

    @Override
    public void execute(List<String> args) {
        serviceVacancyCmd.list().stream()
                .sorted(Comparator.comparing(Vacancy::getName))
                .forEach(System.out::println);
    }
}
