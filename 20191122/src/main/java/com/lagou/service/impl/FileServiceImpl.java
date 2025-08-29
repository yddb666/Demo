package com.lagou.service.impl;

import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lagou.mapper.FileMapper;
import com.lagou.pojo.File;
import com.lagou.service.FileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
/**
 * FileServiceImpl 服务接口实现类
 * @date 2020-01-15 17:04:53
 * @version 1.0
 */
@Service
public class FileServiceImpl implements FileService {

	@Autowired
	private FileMapper fileMapper;

	/** 添加方法 */
	public void save(File file){
		try {
			fileMapper.insertSelective(file);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(File file){
		try {
			fileMapper.updateByPrimaryKeySelective(file);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			fileMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(File.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			fileMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public File findOne(Serializable id){
		try {
			return fileMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<File> findAll(Integer type,Long uId){
		try {
			Example example = new Example(File.class);
			Example.Criteria criteria = example.createCriteria();
			criteria.andEqualTo("type",type);
			criteria.andEqualTo("uId",uId);
			return fileMapper.selectByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageInfo<File> findByPage(File file, int page, int rows){
		try {
			return PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						fileMapper.select(file);
					}
				});
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

}