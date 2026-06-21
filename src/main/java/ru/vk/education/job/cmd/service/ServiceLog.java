package ru.vk.education.job.cmd.service;

import ru.vk.education.job.cmd.controller.UserInput;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class ServiceLog {
    private final Path pathLogFile;

    public ServiceLog() {
        pathLogFile = pathLogFile();
    }

    public Path pathLogFile() {
        Path rootDir = Paths.get("").toAbsolutePath();
        Path pathLogFile = rootDir.resolve(Paths.get("log.txt"));
        try {
            Files.write(pathLogFile, ("").getBytes(),
                    StandardOpenOption.CREATE);
            return pathLogFile;
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return pathLogFile;
        }
    }

    public List<String> list() {
        try {
            return Files.readAllLines(pathLogFile);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return null;
        }
    }

    public void save(UserInput userInput) {
        try {
            Files.write(pathLogFile, (userInput.getInputString() + "\n").getBytes(),
                    StandardOpenOption.APPEND);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
