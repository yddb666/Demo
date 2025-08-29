package com.lagou.service;

import com.github.pagehelper.PageInfo;
import com.lagou.pojo.Information;

import java.io.Serializable;
import java.util.List;
/**
 * InformationService 服务接口
 * @date 2020-02-14 19:21:31
 * @version 1.0
 */
public interface InformationService {

	/** 添加方法 */
	void save(Information information);

	/** 修改方法 */
	void update(Information information);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Information findOne(Serializable id);

	/** 查询全部 */
	List<Information> findAll();

	/** 多条件分页查询 */
	PageInfo findByPage(Information information, int page, int rows);

}