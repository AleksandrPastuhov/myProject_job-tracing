package ru.vk.education.job.cmd.handler;

import ru.vk.education.job.cmd.controller.UserInput;

public interface Handler {
    void handle(UserInput userInput);
}
