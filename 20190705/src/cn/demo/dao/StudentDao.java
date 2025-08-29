package cn.demo.dao;

import cn.demo.pojo.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-07-06
 */
public class StudentDao {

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

    public List<Student> findAllByStId(Integer searchId) {
        List<Student> studentList = new ArrayList<>();
        String sql = "SELECT * FROM `student` WHERE stId = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, searchId);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer stId = resultSet.getInt("stId");
                String stName = resultSet.getString("stName");
                String stSex = resultSet.getString("stSex");
                String stAge = resultSet.getString("stAge");
                String stTel = resultSet.getString("stTel");
                String stState = resultSet.getString("stState");
                Student student = new Student(stId, stName, stSex, stAge, stTel, stState);
                studentList.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentList;
    }

    public List<Student> findAll() {
        List<Student> studentList = new ArrayList<>();
        String sql = "SELECT * FROM `student`";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer stId = resultSet.getInt("stId");
                String stName = resultSet.getString("stName");
                String stSex = resultSet.getString("stSex");
                String stAge = resultSet.getString("stAge");
                String stTel = resultSet.getString("stTel");
                String stState = resultSet.getString("stState");
                Student student = new Student(stId, stName, stSex, stAge, stTel, stState);
                studentList.add(student);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentList;
    }

    public void update(Student student) {
        String sql = "UPDATE `student` SET `stName` = ?, `stSex` = ?, `stAge` = ?, `stTel` = ?, `stState` = ? WHERE `stId` = ?;";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, student.getStName());
            preparedStatement.setString(2, student.getStSex());
            preparedStatement.setString(3, student.getStAge());
            preparedStatement.setString(4, student.getStTel());
            preparedStatement.setString(5, student.getStState());
            preparedStatement.setInt(6, student.getStId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String id) {
        String sql = "DELETE FROM `student` WHERE stId = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void save(Student student) {
        String sql = "INSERT INTO `student`(`stName`, `stSex`, `stAge`, `stTel`, `stState`) VALUES ( ?, ?, ?, ?, ?);";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, student.getStName());
            preparedStatement.setString(2, student.getStSex());
            preparedStatement.setString(3, student.getStAge());
            preparedStatement.setString(4, student.getStTel());
            preparedStatement.setString(5, student.getStState());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
