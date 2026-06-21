package ru.vk.education.job.cmd.handler;

import ru.vk.education.job.cmd.controller.UserInput;
import ru.vk.education.job.cmd.service.ServiceLog;

import java.util.List;

public class ReadLogHandler implements Handler {
    private final Handler delegate;
    private final ServiceLog serviceLog;

    public ReadLogHandler(CommandHandler delegate, ServiceLog serviceLog) {
        this.delegate = delegate;
        this.serviceLog = serviceLog;
    }

    public void read() {
        List<String> listCommand = serviceLog.list();
        for(String command: listCommand) {
            handle(new UserInput(command));
        }
    }

    @Override
    public void handle(UserInput userInput) {
        delegate.handle(userInput);
    }
}
