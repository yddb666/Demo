package com.meitu.dao;

import com.meitu.bean.Notice;
import com.meitu.bean.PageBean;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-06
 */
public interface NoticeDao {
    int findCount();

    List<Notice> findAll(PageBean<Notice> pagebean);

    Notice findById(int id);

    int delete(int parseInt);

    int add(Notice notice);

    int update(Notice notice);

    int updateStatus(Notice notice);

    List<Notice> find();
}
