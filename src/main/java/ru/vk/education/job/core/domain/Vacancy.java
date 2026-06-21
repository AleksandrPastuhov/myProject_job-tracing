package ru.vk.education.job.core.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Vacancy {
    private UUID id;
    private String name;
    private String company;
    private List<String> tags;
    private byte exp;

    public Vacancy(String name, String company, List<String> tags, byte exp) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.company = company;
        this.tags = new ArrayList<>(tags);
        this.exp = exp;
    }

    public Vacancy(UUID uuid, String name, String company, List<String> tags, byte exp) {
        this.id = uuid;
        this.name = name;
        this.company = company;
        this.tags = new ArrayList<>(tags);
        this.exp = exp;
    }

    public Vacancy() {
        this.id = UUID.randomUUID();
        this.name = "";
        this.company = "";
        this.tags = new ArrayList<>();
        this.exp = 0;
    }

    @Override
    public String toString(){
        return name + " at " + company;
    }

    public boolean requiresSkill(String skill) {
        return tags.contains(skill);
    }

    public boolean isEnoughExp(Resume resume) {
        return resume.getExp() >= exp;
    }

    public byte getExp(){
        return exp;
    }

    public String getName(){
        return name;
    }

    public UUID getId() {
        return id;
    }

    public String getCompany() {
        return company;
    }

    public List<String> getTags() {
        return tags;
    }
}
