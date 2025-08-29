package cn.demo.utils;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class JDBCUtil {
    private static final String URL = "jdbc:mysql://localhost:3306/demo?characterEncoding=utf8";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "123456";

    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.jdbc.Driver");
            return DriverManager.getConnection(URL, USERNAME, PASSWORD);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("获取数据库连接失败!");
        }
    }
}
