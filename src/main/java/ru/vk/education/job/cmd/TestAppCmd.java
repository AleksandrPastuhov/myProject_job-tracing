package ru.vk.education.job.cmd;

import ru.vk.education.job.cmd.controller.UserInput;
import ru.vk.education.job.cmd.commands.*;
import ru.vk.education.job.cmd.handler.CommandHandler;
import ru.vk.education.job.cmd.handler.LoggedCommandHandler;
import ru.vk.education.job.cmd.handler.ReadLogHandler;
import ru.vk.education.job.cmd.commands.stat.ExpStatCmd;
import ru.vk.education.job.cmd.commands.stat.MatchStatCmd;
import ru.vk.education.job.cmd.commands.stat.TopSkillsStatCmd;
import ru.vk.education.job.cmd.service.ServiceNotification;
import ru.vk.education.job.cmd.service.ServiceLog;
import ru.vk.education.job.cmd.service.ServiceResumeCmd;
import ru.vk.education.job.core.service.ServiceStat;
import ru.vk.education.job.cmd.service.ServiceVacancyCmd;

import java.util.List;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class TestAppCmd {
    public static void main(String[] args) {
        ServiceResumeCmd serviceResumeCmd = new ServiceResumeCmd();
        ServiceVacancyCmd serviceVacancyCmd = new ServiceVacancyCmd();
        ServiceLog serviceLog = new ServiceLog();
        ServiceNotification serviceNotification = new ServiceNotification(serviceResumeCmd, serviceVacancyCmd);
        ServiceStat serviceStat = new ServiceStat(serviceVacancyCmd, serviceResumeCmd);

        CommandHandler statHandler = new CommandHandler(List.of(
                new ExpStatCmd(serviceStat),
                new MatchStatCmd(serviceStat),
                new TopSkillsStatCmd(serviceStat)
        ));

        CommandHandler commandHandler = new CommandHandler(List.of(
                new AddResumeCmd(serviceResumeCmd),
                new ResumeListCmd(serviceResumeCmd),
                new AddVacancyCmd(serviceVacancyCmd),
                new VacancyListCmd(serviceVacancyCmd),
                new HistoryCmd(serviceLog),
                new MatchCmd(serviceResumeCmd, serviceVacancyCmd),
                new StatCmd(statHandler)
        ));
        LoggedCommandHandler loggedCommandHandler = new LoggedCommandHandler(commandHandler, serviceLog);

        CommandHandler changesHandler = new CommandHandler(List.of(
                new AddResumeCmd(serviceResumeCmd),
                new AddVacancyCmd(serviceVacancyCmd)
        ));
        ReadLogHandler readLogHandler = new ReadLogHandler(changesHandler, serviceLog);
        readLogHandler.read();

        ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();
        scheduledExecutorService.scheduleWithFixedDelay(serviceNotification, 0, 10, TimeUnit.SECONDS);

        Scanner scanner = new Scanner(System.in);
        while (true){
            UserInput input = new UserInput(scanner.nextLine());
            if(input.command().equals("exit")) break;
            loggedCommandHandler.handle(input);
        }
        stopExecutorService(scheduledExecutorService);
    }

    public static void stopExecutorService(ExecutorService executorService) {
        executorService.shutdown();
        try {
            if(!executorService.awaitTermination(10, TimeUnit.SECONDS)) {
                executorService.shutdownNow();
                if(!executorService.awaitTermination(10, TimeUnit.SECONDS)) {
                    System.out.println("Пулл не завершился");
                }
            }
        } catch (InterruptedException ex) {
            executorService.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}