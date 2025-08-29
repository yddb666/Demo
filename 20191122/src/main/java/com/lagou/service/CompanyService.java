package com.lagou.service;

import com.github.pagehelper.PageInfo;
import com.lagou.pojo.Company;

import java.io.Serializable;
import java.util.List;

/**
 * CompanyService 服务接口
 * @date 2020-01-09 19:52:28
 * @version 1.0
 */
public interface CompanyService {

	/** 添加方法 */
	void save(Company company);

	/** 修改方法 */
	void update(Company company);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Company findOne(Serializable id);

	/** 查询全部 */
	List<Company> findAll();

	/** 多条件分页查询 */
	PageInfo findByPage(Company company, int page, int rows);

	Company findOneByEmail(String email);
}