package ru.vk.education.job.core.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Resume {
    private final UUID id;
    private final String name;
    private final List<String> skills;
    private final byte exp;

    public Resume(String name, List<String> skills, byte exp) {
        this.id = UUID.randomUUID();
        this.name = name;
        this.skills = new ArrayList<>(skills);
        this.exp = exp;
    }

    public Resume() {
        this.id = UUID.randomUUID();
        this.name = "";
        this.skills = new ArrayList<>();
        this.exp = 0;
    }

    public Resume(UUID uuid, String name, List<String> skills, byte exp) {
        this.id = uuid;
        this.name = name;
        this.skills = new ArrayList<>(skills);
        this.exp = exp;
    }

    @Override
    public String toString() {
        StringBuilder str = new StringBuilder();
        str.append(name).append(" ");
        for(String skill:skills)
            str.append(skill).append(",");
        str.deleteCharAt(str.length()-1);
        str.append(" ").append(exp);
        return str.toString();
    }

    public long calculateSkillsOverlapTags(Vacancy vacancy) {
        return skills.stream().filter(vacancy::requiresSkill).count();
    }

    public byte getExp() {
        return exp;
    }

    public List<String> getSkills() {
        return new ArrayList<>(skills);
    }

    public String getName() {
        return name;
    }

    public UUID getId() {
        return id;
    }
}
