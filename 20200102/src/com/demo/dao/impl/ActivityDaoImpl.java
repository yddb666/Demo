package com.demo.dao.impl;

import com.demo.pojo.Activity;
import com.demo.dao.ActivityDao;
import com.demo.pojo.User;
import com.demo.utils.JDBCUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class ActivityDaoImpl implements ActivityDao {

    public List<Activity> findAll() {
        List<Activity> activityList = new ArrayList<Activity>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `activity`";
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Activity oActivity = new Activity();
                Integer oid = resultSet.getObject("id", Integer.class);
                oActivity.setId(oid);
                String otitle = resultSet.getObject("title", String.class);
                oActivity.setTitle(otitle);
                String ocontent = resultSet.getObject("content", String.class);
                oActivity.setContent(ocontent);
                String odate = resultSet.getObject("date", String.class);
                oActivity.setDate(odate);
                Integer onum = resultSet.getObject("num", Integer.class);
                oActivity.setNum(onum);
                Integer ototal = resultSet.getObject("total", Integer.class);
                oActivity.setTotal(ototal);

                activityList.add(oActivity);
            }
            return activityList;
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

    public List<Activity> findByPage(String data1, String data2, int page, int size) {
        List<Activity> activityList = new ArrayList<Activity>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `activity` where 1=1 ";
            if (data1 != null && !data1.trim().equals("")) {
                sql = sql + " AND date >= '" + data1 +"'";
            }
            if (data2 != null && !data2.trim().equals("")) {
                sql = sql + " AND date <= '" + data2 +"'";
            }
            sql = sql + " LIMIT " + ((page - 1) * size) + " , " + size;
            preparedStatement = connection.prepareStatement(sql);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Activity oActivity = new Activity();
                Integer oid = resultSet.getObject("id", Integer.class);
                oActivity.setId(oid);
                String otitle = resultSet.getObject("title", String.class);
                oActivity.setTitle(otitle);
                String ocontent = resultSet.getObject("content", String.class);
                oActivity.setContent(ocontent);
                String odate = resultSet.getObject("date", String.class);
                oActivity.setDate(odate);
                Integer onum = resultSet.getObject("num", Integer.class);
                oActivity.setNum(onum);
                Integer ototal = resultSet.getObject("total", Integer.class);
                oActivity.setTotal(ototal);

                activityList.add(oActivity);
            }
            return activityList;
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

    public int save(Activity activity) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "INSERT INTO `activity`("
                    + "`id` ,"
                    + "`title` ,"
                    + "`content` ,"
                    + "`date` ,"
                    + "`num` ,"
                    + "`total` "

                    + ") VALUES ("
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? ,"
                    + " ? "

                    + ");";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1, activity.getId());
            preparedStatement.setObject(2, activity.getTitle());
            preparedStatement.setObject(3, activity.getContent());
            preparedStatement.setObject(4, activity.getDate());
            preparedStatement.setObject(5, activity.getNum());
            preparedStatement.setObject(6, activity.getTotal());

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
            String sql = "DELETE FROM `activity` WHERE `id` = ?;";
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


    public int update(Activity activity) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "UPDATE `activity` SET "
                    + "`id` = ?,"
                    + "`title` = ?,"
                    + "`content` = ?,"
                    + "`date` = ?,"
                    + "`num` = ?,"
                    + "`total` = ?"

                    + " WHERE `id` = ?;";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(6 + 1, activity.getId());
            preparedStatement.setObject(1, activity.getId());
            preparedStatement.setObject(2, activity.getTitle());
            preparedStatement.setObject(3, activity.getContent());
            preparedStatement.setObject(4, activity.getDate());
            preparedStatement.setObject(5, activity.getNum());
            preparedStatement.setObject(6, activity.getTotal());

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

    public Activity findById(Integer id) {
        List<Activity> activityList = new ArrayList<Activity>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `activity` WHERE id = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Activity oActivity = new Activity();
                Integer oid = resultSet.getObject("id", Integer.class);
                oActivity.setId(oid);
                String otitle = resultSet.getObject("title", String.class);
                oActivity.setTitle(otitle);
                String ocontent = resultSet.getObject("content", String.class);
                oActivity.setContent(ocontent);
                String odate = resultSet.getObject("date", String.class);
                oActivity.setDate(odate);
                Integer onum = resultSet.getObject("num", Integer.class);
                oActivity.setNum(onum);
                Integer ototal = resultSet.getObject("total", Integer.class);
                oActivity.setTotal(ototal);

                activityList.add(oActivity);
            }
            return activityList.get(0);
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

    public int findCount(String data1, String data2) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT count(1) AS count FROM activity where 1=1 ";
            if (data1 != null && !data1.trim().equals("")) {
                sql = sql + " AND date >= '" + data1 +"'";
            }
            if (data2 != null && !data2.trim().equals("")) {
                sql = sql + " AND date <= '" + data2 +"'";
            }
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

    public int apply(int aid, int uid) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "INSERT INTO `a_u`("
                    + "`aid` ,"
                    + "`uid` "
                    + ") VALUES ("
                    + " ? ,"
                    + " ? "
                    + ");";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1, aid);
            preparedStatement.setObject(2, uid);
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

    @Override
    public List<Integer> findApplyByUserId(Integer id) {
        List<Integer> ids = new ArrayList<Integer>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT aid FROM `a_u` where uid = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Integer aid = resultSet.getObject("aid", Integer.class);
                ids.add(aid);
            }
            return ids;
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

    public List<User> findApplyUser(int aid) {
        List<User> userList = new ArrayList<User>();
        Connection connection = null;
        PreparedStatement preparedStatement = null;
        ResultSet resultSet = null;
        try {
            connection = JDBCUtil.getConnection();
            String sql = "SELECT * FROM `user` u , `a_u` au where au.uid = u.id and au.aid = ?";
            preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setObject(1,aid);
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
}
