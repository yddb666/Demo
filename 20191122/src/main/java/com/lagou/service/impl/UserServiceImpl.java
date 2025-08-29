package com.lagou.service.impl;

import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lagou.mapper.DeliveryMapper;
import com.lagou.mapper.FileMapper;
import com.lagou.mapper.UserMapper;
import com.lagou.pojo.Delivery;
import com.lagou.pojo.File;
import com.lagou.pojo.User;
import com.lagou.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
/**
 * UserServiceImpl 服务接口实现类
 * @date 2020-01-12 19:24:45
 * @version 1.0
 */
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserMapper userMapper;
	@Autowired
	private FileMapper fileMapper;
	@Autowired
	private DeliveryMapper deliveryMapper;

	/** 添加方法 */
	public void save(User user){
		try {
			userMapper.insertSelective(user);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(User user){
		try {
			userMapper.updateByPrimaryKeySelective(user);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			userMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example userExample = new Example(User.class);
			// 创建条件对象
			Example.Criteria userCriteria = userExample.createCriteria();
			// 创建In条件
			userCriteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			userMapper.deleteByExample(userExample);

			// 创建示范对象
			Example fileExample = new Example(File.class);
			// 创建条件对象
			Example.Criteria fileCriteria = fileExample.createCriteria();
			// 创建In条件
			fileCriteria.andIn("uId", Arrays.asList(ids));
			// 根据示范对象删除
			fileMapper.deleteByExample(fileExample);

			// 创建示范对象
			Example deliveryExample = new Example(Delivery.class);
			// 创建条件对象
			Example.Criteria deliveryCriteria = deliveryExample.createCriteria();
			// 创建In条件
			deliveryCriteria.andIn("uId", Arrays.asList(ids));
			// 根据示范对象删除
			deliveryMapper.deleteByExample(deliveryExample);

		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public User findOne(Serializable id){
		try {
			return userMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<User> findAll(){
		try {
			return userMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageInfo findByPage(User user, int page, int rows){
		try {
			PageInfo<User> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					public void doSelect() {
						userMapper.selectAll();
					}
				});
			return pageInfo;
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	public User findOneByEmail(String email) {
		try {
			User user = new User();
			user.setEmail(email);
			return userMapper.selectOne(user);
		} catch (Exception ex) {
			throw new RuntimeException(ex);
		}
	}

}