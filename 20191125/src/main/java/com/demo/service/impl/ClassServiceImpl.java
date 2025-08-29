package com.demo.service.impl;

import com.demo.mapper.ClassMapper;
import com.demo.pojo.Class;
import com.demo.pojo.PageResult;
import com.demo.service.ClassService;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
/**
 * ClassServiceImpl 服务接口实现类
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
@Service
public class ClassServiceImpl implements ClassService {

	@Autowired
	private ClassMapper classMapper;

	/** 添加方法 */
	public void save(Class class1){
		try {
			classMapper.insertSelective(class1);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Class class1){
		try {
			classMapper.updateByPrimaryKeySelective(class1);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			classMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Class.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			classMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Class findOne(Serializable id){
		try {
			return classMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<Class> findAll(){
		try {
			return classMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(Class class1, int page, int rows){
		try {
			Example example = new Example(Class.class);
			Example.Criteria criteria = example.createCriteria();
			if (!StringUtils.isEmpty(class1.getName())) {
				criteria.andEqualTo("name", class1.getName());
			}
			if (!StringUtils.isEmpty(class1.getTeacher())) {
				criteria.andEqualTo("teacher", class1.getTeacher());
			}if (!StringUtils.isEmpty(class1.getCreateDate())) {
				criteria.andEqualTo("createDate", class1.getCreateDate());
			}
			PageInfo<Class> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						classMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

}