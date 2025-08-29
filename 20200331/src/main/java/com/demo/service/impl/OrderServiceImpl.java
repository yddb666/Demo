package com.demo.service.impl;

import java.io.UnsupportedEncodingException;
import java.util.List;

import com.demo.mapper.OrderMapper;
import com.demo.pojo.Order;
import com.demo.pojo.PageResult;
import com.demo.service.OrderService;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;

@Service
public class OrderServiceImpl implements OrderService {

	@Autowired
	private OrderMapper orderMapper;

	/** 添加方法 */
	public void save(Order order){
		try {
			orderMapper.insertSelective(order);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 修改方法 */
	public void update(Order order){
		try {
			orderMapper.updateByPrimaryKeySelective(order);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id删除 */
	public void delete(Serializable id){
		try {
			orderMapper.deleteByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 批量删除 */
	public void deleteAll(Serializable[] ids){
		try {
			// 创建示范对象
			Example example = new Example(Order.class);
			// 创建条件对象
			Example.Criteria criteria = example.createCriteria();
			// 创建In条件
			criteria.andIn("id", Arrays.asList(ids));
			// 根据示范对象删除
			orderMapper.deleteByExample(example);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 根据主键id查询 */
	public Order findOne(Serializable id){
		try {
			return orderMapper.selectByPrimaryKey(id);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 查询全部 */
	public List<Order> findAll(){
		try {
			return orderMapper.selectAll();
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	/** 多条件分页查询 */
	public PageResult findByPage(Order order, List<Integer> cityIds, int page, int rows){
		try {
			PageInfo<Order> pageInfo = PageHelper.startPage(page, rows)
				.doSelectPageInfo(new ISelect() {
					@Override
					public void doSelect() {
						// 创建示范对象
						Example example = new Example(Order.class);
						// 创建条件对象
						Example.Criteria criteria = example.createCriteria();
						criteria.andIn("cId", cityIds);
						if (order.getId()!=null) {
							criteria.andEqualTo("id", order.getId());
						}
						if (order.getUId()!=null) {
							criteria.andEqualTo("uId", order.getUId());
						}
						if (order.getBId()!=null&&!"".equals(order.getBId().trim())){
							criteria.andEqualTo("bId", order.getBId());
						}
						if (order.getCId()!=null) {
							criteria.andEqualTo("cId", order.getCId());
						}
						if (order.getStatus() != null&&!"".equals(order.getStatus().trim())) {
							try {
								order.setStatus(new String(order.getStatus().getBytes("ISO8859-1"), "UTF-8"));
							} catch (UnsupportedEncodingException e) {
								e.printStackTrace();
							}
							criteria.andEqualTo("status",order.getStatus());
						}
						orderMapper.selectByExample(example);
					}
				});
			return new PageResult(pageInfo.getPages(),pageInfo.getList());
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

	@Override
	public List<Map<String, Object>> findCountByStartDateAndEndDateAndIds(Order order, List<Integer> ids) {
        return orderMapper.findCountByStartDateAndEndDateAndIds(order,ids);
    }

	@Override
	public List<Map<String, Object>> findSumAmountByStartDateAndEndDateAndIds(Order order, List<Integer> cityIds) {
		return orderMapper.findSumAmountByStartDateAndEndDateAndIds(order,cityIds);
	}


}