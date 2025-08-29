package com.demo.dao.impl;

import com.demo.dao.UserDao;
import com.demo.pojo.User;
import com.demo.utils.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class UserDaoImpl implements UserDao {

    public List<User> findAll() {
        List<User> userList = new ArrayList<User>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `user`";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User oUser = new User();
                Integer oid = resultSet.getObject("id", Integer.class);
                oUser.setId(oid);
                String ousername = resultSet.getObject("username", String.class);
                oUser.setUsername(ousername);
                String opassword = resultSet.getObject("password", String.class);
                oUser.setPassword(opassword);
                String orole = resultSet.getObject("role", String.class);
                oUser.setRole(orole);
                Integer osex = resultSet.getObject("sex", Integer.class);
                oUser.setSex(osex);
                String ophone = resultSet.getObject("phone", String.class);
                oUser.setPhone(ophone);
                String oemail = resultSet.getObject("email", String.class);
                oUser.setEmail(oemail);
                String obirthday = resultSet.getObject("birthday", String.class);
                oUser.setBirthday(obirthday);

                userList.add(oUser);
            }
            return userList;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement, resultSet);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public List<User> findByPage(int page, int size) {
        List<User> userList = new ArrayList<User>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `user` LIMIT " + (page - 1) * size + " , " + size;
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User oUser = new User();
                Integer oid = resultSet.getObject("id", Integer.class);
                oUser.setId(oid);
                String ousername = resultSet.getObject("username", String.class);
                oUser.setUsername(ousername);
                String opassword = resultSet.getObject("password", String.class);
                oUser.setPassword(opassword);
                String orole = resultSet.getObject("role", String.class);
                oUser.setRole(orole);
                Integer osex = resultSet.getObject("sex", Integer.class);
                oUser.setSex(osex);
                String ophone = resultSet.getObject("phone", String.class);
                oUser.setPhone(ophone);
                String oemail = resultSet.getObject("email", String.class);
                oUser.setEmail(oemail);
                String obirthday = resultSet.getObject("birthday", String.class);
                oUser.setBirthday(obirthday);

                userList.add(oUser);
            }
            return userList;
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement, resultSet);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public int save(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "INSERT INTO `user`("
                    + "`id` ,"
                    + "`username` ,"
                    + "`password` ,"
                    + "`role` ,"
                    + "`sex` ,"
                    + "`phone` ,"
                    + "`email` ,"
                    + "`birthday` "

                    + ") VALUES ("
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? "

                    + ");";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1, user.getId());
            preparedStatement.setObject(2, user.getUsername());
            preparedStatement.setObject(3, user.getPassword());
            preparedStatement.setObject(4, user.getRole());
            preparedStatement.setObject(5, user.getSex());
            preparedStatement.setObject(6, user.getPhone());
            preparedStatement.setObject(7, user.getEmail());
            preparedStatement.setObject(8, user.getBirthday());

            return preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    public int delete(Integer id) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "DELETE FROM `user` WHERE `id` = ?;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            return preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }


    public int update(User user) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "UPDATE `user` SET "
                    + "`id` = ?,"
                    + "`username` = ?,"
                    + "`password` = ?,"
                    + "`sex` = ?,"
                    + "`phone` = ?,"
                    + "`email` = ?,"
                    + "`birthday` = ?"
                    + " WHERE `id` = ?;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(7 + 1, user.getId());
            preparedStatement.setObject(1, user.getId());
            preparedStatement.setObject(2, user.getUsername());
            preparedStatement.setObject(3, user.getPassword());
            preparedStatement.setObject(4, user.getSex());
            preparedStatement.setObject(5, user.getPhone());
            preparedStatement.setObject(6, user.getEmail());
            preparedStatement.setObject(7, user.getBirthday());

            return preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    public User findById(Integer id) {
        List<User> userList = new ArrayList<User>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `user` WHERE id = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User oUser = new User();
                Integer oid = resultSet.getObject("id", Integer.class);
                oUser.setId(oid);
                String ousername = resultSet.getObject("username", String.class);
                oUser.setUsername(ousername);
                String opassword = resultSet.getObject("password", String.class);
                oUser.setPassword(opassword);
                String orole = resultSet.getObject("role", String.class);
                oUser.setRole(orole);
                Integer osex = resultSet.getObject("sex", Integer.class);
                oUser.setSex(osex);
                String ophone = resultSet.getObject("phone", String.class);
                oUser.setPhone(ophone);
                String oemail = resultSet.getObject("email", String.class);
                oUser.setEmail(oemail);
                String obirthday = resultSet.getObject("birthday", String.class);
                oUser.setBirthday(obirthday);

                userList.add(oUser);
            }
            return userList.get(0);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement, resultSet);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    public int findCount() {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT count(1) AS count FROM user";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return resultSet.getInt("count");
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement, resultSet);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    public int updateRole(int id, String role) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "UPDATE `user` SET "
                    + "`role` = ?"
                    + " WHERE `id` = ?;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1, role);
            preparedStatement.setObject(2, id);

            return preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    public User login(String username, String password) {
        List<User> userList = new ArrayList<User>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `user` WHERE username = ? AND password = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1, username);
            preparedStatement.setObject(2, password);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                User oUser = new User();
                Integer oid = resultSet.getObject("id", Integer.class);
                oUser.setId(oid);
                String ousername = resultSet.getObject("username", String.class);
                oUser.setUsername(ousername);
                String opassword = resultSet.getObject("password", String.class);
                oUser.setPassword(opassword);
                String orole = resultSet.getObject("role", String.class);
                oUser.setRole(orole);
                Integer osex = resultSet.getObject("sex", Integer.class);
                oUser.setSex(osex);
                String ophone = resultSet.getObject("phone", String.class);
                oUser.setPhone(ophone);
                String oemail = resultSet.getObject("email", String.class);
                oUser.setEmail(oemail);
                String obirthday = resultSet.getObject("birthday", String.class);
                oUser.setBirthday(obirthday);
                userList.add(oUser);
            }
            return userList.get(0);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                JDBCUtil.close(connection, preparedStatement, resultSet);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }
}
