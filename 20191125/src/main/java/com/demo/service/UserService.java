package com.demo.service;

import com.demo.pojo.User;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-28
 */
public interface UserService {
    List<User> findByNameAndPassword(String name,String password);


    void update(User user);

    void save(User user);

    List<User> findByName(String name);
}
