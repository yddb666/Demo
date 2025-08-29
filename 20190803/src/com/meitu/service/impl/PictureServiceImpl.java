package com.meitu.service.impl;

import com.meitu.bean.PageBean;
import com.meitu.bean.Picture;
import com.meitu.dao.PictureDao;
import com.meitu.dao.impl.PictureDaoImpl;
import com.meitu.service.PictureService;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-08
 */
public class PictureServiceImpl implements PictureService {
    private PictureDao pictureDao = new PictureDaoImpl();

    @Override
    public int add(Picture picture) {
        return pictureDao.add(picture);
    }

    @Override
    public PageBean<Picture> findAll(PageBean<Picture> pagebean, String search, String uid) {
        int total = pictureDao.findCount(search, uid);
        pagebean.setTotal(total);
        List<Picture> datas = pictureDao.findAll(pagebean, search, uid);
        pagebean.setDatas(datas);
        return pagebean;
    }

    @Override
    public PageBean<Picture> findIndex(PageBean<Picture> pagebean, String search, String cid) {
        int total = pictureDao.findCountByCid(search, cid);
        pagebean.setTotal(total);
        List<Picture> datas = pictureDao.findAllByCid(pagebean, search, cid);
        pagebean.setDatas(datas);
        return pagebean;
    }

    @Override
    public List<Picture> findRaise(int start ,int end) {
        return pictureDao.findRaise(start,end);
    }

    @Override
    public int updateRaise(Picture picture) {
        return pictureDao.updateRaise( picture);
    }
}
