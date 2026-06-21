package ru.vk.education.job.boot.web.dto;

import ru.vk.education.job.core.domain.Resume;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ResumeDto {
    public String name;
    public List<String> skills;
    public byte exp;

    public ResumeDto(String name, List<String> skills, byte exp) {
        this.name = name;
        this.skills = new ArrayList<>(skills);
        this.exp = exp;
    }

    public ResumeDto(Resume resume) {
        this.name = resume.getName();
        this.skills = new ArrayList<>(resume.getSkills());
        this.exp = resume.getExp();
    }

    public ResumeDto(){};
}
