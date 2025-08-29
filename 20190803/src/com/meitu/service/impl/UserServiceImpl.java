package com.meitu.service.impl;

import com.langsin.meitu.utils.BcryptUtil;
import com.meitu.bean.PageBean;
import com.meitu.bean.User;
import com.meitu.dao.UserDao;
import com.meitu.dao.impl.UserDaoImpl;
import com.meitu.service.UserService;

import java.util.List;

public class UserServiceImpl implements UserService{
	
	private UserDao userDao = new UserDaoImpl();
	
	@Override
	public List<User> userlist() {
		
		return userDao.userlist();
	}

	@Override
	public PageBean<User> findAll(PageBean<User> pagebean) {
		int total = userDao.findCount();
		pagebean.setTotal(total);
		List<User> datas = userDao.findAll(pagebean);
		pagebean.setDatas(datas);
		return pagebean;
	}

	@Override
	public int updateStatus(User user) {
		return userDao.updateStatus(user);
	}

    @Override
    public User findById(int id) {
        return userDao.findById(id);
    }

    @Override
    public int update(User user) {
        return  userDao.update(user);
    }

    @Override
    public int updateAvatar(User user) {
		return userDao.updateAvatar(user);
    }

    @Override
	public void register(User user) {
		//加密密码. 
		user.setUpassword(BcryptUtil.getBcryptPSW(user.getUpassword()));
		//dao
		userDao.register(user);
	}

    @Override
    public User findByUnameAndUpassword(User user) {
        return userDao.findByUnameAndUpassword(user);
    }

}
