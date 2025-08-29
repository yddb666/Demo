package cn.demo.dao.impl;

import cn.demo.dao.IGoodsDao;
import cn.demo.pojo.Goods;
import cn.demo.pojo.GoodsType;
import cn.demo.utils.JDBCUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-19
 */
public class GoodsDao implements IGoodsDao {
    private Connection connection = JDBCUtil.getConnection();

    public List<Goods> findAllByIdOrName(String searchId, String searchName) {
        List<Goods> goodsList = new ArrayList<>();
        StringBuffer sql = new StringBuffer("SELECT * FROM `goods` where 1=1");
        boolean searchIdStatus = searchId != null && !"".equals(searchId.trim());
        boolean searchNameStatus = searchName != null && !"".equals(searchName.trim());
        if (searchIdStatus) {
            sql.append(" and id=?");
        }
        if (searchNameStatus) {
            sql.append(searchIdStatus ? " or " : " and ");
            sql.append("name=?");
        }
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql.toString());
            if (searchIdStatus) {
                preparedStatement.setString(1, searchId);
            }
            if (searchNameStatus) {
                preparedStatement.setString(searchIdStatus ? 2 : 1, searchName);
            }
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                String id = resultSet.getString("id");
                String name = resultSet.getString("name");
                String type = resultSet.getString("type");
                Float price = resultSet.getFloat("price");
                Goods goods = new Goods(id, name, GoodsType.valueOf(type), price);
                goodsList.add(goods);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return goodsList;
    }



    public void update(Goods goods) {
        String sql = "UPDATE `goods` SET `name` = ?, `type` = ?, `price` = ? WHERE `id` = ?;";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, goods.getName());
            preparedStatement.setString(2, goods.getType().toString());
            preparedStatement.setDouble(3, goods.getPrice());
            preparedStatement.setString(4, goods.getId());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void delete(String id) {
        String sql = "DELETE FROM `goods` WHERE id = ?";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, id);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void save(Goods goods) {
        String sql = "INSERT INTO `goods`(`id`, `name`, `type`, `price`) VALUES ( ?, ?, ?, ?);";
        try {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, goods.getId());
            preparedStatement.setString(2, goods.getName());
            preparedStatement.setString(3, goods.getType().toString());
            preparedStatement.setDouble(4, goods.getPrice());
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
