package com.demo.service;

import com.demo.pojo.Admin;
import com.demo.pojo.City;
import com.demo.pojo.PageResult;
import com.github.pagehelper.PageInfo;

import java.util.List;
import java.io.Serializable;

public interface AdminService {

	/** 添加方法 */
	void save(Admin admin);

	/** 修改方法 */
	void update(Admin admin);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Admin findOne(Serializable id);

	/** 根据字段 */
	Admin findOne(Admin admin);

	/** 查询全部 */
	List<Admin> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Admin admin, int page, int rows);

    List<Integer> findCityIdsById(Integer id);

	void saveCityIds(Long[] ids, Integer id);
}