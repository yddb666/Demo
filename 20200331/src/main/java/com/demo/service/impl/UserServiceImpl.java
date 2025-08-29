package com.demo.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.List;

import com.demo.mapper.UserMapper;
import com.demo.pojo.Admin;
import com.demo.pojo.PageResult;
import com.demo.pojo.User;
import com.demo.service.UserService;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;
import java.io.Serializable;
import java.util.Arrays;
@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserMapper userMapper;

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
			Example example = new Example(User.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			userMapper.deleteByExample(example);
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
	public PageResult findByPage(User user, int page, int rows){
		try {
			PageInfo<User> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						// 创建示范对象
						Example example = new Example(User.class);
						// 创建条件对象
						Example.Criteria criteria = example.createCriteria();
						if (user.getName()!=null&&!"".equals(user.getName().trim())) {
							try {
								user.setName(new String(user.getName().getBytes("ISO8859-1"), "UTF-8"));
							} catch (UnsupportedEncodingException e) {
								e.printStackTrace();
							}
							criteria.andLike("name", "%"+user.getName()+"%");
						}
						if (user.getSex() != null) {
							criteria.andEqualTo("sex", user.getSex());
						}
						if (user.getPhone()!=null&&!"".equals(user.getPhone().trim())) {
							try {
								user.setPhone(new String(user.getPhone().getBytes("ISO8859-1"), "UTF-8"));
							} catch (UnsupportedEncodingException e) {
								e.printStackTrace();
							}
							criteria.andLike("phone", "%"+user.getPhone()+"%");
						}
						userMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

}