package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.cmd.service.ServiceLog;

import java.util.List;

public class HistoryCmd implements Command {
    private final ServiceLog serviceLog;

    public HistoryCmd(ServiceLog serviceLog) {
        this.serviceLog = serviceLog;
    }

    @Override
    public String name() {
        return "history";
    }

    @Override
    public void execute(List<String> args) {
        List<String> commandsLog = serviceLog.list();
        for(String command: commandsLog){
            System.out.println(command);
        }
    }
}
