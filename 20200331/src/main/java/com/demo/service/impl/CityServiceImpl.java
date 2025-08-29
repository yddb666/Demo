package com.demo.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.List;

import com.demo.mapper.CityMapper;
import com.demo.pojo.City;
import com.demo.pojo.PageResult;
import com.demo.service.CityService;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;
import java.io.Serializable;
import java.util.Arrays;
@Service
public class CityServiceImpl implements CityService {

	@Autowired
	private CityMapper cityMapper;

	/** 添加方法 */
	public void save(City city){
		try {
			cityMapper.insertSelective(city);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(City city){
		try {
			cityMapper.updateByPrimaryKeySelective(city);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			cityMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(City.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			cityMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public City findOne(Serializable id){
		try {
			return cityMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<City> findAll(){
		try {
			return cityMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(City city, int page, int rows){
		try {
			PageInfo<City> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						// 创建示范对象
						Example example = new Example(City.class);
						// 创建条件对象
						Example.Criteria criteria = example.createCriteria();
						if (city.getName()!=null&&!"".equals(city.getName().trim())) {
							try {
								city.setName(new String(city.getName().getBytes("ISO8859-1"), "UTF-8"));
							} catch (UnsupportedEncodingException e) {
								e.printStackTrace();
							}
							criteria.andLike("name", "%"+city.getName()+"%");
						}
						cityMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

    @Override
    public List<City> findByAId(Integer id) {
		try {
			return cityMapper.findByAId(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
    }

}