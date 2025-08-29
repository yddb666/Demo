package com.demo.controller;

import com.demo.pojo.PageResult;
import com.demo.pojo.Student;
import com.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * StudentController 控制器类
 * @date 2019-11-25 16:36:35
 * @version 1.0
 */
@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

	/** 查询全部方法 */
	@GetMapping("/findAll")
	public List<Student> findAll() {
		return studentService.findAll();
	}

	/** 多条件分页查询方法 */
	@PostMapping("/findByPage")
	public PageResult findByPage(@RequestBody Student student, Integer page, @RequestParam(defaultValue = "10") Integer rows) {
		try {
			return studentService.findByPage(student, page, rows);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 根据主键id查询方法 */
	@GetMapping("/findOne")
	public Student findOne(Long id) {
		try {
			return studentService.findOne(id);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 添加方法 */
	@PostMapping("/save")
	public boolean save(@RequestBody Student student) {
		try {
			studentService.save(student);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	/** 修改方法 */
	@PostMapping("/update")
	public boolean update(@RequestBody Student student) {
		try {
			studentService.update(student);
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
			studentService.deleteAll(ids);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	@GetMapping("/findStudentList")
	public List<Map<String,String>> findStudentList() {
		try {
			return studentService.findStudentList();
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}
}
