package cn.demo.service;

import cn.demo.dao.UserDao;
import cn.demo.pojo.User;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-07-05
 */
public class UserService {
    private UserDao userDao = new UserDao();

    public List<User> findByUsernameAndPassword(String username, String password) {
        return userDao.findByUsernameAndPassword(username,password);
    }
}
