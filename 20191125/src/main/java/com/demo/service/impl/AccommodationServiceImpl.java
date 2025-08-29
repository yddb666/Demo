package com.demo.service.impl;

import com.demo.mapper.AccommodationMapper;
import com.demo.pojo.Accommodation;
import com.demo.pojo.PageResult;
import com.demo.service.AccommodationService;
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
 * AccommodationServiceImpl 服务接口实现类
 * @date 2019-11-25 16:36:31
 * @version 1.0
 */
@Service
public class AccommodationServiceImpl implements AccommodationService {

	@Autowired
	private AccommodationMapper accommodationMapper;

	/** 添加方法 */
	public void save(Accommodation accommodation){
		try {
			accommodationMapper.insertSelective(accommodation);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Accommodation accommodation){
		try {
			accommodationMapper.updateByPrimaryKeySelective(accommodation);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			accommodationMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Accommodation.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			accommodationMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Accommodation findOne(Serializable id){
		try {
			return accommodationMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<Accommodation> findAll(){
		try {
			return accommodationMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(Accommodation accommodation, int page, int rows){
		try {
			Example example = new Example(Accommodation.class);
			Example.Criteria criteria = example.createCriteria();
			if (!StringUtils.isEmpty(accommodation.getSId())) {
				criteria.andEqualTo("sId", accommodation.getSId());
			}
			if (!StringUtils.isEmpty(accommodation.getDId())) {
				criteria.andEqualTo("dId", accommodation.getDId());
			}
			PageInfo<Accommodation> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						accommodationMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

}