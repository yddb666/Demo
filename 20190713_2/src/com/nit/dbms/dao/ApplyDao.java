package com.nit.dbms.dao;

import com.nit.dbms.pojo.Apply;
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
public class ApplyDao {
    private Connection connection = JdbcUtils.getConnection();

    public List<Apply> findAll() {
        List<Apply> list = new ArrayList<>();
        try {
            String sql = "select * from t_apply";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer a_no = resultSet.getInt("a_no");
                Integer g_no = resultSet.getInt("g_no");
                Integer w_no = resultSet.getInt("w_no");
                Integer m_no = resultSet.getInt("m_no");
                Integer a_number = resultSet.getInt("a_number");
                String a_a = resultSet.getString("a_a");
                Apply apply = new Apply();
                apply.setA_no(a_no);
                apply.setG_no(g_no);
                apply.setW_no(w_no);
                apply.setM_no(m_no);
                apply.setA_number(a_number);
                apply.setA_a(a_a);
                list.add(apply);
            }
        } catch (SQLException e) {
        }
        return list;
    }

    public Apply findOne(Integer id) {
        try {
            String sql = "select * from t_apply WHERE a_no = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer a_no = resultSet.getInt("a_no");
                Integer g_no = resultSet.getInt("g_no");
                Integer w_no = resultSet.getInt("w_no");
                Integer m_no = resultSet.getInt("m_no");
                Integer a_number = resultSet.getInt("a_number");
                String a_a = resultSet.getString("a_a");
                Apply apply = new Apply();
                apply.setA_no(a_no);
                apply.setG_no(g_no);
                apply.setW_no(w_no);
                apply.setM_no(m_no);
                apply.setA_number(a_number);
                apply.setA_a(a_a);
                return apply;
            }
        } catch (SQLException e) {
        }
        return null;
    }

    public void save(Apply apply) {
        try {
            String sql = "INSERT INTO  `t_apply`( `g_no`, `w_no`, `m_no`, `a_number`, `a_a`) VALUES (?, ?, ?, ?, ?);";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, apply.getG_no());
            preparedStatement.setInt(2, apply.getW_no());
            preparedStatement.setInt(3, apply.getM_no());
            preparedStatement.setInt(4, apply.getA_number());
            preparedStatement.setString(5, apply.getA_a());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(Integer a_no) {
        try {
            String sql = "DELETE FROM `t_apply` WHERE `a_no` = ?;";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, a_no);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void update(Apply apply) {
        try {
            String sql = "UPDATE `t_apply` SET `g_no` = ?, `w_no` = ?, `m_no` = ?, `a_number` = ?, `a_a` = ? WHERE `a_no` = ?";
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, apply.getG_no());
            preparedStatement.setInt(2, apply.getW_no());
            preparedStatement.setInt(3, apply.getM_no());
            preparedStatement.setInt(4, apply.getA_number());
            preparedStatement.setString(5, apply.getA_a());
            preparedStatement.setInt(6, apply.getA_no());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

}
