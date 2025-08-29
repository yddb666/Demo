package com.meitu.dao;

import com.meitu.bean.PageBean;
import com.meitu.bean.Picture;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-08
 */
public interface PictureDao {
    int add(Picture picture);

    int findCount(String search, String uid);

    List<Picture> findAll(PageBean<Picture> pagebean, String search, String uid);

    int findCountByCid(String search, String cid);

    List<Picture> findAllByCid(PageBean<Picture> pagebean, String search, String cid);

    List<Picture> findRaise(int start ,int end);

    int updateRaise(Picture picture);
}
