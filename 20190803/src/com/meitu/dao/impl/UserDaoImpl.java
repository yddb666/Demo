package com.meitu.dao.impl;

import com.langsin.meitu.utils.PoolUtil;
import com.meitu.bean.PageBean;
import com.meitu.bean.User;
import com.meitu.dao.UserDao;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.SQLException;
import java.util.List;

public class UserDaoImpl implements UserDao {
    private QueryRunner queryRunner = new QueryRunner(PoolUtil.getDataSource());

    @Override
    public List<User> userlist() {
        String sql = "select * from tuser";
        Object[] obj = null;
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<User> users = qr.query(sql, new BeanListHandler<User>(User.class), obj);
            return users;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int findCount() {
        String sql = "select count(uid) as cs from tuser";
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
    public List<User> findAll(PageBean<User> pagebean) {
        String sql = "select * from tuser limit ?,?";
        Object[] obj = {(pagebean.getNowpage() - 1) * pagebean.getPagesize(), pagebean.getPagesize()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<User> users = qr.query(sql, new BeanListHandler<User>(User.class), obj);
            return users;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public void register(User user) {
        String sql = "insert into tuser (uname,upassword,unick,usex,ubirthday,uemail) values(?,?,?,?,?,?)";
        Object[] obj = {user.getUname(), user.getUpassword(), user.getUnick(), user.getUsex(), user.getUbirthday(), user.getUemail()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }  // JDBC 里  增删改 update
    }

    @Override
    public User findByUnameAndUpassword(User user) {
        String sql = "select * from tuser where uname=? and upassword=?";
        Object[] obj = {user.getUname(), user.getUpassword()};
        try {
            return queryRunner.query(sql, new BeanHandler<User>(User.class), obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateStatus(User user) {
        String sql = "UPDATE `tuser` SET `ustate` = ? WHERE `uid` = ?";
        Object[] obj = {user.getUstate(),user.getUid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql,  obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public User findById(int id) {
        String sql = "select * from tuser where uid=? ";
        Object[] obj = {id};
        try {
            return queryRunner.query(sql, new BeanHandler<User>(User.class), obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(User user) {
        String sql = "UPDATE `tuser` SET  `upassword` = ?, `unick` = ?, `usex` = ?, `ubirthday` = ?, `uemail` = ? WHERE `uid` = ?;";
        Object[] obj = {user.getUpassword(),user.getUnick(),user.getUsex(),user.getUbirthday(),user.getUemail(),user.getUid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql,  obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateAvatar(User user) {
        String sql = "UPDATE `tuser` SET  `uphoto` = ? WHERE `uid` = ?;";
        Object[] obj = {user.getUphoto(),user.getUid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql,  obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

}
