package com.demo.service.impl;

import com.demo.pojo.User;
import com.demo.dao.UserDao;
import com.demo.dao.impl.UserDaoImpl;
import com.demo.service.UserService;
import java.util.List;

public class UserServiceImpl implements UserService {

    private UserDao userDao = new UserDaoImpl();

    public List<User> findAll(){
        return userDao.findAll();
    }

    public List<User> findByPage(int page,int size){
        return userDao.findByPage(page,size);
    }

    public int save(User user){
        return userDao.save(user);
    }

    public int delete(Integer id){
        return userDao.delete(id);
    }

    public int update(User user){
        return userDao.update(user);
    }

    public User findById(Integer id){
        return userDao.findById(id);
    }

    public int findCount(){
        return userDao.findCount();
    }

    public int updateRole(int id, String role) {
        return userDao.updateRole( id, role);
    }

    public User login(String username, String password) {
        return userDao.login(username,password);
    }
}
