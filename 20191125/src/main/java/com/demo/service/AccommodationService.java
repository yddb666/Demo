package com.demo.service;

import com.demo.pojo.Accommodation;
import com.demo.pojo.PageResult;

import java.io.Serializable;
import java.util.List;
/**
 * AccommodationService 服务接口
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
public interface AccommodationService {

	/** 添加方法 */
	void save(Accommodation accommodation);

	/** 修改方法 */
	void update(Accommodation accommodation);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Accommodation findOne(Serializable id);

	/** 查询全部 */
	List<Accommodation> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Accommodation accommodation, int page, int rows);

}