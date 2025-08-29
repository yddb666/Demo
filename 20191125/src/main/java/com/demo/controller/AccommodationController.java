package com.demo.controller;

import com.demo.pojo.Accommodation;
import com.demo.pojo.PageResult;
import com.demo.service.AccommodationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
/**
 * AccommodationController 控制器类
 * @date 2019-11-25 16:36:35
 * @version 1.0
 */
@RestController
@RequestMapping("/accommodation")
public class AccommodationController {
	@Autowired
	private AccommodationService accommodationService;

	/** 查询全部方法 */
	@GetMapping("/findAll")
	public List<Accommodation> findAll() {
		return accommodationService.findAll();
	}

	/** 多条件分页查询方法 */
	@PostMapping("/findByPage")
	public PageResult findByPage(@RequestBody Accommodation accommodation,
								 Integer page, @RequestParam(defaultValue = "10") Integer rows) {
		try {
			return accommodationService.findByPage(accommodation, page, rows);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 根据主键id查询方法 */
	@GetMapping("/findOne")
	public Accommodation findOne(Long id) {
		try {
			return accommodationService.findOne(id);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 添加方法 */
	@PostMapping("/save")
	public boolean save(@RequestBody Accommodation accommodation) {
		try {
			accommodationService.save(accommodation);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	/** 修改方法 */
	@PostMapping("/update")
	public boolean update(@RequestBody Accommodation accommodation) {
		try {
			accommodationService.update(accommodation);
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
			accommodationService.deleteAll(ids);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

}
