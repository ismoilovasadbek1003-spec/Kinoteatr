package uz.pdp.seances.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import uz.pdp.seances.entity.Seance;
import uz.pdp.seances.exceptions.SeanceNotFoundException;

import java.util.List;

@Service
public class SeanceService {
    private final JdbcTemplate jdbcTemplate;

    public SeanceService(@Qualifier("seanceJdbcTemplate") JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }


    public List<Seance> findAll() {
        var sql = "select * from seances";
        BeanPropertyRowMapper<Seance> mapper = BeanPropertyRowMapper.newInstance(Seance.class);
        return jdbcTemplate.query(sql, mapper);
    }

    public Seance findById(Integer id) {
        var sql = "select * from movies where id=?";
        BeanPropertyRowMapper<Seance> mapper = BeanPropertyRowMapper.newInstance(Seance.class);
        List<Seance> list = jdbcTemplate.query(sql, mapper, id);
        if (list.isEmpty()) {
            throw new SeanceNotFoundException("Movie not found by given id : " + id);
        }
        return list.get(0);
    }


}
