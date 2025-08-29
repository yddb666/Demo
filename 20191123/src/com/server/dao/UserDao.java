package com.server.dao;

import com.server.login.beans.User;

public interface UserDao {
	public User getUserByUsernameAndPassword(String username,String password);
	public User getUserByUsername(String username);
	//如果注册的信息多，一定要封装成对象传递
	public void insertUser(String username,String password);
	public void deleteID(Integer ID);
}
