package ru.vk.education.job.cmd.commands.stat;

import ru.vk.education.job.cmd.commands.Command;
import ru.vk.education.job.core.domain.Vacancy;
import ru.vk.education.job.core.service.ServiceStat;

import java.util.List;

public class ExpStatCmd implements Command {
    private final ServiceStat serviceStat;

    public ExpStatCmd(ServiceStat serviceStat) {
        this.serviceStat = serviceStat;
    }

    @Override
    public String name() {
        return "--exp";
    }

    @Override
    public void execute(List<String> args) {
        List<Vacancy> vacancyList = serviceStat.executeExp(exp(args));
        vacancyList.forEach(System.out::println);
    }

    public byte exp(List<String> args) {
        return Byte.parseByte(args.get(0));
    }
}
