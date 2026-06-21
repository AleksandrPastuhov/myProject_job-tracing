package ru.vk.education.job.cmd.handler;

import ru.vk.education.job.cmd.controller.UserInput;
import ru.vk.education.job.cmd.service.ServiceLog;

public class LoggedCommandHandler implements Handler {
    private final Handler delegate;
    private final ServiceLog serviceLog;

    public LoggedCommandHandler(CommandHandler delegate, ServiceLog serviceLog) {
        this.delegate = delegate;
        this.serviceLog = serviceLog;
    }

    @Override
    public void handle(UserInput userInput){
        delegate.handle(userInput);
        serviceLog.save(userInput);
    }

}
