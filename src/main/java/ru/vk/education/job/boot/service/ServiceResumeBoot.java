package ru.vk.education.job.boot.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.boot.repository.ResumeRepository;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.service.ServiceResume;

import java.util.List;

@Service
public class ServiceResumeBoot implements ServiceResume {
    private final ResumeRepository resumeRepository;

    public ServiceResumeBoot(ResumeRepository vacancyRepository) {
        this.resumeRepository = vacancyRepository;
    }

    public void addResume(String name, List<String> skills, byte exp) {
        resumeRepository.addResume(new Resume(name, skills, exp));
    }

    @Override
    public List<Resume> list() {
        return resumeRepository.list();
    }
    public Resume getResume(String nameResume) {
        return resumeRepository.getResume(nameResume);
    }
}
