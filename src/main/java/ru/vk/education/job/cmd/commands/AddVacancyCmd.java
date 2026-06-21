package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.cmd.service.ServiceVacancyCmd;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AddVacancyCmd implements Command {
    private final ServiceVacancyCmd serviceVacancyCmd;

    public AddVacancyCmd(ServiceVacancyCmd serviceVacancyCmd){
        this.serviceVacancyCmd = serviceVacancyCmd;
    }

    @Override
    public String name() {
        return "job";
    }

    @Override
    public void execute(List<String> args) {
        Vacancy newVacancy =  serviceVacancyCmd.addVacancy(nameVacancy(args), company(args), tags(args), exp(args));
    }

    public String nameVacancy(List<String> args){
        return args.get(0);
    }

    public String company(List<String> args){
        return args.stream()
                .filter(s -> s.startsWith("--company="))
                .findFirst()
                .map(s -> s.replace("--company=", ""))
                .orElse("");
    }

    public List<String> tags(List<String> args){
        return args.stream()
                .filter(s -> s.startsWith("--tags="))
                .findFirst()
                .map(s -> s.replace("--tags=", "").split(","))
                .map(arr -> Arrays.stream(arr)
                        .distinct()
                        .sorted()
                        .collect(Collectors.toList()))
                .orElseThrow();
    }

    public Byte exp(List<String> args){
        return args.stream()
                .filter(s -> s.startsWith("--exp="))
                .findFirst()
                .map(s -> s.replace("--exp=", ""))
                .map(Byte::parseByte)
                .orElseThrow();
    }
}
