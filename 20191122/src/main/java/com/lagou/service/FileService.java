package com.lagou.service;

import com.github.pagehelper.PageInfo;
import com.lagou.pojo.File;

import java.io.Serializable;
import java.util.List;
/**
 * FileService 服务接口
 * @date 2020-01-15 17:04:53
 * @version 1.0
 */
public interface FileService {

	/** 添加方法 */
	void save(File file);

	/** 修改方法 */
	void update(File file);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	File findOne(Serializable id);

	/** 查询全部 */
	List<File> findAll(Integer type,Long uId);

	/** 多条件分页查询 */
	PageInfo<File> findByPage(File file, int page, int rows);

}