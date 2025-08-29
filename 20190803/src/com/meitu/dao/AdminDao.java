package com.meitu.dao;

import com.meitu.bean.Admin;
import com.meitu.bean.AdminRole;
import com.meitu.bean.PageBean;

import java.util.List;

/**
 * CURD admin 表的
 * @author Administrator
 *
 */
public interface AdminDao {
	
	/**
	 * 根据login对象里的 用户名和密码 查询数据库 得到 tadmin和role表里的对应数据 封装为AdminRole对象.
	 * @param login
	 * @return
	 */
	AdminRole login(Admin login);

    int findCount();

	List<AdminRole> findAll(PageBean<AdminRole> pagebean);

	int updateRole(Admin admin);

	Admin findById(int aid);

	int updatePassword(Admin admin);
}
