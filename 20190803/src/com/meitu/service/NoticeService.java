package com.meitu.service;

import com.meitu.bean.Notice;
import com.meitu.bean.PageBean;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-06
 */
public interface NoticeService {
    PageBean<Notice>  findAll(PageBean<Notice> pagebean);

    Notice findById(int parseInt);

    int delete(int parseInt);

    int add(Notice notice);

    int updateStatus(Notice notice);

    List<Notice> find();
}
