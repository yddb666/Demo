package com.demo.service;

import com.demo.pojo.Bicycle;
import com.demo.pojo.PageResult;

import java.util.List;
import java.io.Serializable;

public interface BicycleService {

	/** 添加方法 */
	void save(Bicycle bicycle);

	/** 修改方法 */
	void update(Bicycle bicycle);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Bicycle findOne(Serializable id);

	/** 查询全部 */
	List<Bicycle> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Bicycle bicycle, List<Integer> cityIds, int page, int rows);

}