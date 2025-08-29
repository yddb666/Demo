package com.demo.controller;

import com.demo.pojo.Movie;
import com.demo.service.MovieService;

import java.io.IOException;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-06-30
 */
public class MovieController {
    public static void main(String[] args) throws IOException {
        MovieService movieService = new MovieService();
        // 导入数据
//        movieService.importMovie();

        System.out.println("==========分割线==========");
        // 最高分电影
        List<Movie> max = movieService.findByRateMax();
        System.out.println("最高分的电影有:");
        for (Movie movie : max) {
            System.out.println(movie);
        }

        System.out.println("==========分割线==========");
        // 最低分电影
        List<Movie> min = movieService.findByRateMin();
        System.out.println("最低分的电影有:");
        for (Movie movie : min) {
            System.out.println(movie);
        }
        System.out.println("==========分割线==========");
        System.out.println("评分9-10:" + movieService.findCountByCartBetween(9, 10) + "部");
        System.out.println("评分8-8.9:" + movieService.findCountByCartBetween(8, 8.9) + "部");
        System.out.println("评分7-7.9:" + movieService.findCountByCartBetween(7, 7.9) + "部");
        System.out.println("评分6-6.9:" + movieService.findCountByCartBetween(6, 6.9) + "部");
        System.out.println("评分5-5.9:" + movieService.findCountByCartBetween(5, 5.9) + "部");
        System.out.println("评分4-4.9:" + movieService.findCountByCartBetween(4, 4.9) + "部");
        System.out.println("评分3-3.9:" + movieService.findCountByCartBetween(3, 3.9) + "部");
        System.out.println("评分2-2.9:" + movieService.findCountByCartBetween(2, 2.9) + "部");
        System.out.println("评分1-1.9:" + movieService.findCountByCartBetween(1, 1.9) + "部");
        System.out.println("评分0-0.9:" + movieService.findCountByCartBetween(0, 0.9) + "部");

        // 每年电影数量
        // select datePublished,SUM(ratingCount) from movie GROUP BY datePublished;
        // 每年评分数量
        // select datePublished,count(datePublished) from movie GROUP BY datePublished;
        // 每年最低分
        // select m1.datePublished,count(m2.datePublished)from movie m1 LEFT JOIN movie m2 on m1.id=m2.id and m2.rate <=4 GROUP BY m1.datePublished
        // 每年最高分
        // select m1.datePublished,count(m2.datePublished)from movie m1 LEFT JOIN movie m2 on m1.id=m2.id and m2.rate >=9 GROUP BY m1.datePublished
    }
}
