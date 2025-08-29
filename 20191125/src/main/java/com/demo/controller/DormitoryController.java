package com.demo.controller;

import com.demo.pojo.Dormitory;
import com.demo.pojo.PageResult;
import com.demo.service.DormitoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * DormitoryController 控制器类
 * @date 2019-11-25 16:36:35
 * @version 1.0
 */
@RestController
@RequestMapping("/dormitory")
public class DormitoryController {
	@Autowired
	private DormitoryService dormitoryService;

	/** 查询全部方法 */
	@GetMapping("/findAll")
	public List<Dormitory> findAll() {
		return dormitoryService.findAll();
	}

	/** 多条件分页查询方法 */
	@PostMapping("/findByPage")
	public PageResult findByPage(@RequestBody Dormitory dormitory,
								 Integer page, @RequestParam(defaultValue = "10") Integer rows) {
		try {
			return dormitoryService.findByPage(dormitory, page, rows);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 根据主键id查询方法 */
	@GetMapping("/findOne")
	public Dormitory findOne(Long id) {
		try {
			return dormitoryService.findOne(id);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 添加方法 */
	@PostMapping("/save")
	public boolean save(@RequestBody Dormitory dormitory) {
		try {
			dormitoryService.save(dormitory);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	/** 修改方法 */
	@PostMapping("/update")
	public boolean update(@RequestBody Dormitory dormitory) {
		try {
			dormitoryService.update(dormitory);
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
			dormitoryService.deleteAll(ids);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	@GetMapping("/findDormitoryList")
	public List<Map<String,String>> findDormitoryList() {
		try {
			return dormitoryService.findDormitoryList();
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}
}
