package com.demo.service;

import com.demo.pojo.Order;
import com.demo.pojo.PageResult;

import java.util.List;
import java.io.Serializable;
import java.util.Map;

public interface OrderService {

	/** 添加方法 */
	void save(Order order);

	/** 修改方法 */
	void update(Order order);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Order findOne(Serializable id);

	/** 查询全部 */
	List<Order> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Order order, List<Integer> cityIds, int page, int rows);

	List<Map<String, Object>> findCountByStartDateAndEndDateAndIds(Order order,List<Integer> ids);

	List<Map<String, Object>> findSumAmountByStartDateAndEndDateAndIds(Order order, List<Integer> cityIds);
}