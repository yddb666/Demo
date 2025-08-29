
package com.demo.service;

import com.demo.pojo.Advertising;

import java.util.List;


public interface AdvertisingService {
	/**
	 * 新增
	 * @param advertising
	 * @return
	 */
	public int save(Advertising advertising);

	/**
	 * 修改
	 * @param advertising
	 * @return
	 */
	public int update(Advertising advertising);

	/**
	 * 删除
	 * @param id
	 * @return
	 */
	public int delete(Integer id);

	/**
	 * 查询所有
	 * @return
	 */
	public List<Advertising> findAll();

	/**
	 * 根据id查询
	 * @param id
	 * @return
	 */
	public Advertising findById(Integer id);

}
