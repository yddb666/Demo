package com.meitu.service;

import com.meitu.bean.*;

public interface AdminService {
	
	/**
	 * 根据 前台页面 传递来的login对象里的 用户名和密码 去到mysql匹配. 查询出 tadmin和role表里对应的数据
	 * 封装为AdminRole对象
	 * @param login
	 * @return
	 */
	AdminRole login(Admin login);

	PageBean<AdminRole> findAll(PageBean<AdminRole> pagebean);

	int updateRole(Admin admin);

	Admin findById(int aid);

	int updatePassword(Admin admin);
}
