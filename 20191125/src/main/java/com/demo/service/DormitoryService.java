package com.demo.service;

import com.demo.pojo.Dormitory;
import com.demo.pojo.PageResult;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * DormitoryService 服务接口
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
public interface DormitoryService {

	/** 添加方法 */
	void save(Dormitory dormitory);

	/** 修改方法 */
	void update(Dormitory dormitory);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Dormitory findOne(Serializable id);

	/** 查询全部 */
	List<Dormitory> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Dormitory dormitory, int page, int rows);

    List<Map<String, String>> findDormitoryList();
}