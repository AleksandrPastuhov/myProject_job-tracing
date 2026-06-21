package ru.vk.education.job.cmd.handler;

import ru.vk.education.job.cmd.controller.UserInput;
import ru.vk.education.job.cmd.commands.Command;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class CommandHandler implements Handler {
    private final Map<String, Command> commands = new HashMap<>();

    public CommandHandler(List<Command> commands){
        for(Command command: commands){
            this.commands.put(command.name(), command);
        }
    }

    @Override
    public void handle(UserInput userInput){
        if(commands.containsKey(userInput.command()))
            commands.get(userInput.command()).execute(userInput.args());
    }
}
