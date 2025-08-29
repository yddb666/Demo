package com.meitu.service;

import com.meitu.bean.PageBean;
import com.meitu.bean.User;

import java.util.List;

public interface UserService {

	/**
	 * 查询tuser表里所以 user数据
	 * @return
	 */
	List<User> userlist();


	void register(User user);

	User findByUnameAndUpassword(User user);

	PageBean<User> findAll(PageBean<User> pagebean);

	int updateStatus(User user);

	User findById(int id);

	int update(User user);

	int updateAvatar(User user);
}
