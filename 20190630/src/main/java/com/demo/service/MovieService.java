package com.demo.service;

import com.alibaba.druid.support.json.JSONUtils;
import com.alibaba.fastjson.JSONObject;
import com.demo.dao.MovieDao;
import com.demo.pojo.Movie;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/**
 * @author yindadaibiao
 * @date 2019-06-30
 */
public class MovieService {
    private MovieDao movieDao = new MovieDao();

    public void importMovie() throws IOException {
        int start = 6780;
        while (true) {
            // 获取豆瓣数据
            Document document = Jsoup.connect("https://movie.douban.com/j/new_search_subjects?sort=U&range=0,10&tags=&start=" + start).ignoreContentType(true).userAgent("Mozilla/5.0 (Windows; U; Windows NT 5.1; zh-CN; rv:1.9.2.15)").timeout(50000).get();
            // 获取body数据
            String bodyStr = document.getElementsByTag("body").html();
            // 判断是否有数据
            if ("{\"data\":[]}".equals(bodyStr)) {
                break;
            }
            // 转成map集合
            Map<String, Object> body = JSONObject.parseObject(bodyStr, Map.class);
            // 遍历数据
            for (Map map : (List<Map>) body.get("data")) {
                try {
                    Thread.sleep(1000);
                    // 转成实体类对象
                    Movie movie = JSONObject.parseObject(JSONUtils.toJSONString(map), Movie.class);
                    Document url = Jsoup.connect(movie.getUrl()).ignoreContentType(true).userAgent("Mozilla/5.0 (Windows; U; Windows NT 5.1; zh-CN; rv:1.9.2.15)").timeout(50000).get();
                    Elements type = url.getElementsByAttributeValueEnding("type", "application/ld+json");
                    Map<String, Object> json = JSONObject.parseObject(type.html().replace("@", ""), Map.class);
                    Map<String, Object> aggregateRating = (Map<String, Object>) json.get("aggregateRating");
                    int ratingCount = Integer.parseInt((String) aggregateRating.get("ratingCount"));
                    String datePublished = (String) json.get("datePublished");
                    movie.setDatePublished(datePublished.split("-")[0]);
                    movie.setRatingCount(ratingCount);
                    // 保存
                    movieDao.save(movie);
                } catch (Exception e) {

                }
            }
            start += 20;
        }
    }

    public List<Movie> findByRateMax() {
        return movieDao.findByRateMax();
    }

    public List<Movie> findByRateMin() {
        return movieDao.findByRateMin();
    }

    public int findCountByCartBetween(double start, double end) {
        return movieDao.findCountByCartBetween(start, end);
    }
}
