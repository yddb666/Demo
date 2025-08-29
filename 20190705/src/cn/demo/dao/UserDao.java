package cn.demo.dao;

import cn.demo.pojo.User;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-07-05
 */
public class UserDao {
    private static final String URL = "jdbc:mysql://127.0.0.1:3306/demo?characterEncoding=utf8";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";
    private Connection connection = getConnection();

    private Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("获取数据库连接失败!");
        }
    }

    public List<User> findByUsernameAndPassword(String username, String password) {
        List<User> userList = new ArrayList<>();
        String sql = "SELECT * FROM `user` WHERE username = ? AND  password = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, username);
            preparedStatement.setString(2, password);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer oldId = resultSet.getInt("id");
                String oldUsername = resultSet.getString("username");
                String oldPassword = resultSet.getString("password");
                User user = new User(oldId, oldUsername, oldPassword);
                userList.add(user);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return userList;
    }
}
