package com.lagou.service;

import com.github.pagehelper.PageInfo;
import com.lagou.pojo.Delivery;

import java.io.Serializable;
import java.util.List;
/**
 * DeliveryService 服务接口
 * @date 2020-01-29 15:47:35
 * @version 1.0
 */
public interface DeliveryService {

	/** 添加方法 */
	void save(Delivery delivery);

	/** 修改方法 */
	void update(Delivery delivery);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Delivery findOne(Serializable id);

	Delivery findOne(Delivery delivery);

	/** 查询全部 */
	List<Delivery> findAll();

	/** 多条件分页查询 */
	PageInfo findByPage(Delivery delivery, int page, int rows);

	void updateStatus(Long[] ids, Integer status);
}