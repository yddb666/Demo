package com.meitu.dao.impl;

import com.langsin.meitu.utils.PoolUtil;
import com.meitu.bean.Notice;
import com.meitu.bean.PageBean;
import com.meitu.dao.NoticeDao;
import org.apache.commons.dbutils.QueryRunner;
import org.apache.commons.dbutils.handlers.BeanHandler;
import org.apache.commons.dbutils.handlers.BeanListHandler;
import org.apache.commons.dbutils.handlers.ScalarHandler;

import java.sql.SQLException;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-08-06
 */
public class NoticeDaoImpl implements NoticeDao {
    private QueryRunner queryRunner = new QueryRunner(PoolUtil.getDataSource());

    @Override
    public int findCount() {
        String sql = "select count(nid) as cs from notice";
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
    public List<Notice> findAll(PageBean<Notice> pagebean) {
        String sql = "select * from notice limit ?,?";
        Object[] obj = {(pagebean.getNowpage() - 1) * pagebean.getPagesize(), pagebean.getPagesize()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            List<Notice> list = qr.query(sql, new BeanListHandler<Notice>(Notice.class), obj);
            return list;
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public Notice findById(int id) {
        String sql = "select * from notice where nid = ?";
        Object[] obj = {id};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());

        try {
            return qr.query(sql, new BeanHandler<Notice>(Notice.class), obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int delete(int id) {
        String sql = "DELETE FROM `notice` WHERE nid=? ;";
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
    public int add(Notice notice) {
        String sql = "INSERT INTO `notice`( `nname`, `ncontent`, `ntime`, `nstate`) VALUES ( ?, ?, ?, ?);";
        Object[] obj = {notice.getNname(),notice.getNcontent(),notice.getNtime(),notice.getNstate()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int update(Notice notice) {
        String sql = "UPDATE `notice` SET `nname` = ?, `ncontent` = ?, `ntime` = ?, `nstate` = ? WHERE `nid` = ?;";
        Object[] obj = {notice.getNname(),notice.getNcontent(),notice.getNtime(),notice.getNstate(),notice.getNid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql, obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public int updateStatus(Notice notice) {
        String sql = "UPDATE `notice` SET `nstate` = ? WHERE `nid` = ?";
        Object[] obj = {notice.getNstate(),notice.getNid()};
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.update(sql,  obj);
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<Notice> find() {
        String sql = "select * from notice where nstate = 1 ORDER BY ntime DESC";
        QueryRunner qr = new QueryRunner(PoolUtil.getDataSource());
        try {
            return qr.query(sql, new BeanListHandler<Notice>(Notice.class));
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }
}
