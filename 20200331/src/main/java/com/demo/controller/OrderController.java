package com.demo.controller;

import java.util.List;
import java.util.Map;

import com.demo.pojo.Order;
import com.demo.pojo.PageResult;
import com.demo.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/order")
public class OrderController {
@Autowired
	private OrderService orderService;
	@Autowired
	private HttpSession session;
	/** 查询全部方法 */
	@GetMapping("/findAll")
	public List<Order> findAll() {
		return orderService.findAll();
	}

	/** 多条件分页查询方法 */
	@GetMapping("/findByPage")
	public PageResult findByPage(Order order,
								 @RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "5") Integer rows) {
		try {
			Map<String,Object> login = (Map<String, Object>) session.getAttribute("login");
			List<Integer> cityIds = (List<Integer>) login.get("cityIds");
			return orderService.findByPage(order,cityIds, page, rows);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 根据主键id查询方法 */
	@GetMapping("/findOne")
	public Order findOne(Long id) {
		try {
			return orderService.findOne(id);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	/** 添加方法 */
	@PostMapping("/save")
	public boolean save(@RequestBody Order order) {
		try {
			orderService.save(order);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	/** 修改方法 */
	@PostMapping("/update")
	public boolean update(@RequestBody Order order) {
		try {
			orderService.update(order);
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
			orderService.deleteAll(ids);
			return true;
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return false;
	}

	@GetMapping("/findCountByStartDateAndEndDateAndIds")
	public List<Map<String, Object>> findCountByStartDateAndEndDateAndIds(Order order) {
		try {
			Map<String,Object> login = (Map<String, Object>) session.getAttribute("login");
			List<Integer> cityIds = (List<Integer>) login.get("cityIds");
			return orderService.findCountByStartDateAndEndDateAndIds(order,cityIds);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

	@GetMapping("/findSumAmountByStartDateAndEndDateAndIds")
	public List<Map<String, Object>> findSumAmountByStartDateAndEndDateAndIds(Order order) {
		try {
			Map<String,Object> login = (Map<String, Object>) session.getAttribute("login");
			List<Integer> cityIds = (List<Integer>) login.get("cityIds");
			return orderService.findSumAmountByStartDateAndEndDateAndIds(order,cityIds);
		}catch (Exception ex){
			ex.printStackTrace();
		}
		return null;
	}

}
