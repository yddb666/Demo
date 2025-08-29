package com.lagou.service;

import com.github.pagehelper.PageInfo;
import com.lagou.pojo.Job;

import java.io.Serializable;
import java.util.List;
/**
 * JobService 服务接口
 * @date 2020-01-08 15:50:18
 * @version 1.0
 */
public interface JobService {

	/** 添加方法 */
	void save(Job job);

	/** 修改方法 */
	void update(Job job);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Job findOne(Serializable id);

	/** 查询全部 */
	List<Job> findAll();

	/** 多条件分页查询 */
	PageInfo findByPage(Job job, int page, int rows);

	List<Job> findByCompanyId(Long id);
}