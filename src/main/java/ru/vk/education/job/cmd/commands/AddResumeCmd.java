package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.cmd.service.ServiceResumeCmd;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class AddResumeCmd implements Command {
    private final ServiceResumeCmd serviceResumeCmd;

    public AddResumeCmd(ServiceResumeCmd serviceResumeCmd) {
        this.serviceResumeCmd = serviceResumeCmd;
    }

    @Override
    public String name() {
        return "user";
    }

    @Override
    public void execute(List<String> args) {
        serviceResumeCmd.addResume(userName(args), skills(args), exp(args));
    }

    public String userName(List<String> args){
        return args.get(0);
    }

    public List<String> skills(List<String> args){
        return args.stream()
                .filter(s -> s.startsWith("--skills="))
                .findFirst()
                .map(s -> s.replace("--skills=", "").split(","))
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
