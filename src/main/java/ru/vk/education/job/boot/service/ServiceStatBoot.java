package ru.vk.education.job.boot.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.core.service.ServiceStat;

@Service
public class ServiceStatBoot extends ServiceStat {
    public ServiceStatBoot(ServiceVacancyBoot serviceVacancyBoot, ServiceResumeBoot serviceResumeBoot) {
        super(serviceVacancyBoot, serviceResumeBoot);
    }
}
