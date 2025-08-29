package com.demo.dao;

import java.util.List;

import com.demo.pojo.User;
import org.apache.ibatis.annotations.Param;


public interface UserDao {

	/**
	 * 新增
	 * @param user
	 * @return
	 */
	public int save(User user);

	/**
	 * 修改
	 * @param user
	 * @return
	 */
	public int update(User user);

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
	public List<User> findAll();

	/**
	 * 根据id查询
	 * @param id
	 * @return
	 */
	public User findById(Integer id);

	/**
	 * 根据name查询
	 * @param name
	 * @return
	 */
	public User findByName(String name);
}
