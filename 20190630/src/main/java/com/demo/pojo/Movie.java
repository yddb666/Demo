package com.demo.pojo;

/**
 * @author yindadaibiao
 * @date 2019-06-30
 */
public class Movie {
    private Long id;
    private String title;
    private String cover;
    private Double rate;
    private String url;
    private String directors;
    private String casts;
    private String datePublished;
    private Integer ratingCount;

    public String getDatePublished() {
        return datePublished;
    }

    public void setDatePublished(String datePublished) {
        this.datePublished = datePublished;
    }

    public Integer getRatingCount() {
        return ratingCount;
    }

    public void setRatingCount(Integer ratingCount) {
        this.ratingCount = ratingCount;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setId(String id) {
        this.id = Long.valueOf(id);
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getCover() {
        return cover;
    }

    public void setCover(String cover) {
        this.cover = cover;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getDirectors() {
        return directors;
    }

    public void setDirectors(String directors) {
        this.directors = directors;
    }

    public String getCasts() {
        return casts;
    }

    public void setCasts(String casts) {
        this.casts = casts;
    }

    @Override
    public String toString() {
        return
                "电影名:" + title +
                        " , 海报='" + cover +
                        " , 分数='" + rate +
                        " , url='" + url +
                        " , 导演='" + directors +
                        " , 主演='" + casts;
    }
}
