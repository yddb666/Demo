package com.demo.service;

import com.demo.pojo.Class;
import com.demo.pojo.PageResult;

import java.io.Serializable;
import java.util.List;
/**
 * ClassService 服务接口
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
public interface ClassService {

	/** 添加方法 */
	void save(Class class1);

	/** 修改方法 */
	void update(Class class1);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Class findOne(Serializable id);

	/** 查询全部 */
	List<Class> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Class class1, int page, int rows);

}