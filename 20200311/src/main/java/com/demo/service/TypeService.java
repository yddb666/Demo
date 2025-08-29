
package com.demo.service;

import com.demo.pojo.Type;

import java.util.List;


public interface TypeService {
	/**
	 * 新增
	 * @param type
	 * @return
	 */
	public int save(Type type);

	/**
	 * 修改
	 * @param type
	 * @return
	 */
	public int update(Type type);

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
	public List<Type> findAll();

	/**
	 * 根据id查询
	 * @param id
	 * @return
	 */
	public Type findById(Integer id);

	/**
	 * 根据name查询
	 * @param name
	 * @return
	 */
	public Type findByName(String name);
}
