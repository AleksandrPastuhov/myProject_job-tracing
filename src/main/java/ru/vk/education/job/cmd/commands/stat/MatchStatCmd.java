package ru.vk.education.job.cmd.commands.stat;

import ru.vk.education.job.cmd.commands.Command;
import ru.vk.education.job.core.service.ServiceStat;

import java.util.*;

public class MatchStatCmd implements Command {
    private final ServiceStat serviceStat;

    public MatchStatCmd(ServiceStat serviceStat) {
        this.serviceStat = serviceStat;
    }

    @Override
    public String name() {
        return "--match";
    }

    @Override
    public void execute(List<String> args) {
        Map<String, Integer> map = serviceStat.executeMatch(minQuantityMatch(args));
        map.keySet().forEach(System.out::println);
    }

    public Integer minQuantityMatch(List<String> args) {
        return Integer.parseInt(args.get(0));
    }
}
