package com.demo.controller;

import com.demo.pojo.Class;
import com.demo.pojo.PageResult;
import com.demo.service.ClassService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * ClassController 控制器类
 * @date 2019-11-25 16:36:35
 * @version 1.0
 */
@RestController
@RequestMapping("/class")
public class ClassController {
	@Autowired
	private ClassService classService;

	/** 查询全部方法 */
	@GetMapping("/findAll")
	public List<Class> findAll() {
		return classService.findAll();
	}

	/** 多条件分页查询方法 */
	@PostMapping("/findByPage")
	public PageResult findByPage(@RequestBody Class class1,
								 Integer page, @RequestParam(defaultValue = "10") Integer rows) {
		try {
			return classService.findByPage(class1, page, rows);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 根据主键id查询方法 */
	@GetMapping("/findOne")
	public Class findOne(Long id) {
		try {
			return classService.findOne(id);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 添加方法 */
	@PostMapping("/save")
	public boolean save(@RequestBody Class class1) {
		try {
			classService.save(class1);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	/** 修改方法 */
	@PostMapping("/update")
	public boolean update(@RequestBody Class class1) {
		try {
			classService.update(class1);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	/** 删除方法 */
	@GetMapping("/delete")
	public boolean delete(Long[] ids) {
		try {
			classService.deleteAll(ids);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

}
