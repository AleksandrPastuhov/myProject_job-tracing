package ru.vk.education.job.cmd.commands;

import ru.vk.education.job.cmd.handler.Handler;
import ru.vk.education.job.cmd.controller.UserInput;

import java.util.List;

public class StatCmd implements Command {
    private final Handler delegate;

    public StatCmd(Handler delegate) {
        this.delegate = delegate;
    }

    @Override
    public String name() {
        return "stat";
    }

    @Override
    public void execute(List<String> args) {
        UserInput input = new UserInput(String.join(" ", args));
        delegate.handle(input);
    }
}
