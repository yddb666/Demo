package com.demo.service;

import com.demo.pojo.City;
import com.demo.pojo.PageResult;

import java.util.List;
import java.io.Serializable;

public interface CityService {

	/** 添加方法 */
	void save(City city);

	/** 修改方法 */
	void update(City city);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	City findOne(Serializable id);

	/** 查询全部 */
	List<City> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(City city, int page, int rows);

	List<City> findByAId(Integer id);

}