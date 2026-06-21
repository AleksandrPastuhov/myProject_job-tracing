package ru.vk.education.job.cmd.service;

import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.service.ServiceResume;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class ServiceResumeCmd implements ServiceResume {
    private final Map<String, Resume> resumes = new ConcurrentHashMap<>();

    public Resume addResume(String userName, List<String> skills, Byte exp) {
        if(!resumes.containsKey(userName)) {
            Resume newResume = new Resume(userName, skills, exp);
            resumes.put(userName, newResume);
            return newResume;
        } else {
            return resumes.get(userName);
        }
    }

    @Override
    public List<Resume> list(){
        return resumes.values().stream().toList();
    }

    public Resume getResume(String name) {
        if(resumes.containsKey(name))
            return resumes.get(name);
        return null;
    }
}
