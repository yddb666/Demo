package com.demo.service.impl;

import com.demo.mapper.DormitoryMapper;
import com.demo.pojo.Dormitory;
import com.demo.pojo.PageResult;
import com.demo.service.DormitoryService;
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
import java.util.Map;

/**
 * DormitoryServiceImpl 服务接口实现类
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
@Service
public class DormitoryServiceImpl implements DormitoryService {

	@Autowired
	private DormitoryMapper dormitoryMapper;

	/** 添加方法 */
	public void save(Dormitory dormitory){
		try {
			dormitoryMapper.insertSelective(dormitory);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Dormitory dormitory){
		try {
			dormitoryMapper.updateByPrimaryKeySelective(dormitory);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			dormitoryMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Dormitory.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			dormitoryMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Dormitory findOne(Serializable id){
		try {
			return dormitoryMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<Dormitory> findAll(){
		try {
			return dormitoryMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(Dormitory dormitory, int page, int rows){
		try {
			Example example = new Example(Dormitory.class);
			Example.Criteria criteria = example.createCriteria();
			if (!StringUtils.isEmpty(dormitory.getName())) {
				criteria.andEqualTo("name", dormitory.getName());
			}
			if (!StringUtils.isEmpty(dormitory.getType())) {
				criteria.andEqualTo("type", dormitory.getType());
			}
			PageInfo<Dormitory> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						dormitoryMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

    @Override
    public List<Map<String, String>> findDormitoryList() {
        return dormitoryMapper.findDormitoryList();
    }

}