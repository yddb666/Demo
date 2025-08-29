package com.demo.dao;

import com.demo.pojo.User;
import java.util.List;

public interface UserDao {

    public List<User> findAll();

    public List<User> findByPage(int page,int size);

    public int save(User user);

    public int delete(Integer id);

    public int update(User user);

    public User findById(Integer id);

    public int findCount();

    public int updateRole(int id, String role);

    public User login(String username, String password);
}
