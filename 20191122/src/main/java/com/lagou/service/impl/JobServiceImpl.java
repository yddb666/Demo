package com.lagou.service.impl;

import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lagou.mapper.DeliveryMapper;
import com.lagou.mapper.JobMapper;
import com.lagou.pojo.Delivery;
import com.lagou.pojo.Job;
import com.lagou.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
/**
 * JobServiceImpl 服务接口实现类
 * @date 2020-01-08 15:50:18
 * @version 1.0
 */
@Service
public class JobServiceImpl implements JobService {

	@Autowired
	private DeliveryMapper deliveryMapper;
	@Autowired
	private JobMapper jobMapper;

	/** 添加方法 */
	public void save(Job job){
		try {
			jobMapper.insertSelective(job);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Job job){
		try {
			jobMapper.updateByPrimaryKeySelective(job);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			jobMapper.deleteByPrimaryKey(id);
			// 创建示范对象
			Example example = new Example(Delivery.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andEqualTo("jId", id);
			// 根据示范对象删除
			deliveryMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Job.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			jobMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Job findOne(Serializable id){
		try {
			return jobMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<Job> findAll(){
		try {
			return jobMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageInfo findByPage(Job job, int page, int rows){
		try {
			// 创建示范对象
			Example example = new Example(Job.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andLike("name", "%"+job.getName()+"%");
			if (job.getWorkAddress()!=null&&!job.getWorkAddress().equals("全国")){
				criteria.andEqualTo("workAddress",job.getWorkAddress());
			}
			return PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					public void doSelect() {
						jobMapper.selectByExample(example);
					}
				});
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

    @Override
    public List<Job> findByCompanyId(Long id) {

		try {
			// 创建示范对象
			Example example = new Example(Job.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andEqualTo("companyId", id);
			// 根据示范对象删除
			 return jobMapper.selectByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
    }

}