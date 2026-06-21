package ru.vk.education.job.boot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TestAppBoot {
    public static void main(String[] args) {
        SpringApplication.run(TestAppBoot.class, args);
    }
}
