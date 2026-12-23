package uz.pdp.movies.service;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import uz.pdp.movies.entity.Movie;
import uz.pdp.movies.exceptions.MovieNotFoundException;

import java.util.List;

@Service
public class MovieService {
private final JdbcTemplate jdbcTemplate;

    public MovieService(@Qualifier("movieJdbcTemplate")JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Movie findById(Integer id) {
        var sql = "select * from movies where id=?";
        BeanPropertyRowMapper<Movie> mapper = BeanPropertyRowMapper.newInstance(Movie.class);
        List<Movie> list = jdbcTemplate.query(sql, mapper, id);
        if (list.isEmpty()) {
            throw new MovieNotFoundException("Movie not found by given id : " + id);
        }
        return list.get(0);
    }


    public List<Movie> findAll() {
        var sql = "select * from movies";
        BeanPropertyRowMapper<Movie> mapper = BeanPropertyRowMapper.newInstance(Movie.class);
        return jdbcTemplate.query(sql, mapper);
    }

}
