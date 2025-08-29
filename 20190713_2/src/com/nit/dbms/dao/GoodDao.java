package com.nit.dbms.dao;

import com.nit.dbms.pojo.Good;
import com.nit.dbms.pojo.Item;
import com.nit.dbms.utils.JdbcUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-07-15
 */
public class GoodDao {
    public List<Good> findAll() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Good> list = new ArrayList<>();
        try {
            connection = JdbcUtils.getConnection();
            String sql = "select * from t_good";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer g_no = resultSet.getInt("g_no");
                String g_name = resultSet.getString("g_name");
                Integer g_stock = resultSet.getInt("g_stock");
                Integer g_id = resultSet.getInt("g_id");
                Good good = new Good();
                good.setG_id(g_id);
                good.setG_stock(g_stock);
                good.setG_name(g_name);
                good.setG_no(g_no);
                list.add(good);
            }
        } catch (SQLException e) {
        } finally {
            JdbcUtils.close(connection, preparedStatement, resultSet);
        }
        return list;
    }

    public Good findOne(Integer id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "select * from t_good WHERE g_no = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer g_no = resultSet.getInt("g_no");
                String g_name = resultSet.getString("g_name");
                Integer g_stock = resultSet.getInt("g_stock");
                Integer g_id = resultSet.getInt("g_id");
                com.nit.dbms.pojo.Good good = new com.nit.dbms.pojo.Good();
                good.setG_id(g_id);
                good.setG_stock(g_stock);
                good.setG_name(g_name);
                good.setG_no(g_no);
                return good;
            }
        } catch (SQLException e) {
        } finally {
            JdbcUtils.close(connection, preparedStatement, resultSet);
        }
        return null;
    }

    public void save(Good good) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "INSERT INTO `t_good`( `g_name`, `g_stock`, `g_id`) VALUES ( ?, ?, ?);";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, good.getG_name());
            preparedStatement.setInt(2, good.getG_stock());
            preparedStatement.setInt(3, good.getG_id());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtils.close(connection, preparedStatement);
        }
    }

    public void delete(Integer g_no) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "DELETE FROM `t_good` WHERE `g_no` = ?;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, g_no);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtils.close(connection, preparedStatement);
        }
    }

    public void update(Good good) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "UPDATE `t_good` SET `g_name` = ?, `g_stock` = ?, `g_id` = ? WHERE `g_no` = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, good.getG_name());
            preparedStatement.setInt(2, good.getG_stock());
            preparedStatement.setInt(3, good.getG_id());
            preparedStatement.setInt(4, good.getG_no());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtils.close(connection, preparedStatement);
        }
    }

    public List<Item> findItem() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Item> list = new ArrayList<>();
        try {
            connection = JdbcUtils.getConnection();
            String sql = "select g_no , g_name from t_good";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer g_no = resultSet.getInt("g_no");
                String g_name = resultSet.getString("g_name");
                Item item = new Item(g_name, g_no + "");
                list.add(item);
            }
        } catch (SQLException e) {
        } finally {
            JdbcUtils.close(connection, preparedStatement, resultSet);
        }
        return list;
    }

    public void updateNum(Integer a_no, Integer num) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JdbcUtils.getConnection();
            String sql = "UPDATE `t_good` SET `g_stock` = `g_stock`-? WHERE `g_no` = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, num);
            preparedStatement.setInt(2, a_no);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            JdbcUtils.close(connection, preparedStatement);
        }
    }
}
