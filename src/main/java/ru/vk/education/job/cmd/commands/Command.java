package ru.vk.education.job.cmd.commands;

import java.util.List;

public interface Command {
    String name();

    void execute(List<String> args);
}
