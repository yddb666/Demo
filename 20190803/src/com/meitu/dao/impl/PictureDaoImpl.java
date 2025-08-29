package com.meitu.dao.impl;

import com.langsin.meitu.utils.PoolUtil;
import com.meitu.bean.PageBean;
import com.meitu.bean.Picture;
import com.meitu.dao.PictureDao;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.SQLException;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-08
 */
public class PictureDaoImpl implements PictureDao {
    @Override
    public int add(Picture picture) {
        String sql = "INSERT INTO `picture`(`pname`, `ppath`, `cid`, `praise`, `pdisplay`, `uid`) VALUES (?,?,?,?,?,?);";
        Object[] obj = {picture.getPname(), picture.getPpath(), picture.getCid(), picture.getPraise(), picture.getPdisplay(), picture.getUid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int findCount(String search, String uid) {
        String sql = "select count(uid) as cs from picture where uid = ? and (pname like ? or pdisplay like ?) ";
        Object[] obj = {uid, "%" + search + "%", "%" + search + "%"};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            Number number = qr.query(sql, new ScalarHandler<Number>("cs"), obj);
            return number.intValue();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Picture> findAll(PageBean<Picture> pagebean, String search, String uid) {
        String sql = "select * from picture where uid = ? and (pname like ? or pdisplay like ?) limit ?,?";
        Object[] obj = {uid, "%" + search + "%", "%" + search + "%", (pagebean.getNowpage() - 1) * pagebean.getPagesize(), pagebean.getPagesize()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<Picture> pictures = qr.query(sql, new BeanListHandler<Picture>(Picture.class), obj);
            return pictures;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int findCountByCid(String search, String cid) {
        String sql = null;
        Object[] obj = null;
        if (cid == null||cid.trim().equals("")) {
            sql = "select count(uid) as cs from picture where (pname like ? or pdisplay like ?) ";
            obj = new Object[]{"%" + search + "%", "%" + search + "%"};
        } else {
            sql = "select count(uid) as cs from picture where cid = ? and (pname like ? or pdisplay like ?) ";
            obj = new Object[]{cid, "%" + search + "%", "%" + search + "%"};
        }
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            Number number = qr.query(sql, new ScalarHandler<Number>("cs"), obj);
            return number.intValue();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Picture> findAllByCid(PageBean<Picture> pagebean, String search, String cid) {
        String sql = null;
        Object[] obj = null;
        if (cid == null||cid.trim().equals("")) {
            sql = "select * from picture where (pname like ? or pdisplay like ?) limit ?,?";
            obj = new Object[]{ "%" + search + "%", "%" + search + "%", (pagebean.getNowpage() - 1) * pagebean.getPagesize(), pagebean.getPagesize()};
        } else {
             sql = "select * from picture where cid = ? and (pname like ? or pdisplay like ?) limit ?,?";
           obj = new Object[]{cid, "%" + search + "%", "%" + search + "%", (pagebean.getNowpage() - 1) * pagebean.getPagesize(), pagebean.getPagesize()};

        }
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<Picture> pictures = qr.query(sql, new BeanListHandler<Picture>(Picture.class), obj);
            return pictures;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Picture> findRaise(int start ,int end) {
        String sql = "select * from picture order by praise  desc limit ?,?";
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<Picture> pictures = qr.query(sql, new BeanListHandler<Picture>(Picture.class),start,end);
            return pictures;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateRaise(Picture picture) {
        String sql = "UPDATE `tuser` SET `ustate` = ustate+1 WHERE `pid` = ?";
        Object[] obj = {picture.getPid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql,  obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
