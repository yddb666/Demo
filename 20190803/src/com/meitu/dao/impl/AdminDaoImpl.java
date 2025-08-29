package com.meitu.dao.impl;

import com.langsin.meitu.utils.PoolUtil;
import com.meitu.bean.*;
import com.meitu.dao.AdminDao;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.SQLException;
import java.util.List;

public class AdminDaoImpl implements AdminDao {

    @Override
    public AdminRole login(Admin login) {
        //sql
        String sql = "select a.aid,a.aname,a.apassword,a.rid,r.rname,r.rdisplay from "
                + "tadmin a left join role r on a.rid = r.rid where a.aname = ? and a.apassword = ?";
        //参数
        Object[] obj = {login.getAname(), login.getApassword()};
        //DBUtile执行
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            AdminRole adminRole = qr.query(sql, new BeanHandler<AdminRole>(AdminRole.class), obj);
            //返回封装数据
            return adminRole;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int findCount() {
        String sql = "select count(aid) as cs from tadmin";
        Object[] obj = null;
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
    public List<AdminRole> findAll(PageBean<AdminRole> pagebean) {
        String sql = "select * from tadmin a left join role r on a.rid = r.rid limit ?,?";
        Object[] obj = {(pagebean.getNowpage() - 1) * pagebean.getPagesize(), pagebean.getPagesize()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<AdminRole> list = qr.query(sql, new BeanListHandler<AdminRole>(AdminRole.class), obj);
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateRole(Admin admin) {
        String sql = "UPDATE `tadmin` SET `rid` = ? WHERE `aid` = ?";
        Object[] obj = {admin.getRid(), admin.getAid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public Admin findById(int aid) {
        String sql = "select * from tadmin where aid = ?";
        Object[] obj = {aid};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.query(sql, new BeanHandler<Admin>(Admin.class), obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updatePassword(Admin admin) {
        String sql = "UPDATE `tadmin` SET `apassword` = ? WHERE `aid` = ?";
        Object[] obj = {admin.getApassword(), admin.getAid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

}
