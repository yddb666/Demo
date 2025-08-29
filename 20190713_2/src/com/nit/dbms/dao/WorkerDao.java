package com.nit.dbms.dao;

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
public class WorkerDao {


    public List<Item> findItem() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        List<Item> list = new ArrayList<>();
        try {
            connection = JdbcUtils.getConnection();
            String sql = "select w_no , w_name from t_worker";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Integer g_no = resultSet.getInt("w_no");
                String g_name = resultSet.getString("w_name");
                Item item = new Item(g_name, g_no + "");
                list.add(item);
            }
        } catch (SQLException e) {
        } finally {
            JdbcUtils.close(connection, preparedStatement, resultSet);
        }
        return list;
    }
}
