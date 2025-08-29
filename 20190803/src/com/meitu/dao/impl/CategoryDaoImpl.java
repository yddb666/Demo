package com.meitu.dao.impl;

import com.langsin.meitu.utils.PoolUtil;
import com.meitu.bean.Category;
import com.meitu.dao.CategoryDao;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;

import java.sql.SQLException;
import java.util.List;

public class CategoryDaoImpl implements CategoryDao {



    @Override
    public List<Category> findByPid(int pid) {
        String sql = "select * from category where pid = ?";
        Object[] obj = {pid};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        List<Category> catelist;
        try {
            catelist = qr.query(sql, new BeanListHandler<Category>(Category.class), obj);
            return catelist;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM `category` WHERE cid=? ;";
        Object[] obj = {id};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
    @Override
    public int update(Category category) {
        String sql = "UPDATE `category` SET `cname` = ? WHERE `cid` =?";
        Object[] obj = {category.getCname(),category.getCid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public Category findById(int id) {
        String sql = "select * from category where cid = ?";
        Object[] obj = {id};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.query(sql, new BeanHandler<Category>(Category.class), obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int add(Category category) {
        String sql = "INSERT INTO `category` (`cname`, `pid`) VALUES (? , ?);";
        Object[] obj = {category.getCname(),category.getPid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
             return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
