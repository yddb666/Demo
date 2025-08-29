package com.lagou.controller;

import com.lagou.pojo.Company;
import com.lagou.pojo.Result;
import com.lagou.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * CompanyController 控制器类
 * @date 2020-01-09 19:52:33
 * @version 1.0
 */
@RestController
@RequestMapping("/company")
public class CompanyController {

	@Autowired
	private CompanyService companyService;

	@Autowired
	private HttpSession session;

	/** 查询全部方法 */
	@GetMapping("/findAll")
	public List<Company> findAll() {
		return companyService.findAll();
	}

	/** 多条件分页查询方法 */
	@GetMapping("/findByPage")
	public Result findByPage(Company company, @RequestParam(defaultValue = "1", required = false) Integer page, @RequestParam(defaultValue = "5", required = false) Integer rows) {
		try {
			return new Result(true, "查询成功", companyService.findByPage(company, page, rows));
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new Result(false, "查询失败");
	}

	/** 根据主键id查询方法 */
	@GetMapping("/findOne")
	public Company findOne(Long id) {
		try {
			return companyService.findOne(id);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 添加方法 */
	@PostMapping("/save")
	public Result save(@RequestBody Company company) {
		try {
			if (companyService.findOneByEmail(company.getEmail()) == null) {
				companyService.save(company);
				return new Result(true, "新增成功");
			}
			return new Result(false, "邮箱已存在");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new Result(false, "新增失败");
	}

	/** 修改方法 */
	@PostMapping("/update")
	public Result update(@RequestBody Company company) {
		try {
			companyService.update(company);
			return new Result(true, "保存成功");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new Result(false, "保存失败");
	}


	@PostMapping("/updateInfo")
	public Result updateInfo(@RequestBody Company company) {
		try {
			companyService.update(company);
			Map<String, Object> login = new HashMap<String,Object>();
			login.put("user", company);
			login.put("type", "1");
			session.setAttribute("login", login);
			return new Result(true,"保存成功");
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return new Result(false,"保存失败");
	}

	@PostMapping("/updatePwd")
	public Result updatePwd(@RequestBody Map<String,String> map) {
		try {
			String id = map.get("id");
			String oldPwd = map.get("oldPwd");
			String newPwd = map.get("newPwd");
			Company company = companyService.findOne(Long.parseLong(id));
			if (!oldPwd.equals(company.getPassword())){
				return new Result(false,"旧密码错误");
			}
			company.setPassword(newPwd);
			companyService.update(company);
			return new Result(true,"修改成功");
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return new Result(false,"修改失败");
	}

	/** 删除方法 */
	@GetMapping("/delete")
	public Result delete(Long[] ids) {
		try {
			companyService.deleteAll(ids);
			return new Result(true, "删除成功");
		} catch (Exception ex) {
			ex.printStackTrace();
		}
		return new Result(false, "删除失败");
	}

}
