package ru.vk.education.job.core.service;

import ru.vk.education.job.core.domain.MatchVacancy;
import ru.vk.education.job.core.domain.Resume;
import ru.vk.education.job.core.domain.SkillBaseMatching;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.*;
import java.util.stream.Collectors;

public class ServiceStat {
    private final ServiceVacancy serviceVacancy;
    private final ServiceResume serviceResume;

    public ServiceStat(ServiceVacancy serviceVacancy, ServiceResume serviceResume) {
        this.serviceVacancy = serviceVacancy;
        this.serviceResume = serviceResume;
    }

    public List<Vacancy> executeExp(Byte exp) {
        return serviceVacancy.list().stream()
                .filter(vacancy -> vacancy.getExp() >= exp)
                .sorted(Comparator.comparing(Vacancy::getName))
                .toList();
    }

    public Map<String, Integer> executeMatch(Integer minQuantityMatch) {
        Map<String, Integer> map = new HashMap<>();
        SkillBaseMatching skillBaseMatching = new SkillBaseMatching();
        for(Resume resume: serviceResume.list()) {
            List<MatchVacancy> matchVacancies = new ArrayList<>();
            for(Vacancy vacancy: serviceVacancy.list()) {
                MatchVacancy matchVacancy = skillBaseMatching.match(resume, vacancy);
                if(matchVacancy.getScore() > 0) {
                    matchVacancies.add(matchVacancy);
                }
            }
            matchVacancies.sort((o1, o2) -> Double.compare(o2.getScore(), o1.getScore()));
            map.put(resume.getName(), matchVacancies.size());
        }

        map.entrySet().stream()
                .filter(user -> user.getValue() >= minQuantityMatch)
                .sorted((o1, o2) -> o1.getKey().compareTo(o2.getKey()));
        return map;
    }

    public List<String> executeTopSkills(Integer limitSkills) {
        return serviceResume.list().stream()
                .flatMap(resume -> resume.getSkills().stream())
                .collect(Collectors.groupingBy(
                        skill -> skill,
                        Collectors.counting()
                ))
                .entrySet().stream()
                .sorted((s1, s2) -> {
                    int compareValue = Long.compare(s2.getValue(), s1.getValue());
                    if(compareValue != 0) return compareValue;
                    else return s1.getKey().compareTo(s2.getKey());
                })
                .map(Map.Entry::getKey)
                .limit(limitSkills)
                .map(s -> s.replace("c++", "c"))
                .toList();
    }
}

