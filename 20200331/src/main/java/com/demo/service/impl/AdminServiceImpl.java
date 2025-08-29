package com.demo.service.impl;

import com.demo.mapper.CityMapper;
import com.demo.pojo.Admin;
import com.demo.mapper.AdminMapper;
import com.demo.pojo.Bicycle;
import com.demo.pojo.PageResult;
import com.demo.service.AdminService;

import java.io.UnsupportedEncodingException;
import java.util.List;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;
import java.io.Serializable;
import java.util.Arrays;

@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminMapper adminMapper;

	/** 添加方法 */
	public void save(Admin admin){
		try {
			adminMapper.insertSelective(admin);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Admin admin){
		try {
			adminMapper.updateByPrimaryKeySelective(admin);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			adminMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Admin.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			adminMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Admin findOne(Serializable id){
		try {
			return adminMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

    @Override
    public Admin findOne(Admin admin) {
		try {
			return adminMapper.selectOne(admin);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
    }

    /** 查询全部 */
	public List<Admin> findAll(){
		try {
			return adminMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(Admin admin, int page, int rows){
		try {
			PageInfo<Admin> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						// 创建示范对象
						Example example = new Example(Admin.class);
						// 创建条件对象
						Example.Criteria criteria = example.createCriteria();
						if (admin.getName()!=null&&!"".equals(admin.getName().trim())) {
							try {
								admin.setName(new String(admin.getName().getBytes("ISO8859-1"), "UTF-8"));
							} catch (UnsupportedEncodingException e) {
								e.printStackTrace();
							}
							criteria.andLike("name", "%"+admin.getName()+"%");
						}
						if (admin.getSex() != null) {
							criteria.andEqualTo("sex", admin.getSex());
						}
						if (admin.getPhone()!=null&&!"".equals(admin.getPhone().trim())) {
							try {
								admin.setPhone(new String(admin.getPhone().getBytes("ISO8859-1"), "UTF-8"));
							} catch (UnsupportedEncodingException e) {
								e.printStackTrace();
							}
							criteria.andLike("phone", "%"+admin.getPhone()+"%");
						}
						adminMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

    @Override
    public List<Integer> findCityIdsById(Integer id) {
		try {
			return adminMapper.findCityIdsById(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
    }

    @Override
    public void saveCityIds(Long[] ids, Integer id) {
		try {
			adminMapper.deleteCityIds(id);
			adminMapper.saveCityIds(id,ids);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
    }

}