package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.cmd.service.ServiceResumeCmd;

import java.util.List;

public class ResumeListCmd implements Command {
    private final ServiceResumeCmd serviceResumeCmd;

    public ResumeListCmd(ServiceResumeCmd serviceResumeCmd) {
        this.serviceResumeCmd = serviceResumeCmd;
    }

    @Override
    public String name() {
        return "user-list";
    }

    @Override
    public void execute(List<String> args) {
        serviceResumeCmd.list().forEach(System.out::println);
    }
}
