package com.hospital.service;

import com.hospital.dao.DataDao;
import com.hospital.model.User;
import javafx.scene.control.CheckBox;

import java.util.List;

/**
 * @description: 用户类
 */
public class UserService {

    private static UserService userService = new UserService();

    private UserService() {
    }

    public static UserService getInstance() {
        return userService;
    }

    //用户登录检查
    public User checkUser(String account, String password, CheckBox checkbox) {
        DataDao dataDao = DataDao.getInstance();
        User findUser = null;
        List<User> users = dataDao.getUserData();
        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            if (user.getAccount().equals(account) && user.getPassword().equals(password)
                    && user.isDoctor() == checkbox.isSelected()) {
                //查找到登录成功  跳转页面
                findUser = user;
            }
        }
        return findUser;
    }
}