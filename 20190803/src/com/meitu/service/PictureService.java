package com.meitu.service;

import com.meitu.bean.PageBean;
import com.meitu.bean.Picture;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-08
 */
public interface PictureService {
     int add(Picture picture) ;

    PageBean<Picture> findAll(PageBean<Picture> pagebean, String search, String uid);

    PageBean<Picture> findIndex(PageBean<Picture> pagebean, String search, String cid);

    List<Picture> findRaise(int start ,int end);

    int updateRaise(Picture picture);
}
