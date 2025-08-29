package com.demo.dao;

import com.demo.pojo.Movie;
import com.demo.util.JdbcUtils;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.ArrayList;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-06-30
 */
public class MovieDao {
    private JdbcTemplate jdbcTemplate = new JdbcTemplate(JdbcUtils.getDataSource());

    public void save(Movie movie) {
        try {
            // 定义保存sql语句
            String sql = "INSERT INTO movie (id,title,cover,rate,url,directors,casts,datePublished,ratingCount) VALUES (?,?,?,?,?,?,?,?,?)";
            // 保存到数据库
            jdbcTemplate.update(
                    sql,
                    movie.getId(),
                    movie.getTitle(),
                    movie.getCover(),
                    movie.getRate(),
                    movie.getUrl(),
                    movie.getDirectors(),
                    movie.getCasts(),
                    movie.getDatePublished(),
                    movie.getRatingCount()
            );
        } catch (Exception e) {
        }
    }

    public List<Movie> findByRateMax() {
        try {
            // 定义保存sql语句
            String sql = "select * from movie m RIGHT JOIN (select max(rate) rate from movie) r on m.rate = r.rate";
            // 保存到数据库
            return jdbcTemplate.query(sql,new BeanPropertyRowMapper<Movie>(Movie.class));
        } catch (Exception e) {
            return new ArrayList<Movie>();
        }
    }

    public List<Movie> findByRateMin() {
        try {
            // 定义保存sql语句
            String sql = "select * from movie m RIGHT JOIN (select min(rate) rate from movie) r on m.rate = r.rate";
            // 保存到数据库
            return jdbcTemplate.query(sql,new BeanPropertyRowMapper<Movie>(Movie.class));
        } catch (Exception e) {
            return new ArrayList<Movie>();
        }
    }

    public int findCountByCartBetween(double start,double end){
        try {
            // 定义保存sql语句
            String sql = "select count(1) from movie where rate between ? and ?";
            // 保存到数据库
            return jdbcTemplate.queryForObject(sql,Integer.class,start,end);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
