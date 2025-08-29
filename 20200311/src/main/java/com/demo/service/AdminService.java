
package com.demo.service;

import com.demo.pojo.Admin;

import java.util.List;


public interface AdminService {
	/**
	 * 新增
	 * @param admin
	 * @return
	 */
	public int save(Admin admin);

	/**
	 * 修改
	 * @param admin
	 * @return
	 */
	public int update(Admin admin);

	/**
	 * 删除
	 * @param id
	 * @return
	 */
	public int delete(Integer id);

	/**
	 * 查询所有
	 * @return
	 */
	public List<Admin> findAll();

	/**
	 * 根据id查询
	 * @param id
	 * @return
	 */
	public Admin findById(Integer id);

	/**
	 * 根据name查询
	 * @param name
	 * @return
	 */
	public Admin findByName(String name);
}
