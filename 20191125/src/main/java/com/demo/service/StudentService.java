package com.demo.service;

import com.demo.pojo.PageResult;
import com.demo.pojo.Student;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * StudentService 服务接口
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
public interface StudentService {

	/** 添加方法 */
	void save(Student student);

	/** 修改方法 */
	void update(Student student);

	/** 根据主键id删除 */
	void delete(Serializable id);

	/** 批量删除 */
	void deleteAll(Serializable[] ids);

	/** 根据主键id查询 */
	Student findOne(Serializable id);

	/** 查询全部 */
	List<Student> findAll();

	/** 多条件分页查询 */
	PageResult findByPage(Student student, int page, int rows);

    List<Map<String, String>> findStudentList();
}