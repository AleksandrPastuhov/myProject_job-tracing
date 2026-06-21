package ru.vk.education.job.boot.repository;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.vk.education.job.core.domain.Vacancy;

import java.util.List;
import java.util.UUID;

@Repository
public class VacancyRepository {

    public VacancyRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final JdbcTemplate jdbcTemplate;

    public void addVacancy(Vacancy vacancy) {
        String sql = "INSERT INTO VACANCY (id, name, company, tags, exp) VALUES(?, ?, ?, ?, ?) ON CONFLICT (name) DO NOTHING";
        jdbcTemplate.update(sql
                , vacancy.getId(), vacancy.getName(), vacancy.getCompany(), String.join(",", vacancy.getTags()), vacancy.getExp());
    }


    public List<Vacancy> list() {
        return jdbcTemplate.query("SELECT * FROM VACANCY", (rs, rowNum) -> new Vacancy(
                (UUID) rs.getObject("id"),
                rs.getString("name"),
                rs.getString("company"),
                List.of(rs.getString("tags").split(",")),
                rs.getByte("exp")
        ));
    }
}
