package ru.vk.education.job.cmd.commands.stat;

import ru.vk.education.job.cmd.commands.Command;
import ru.vk.education.job.core.service.ServiceStat;

import java.util.*;

public class TopSkillsStatCmd implements Command {
    private final ServiceStat serviceStat;

    public TopSkillsStatCmd(ServiceStat serviceStat) {
        this.serviceStat = serviceStat;
    }

    @Override
    public String name() {
        return "--top-skills";
    }

    @Override
    public void execute(List<String> args) {
        List<String> list = serviceStat.executeTopSkills(limitSkills(args));
        list.forEach(System.out::println);
    }

    public int limitSkills(List<String> args) {
        return Integer.parseInt(args.get(0));
    }
}
