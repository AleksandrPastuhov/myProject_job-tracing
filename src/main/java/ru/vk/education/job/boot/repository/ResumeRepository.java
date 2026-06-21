package ru.vk.education.job.boot.repository;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.vk.education.job.core.domain.Resume;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.UUID;

@Repository
public class ResumeRepository {

    public ResumeRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    private final RowMapper<Resume> RowMapper = ((rs, rowNum) -> new Resume(
            (UUID) rs.getObject("id"),
            rs.getString("name"),
            List.of(rs.getString("skills").split(",")),
            rs.getByte("exp")
    ));

    public void addResume(Resume resume) {
        String sql = "INSERT INTO RESUME(id, name, skills, exp) VALUES(?, ?, ?, ?) ON CONFLICT (name) DO NOTHING";
        jdbcTemplate.update(sql
                , resume.getId(), resume.getName(), String.join(",", resume.getSkills()), resume.getExp());
    }

    public List<Resume> list() {
        return jdbcTemplate.query("SELECT * FROM RESUME", RowMapper);
    }

    public Resume getResume(String nameResume) {
        try {
            String sql = "SELECT * FROM RESUME WHERE name= ?";
            return jdbcTemplate.queryForObject(sql, RowMapper, nameResume);
        } catch (EmptyResultDataAccessException e) {
            return null;
        }
    }
}
