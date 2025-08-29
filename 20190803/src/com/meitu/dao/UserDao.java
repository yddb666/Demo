package com.meitu.dao;

import com.meitu.bean.PageBean;
import com.meitu.bean.User;

import java.util.List;

public interface UserDao {

	/**
	 * 查询tuser表里的所有数据 封装为 对象集合返回.
	 * @return
	 */
	List<User> userlist();

	int findCount();

	List<User> findAll(PageBean<User> pagebean);

	void register(User user);

    User findByUnameAndUpassword(User user);


	int updateStatus(User user);

    User findById(int id);

	int update(User user);

	int updateAvatar(User user);
}
