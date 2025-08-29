package com.meitu.service.impl;

import com.meitu.bean.*;
import com.meitu.dao.AdminDao;
import com.meitu.dao.impl.AdminDaoImpl;
import com.meitu.service.AdminService;

import java.util.List;

public class AdminServiceImpl implements AdminService{

	//关联dao层对象
	private AdminDao adminDao = new AdminDaoImpl();
	
	@Override
	public AdminRole login(Admin login) {
		
		return adminDao.login(login);
	}

    @Override
    public PageBean<AdminRole> findAll(PageBean<AdminRole> pagebean) {
		int total = adminDao.findCount();
		pagebean.setTotal(total);
		List<AdminRole> datas = adminDao.findAll(pagebean);
		pagebean.setDatas(datas);
		return pagebean;
    }

    @Override
    public int updateRole(Admin admin) {
       return adminDao.updateRole(admin);
    }

	@Override
	public Admin findById(int aid) {
		return adminDao.findById(aid);
	}

	@Override
	public int updatePassword(Admin admin) {
		return adminDao.updatePassword(admin);
	}

}
