package ru.vk.education.job.boot.web;

import org.springframework.web.bind.annotation.*;
import ru.vk.education.job.boot.service.ServiceResumeBoot;
import ru.vk.education.job.boot.web.dto.ResumeDto;
import ru.vk.education.job.core.domain.Resume;

import java.util.List;

@RestController
public class UserController {
    private final ServiceResumeBoot serviceResumeBoot;

    public UserController(ServiceResumeBoot serviceResumeBoot) {
        this.serviceResumeBoot = serviceResumeBoot;
    }

    @PostMapping("user")
    public void addResume(@RequestBody ResumeDto resumeDto) {
        serviceResumeBoot.addResume(resumeDto.name, resumeDto.skills, resumeDto.exp);
    }

    //curl -X POST http://localhost:8080/user -H "Content-Type: application/json" -d "{\"name\":\"alice\",\"skills\":[\"java\",\"spring\"],\"exp\":3}"
    //curl -X POST http://localhost:8080/user -H "Content-Type: application/json" -d "{\"name\":\"bob\",\"skills\":[\"java\",\"spring\", \"c++\"],\"exp\":3}"

    @GetMapping("user-list")
    public List<ResumeDto> getResumes() {
        return mapToListResumeDto(serviceResumeBoot.list());
    }

    public List<ResumeDto> mapToListResumeDto(List<Resume> resumes) {
        return resumes.stream().map(ResumeDto::new).toList();
    }
}
