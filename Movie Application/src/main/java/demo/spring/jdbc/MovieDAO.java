package demo.spring.jdbc;

import org.springframework.jdbc.core.JdbcTemplate;

public class MovieDAO {
    private JdbcTemplate jdbcTemplate;

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int insertMovie(Movie m1) {
        String query = "insert into movies values(" + m1.getId() + ",'" + m1.getName() + "')";
        return jdbcTemplate.update(query);
    }

    public int deleteMovie(Movie m2) {
        String query = "delete from movies where id=" + m2.getId();
        return jdbcTemplate.update(query);
    }

    public int UpdateMovie(Movie m2) {
        String query = "update movies set name='" + m2.getName() + "' where id=" + m2.getId();
        return jdbcTemplate.update(query);
    }
}
