package com.demo.service.impl;

import com.demo.dao.AdminDao;
import com.demo.pojo.Admin;
import com.demo.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
/* @Transactional */
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminDao adminDao;

	@Override
	public List<Admin> findAll() {
		return adminDao.findAll();
	}

	@Override
	public int delete(Integer id) {
		return adminDao.delete(id);
	}

	@Override
	public int save(Admin add) {
		return adminDao.save(add);
	}

	@Override
	public Admin findById(Integer id) {
		return adminDao.findById(id);
	}

	@Override
	public int update(Admin admin) {
		return adminDao.update(admin);
	}

	@Override
	public Admin findByName(String name) {
		return adminDao.findByName(name);
	}

}
