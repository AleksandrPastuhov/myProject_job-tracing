package ru.vk.education.job.cmd.controller;

import java.util.*;

public class UserInput {
    private final List<String> commandParts;
    private final String inputString;

    public UserInput(String command) {
        commandParts = List.of(command.trim().split(" "));
        this.inputString = command;
    }

    public String command(){
        return commandParts.get(0);
    }

    public List<String> args(){
        return commandParts.subList(1, commandParts.size());
    }

    public String getInputString() {
        return inputString;
    }
}
