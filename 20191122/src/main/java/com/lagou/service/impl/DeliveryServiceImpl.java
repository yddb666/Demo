package com.lagou.service.impl;

import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lagou.mapper.DeliveryMapper;
import com.lagou.pojo.Delivery;
import com.lagou.service.DeliveryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * DeliveryServiceImpl 服务接口实现类
 *
 * @version 1.0
 * @date 2020-01-29 15:47:35
 */
@Service
public class DeliveryServiceImpl implements DeliveryService {

    @Autowired
    private DeliveryMapper deliveryMapper;

    /**
     * 添加方法
     */
    public void save(Delivery delivery) {
        try {
            deliveryMapper.insertSelective(delivery);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 修改方法
     */
    public void update(Delivery delivery) {
        try {
            deliveryMapper.updateByPrimaryKeySelective(delivery);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 根据主键id删除
     */
    public void delete(Serializable id) {
        try {
            deliveryMapper.deleteByPrimaryKey(id);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 批量删除
     */
    public void deleteAll(Serializable[] ids) {
        try {
            // 创建示范对象
            Example example = new Example(Delivery.class);
            // 创建条件对象
            Example.Criteria criteria = example.createCriteria();
            // 创建In条件
            criteria.andIn("id", Arrays.asList(ids));
            // 根据示范对象删除
            deliveryMapper.deleteByExample(example);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 根据主键id查询
     */
    public Delivery findOne(Serializable id) {
        try {
            return deliveryMapper.selectByPrimaryKey(id);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public Delivery findOne(Delivery delivery) {
        try {
            return deliveryMapper.selectOne(delivery);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 查询全部
     */
    public List<Delivery> findAll() {
        try {
            return deliveryMapper.selectAll();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 多条件分页查询
     */
    public PageInfo findByPage(Delivery delivery, int page, int rows) {
        try {
            Example example = new Example(Delivery.class);
            // 创建条件对象
            Example.Criteria criteria = example.createCriteria();
            if (delivery.getStatus() != null && delivery.getStatus() != -1) {
                criteria.andEqualTo("status", delivery.getStatus());
            }
            if (delivery.getcId() != null) {
                criteria.andEqualTo("cId", delivery.getcId());
            }
            if (delivery.getuId() != null) {
                criteria.andEqualTo("uId", delivery.getuId());
            }
            PageInfo<Delivery> pageInfo = PageHelper.startPage(page, rows)
                    .doSelectPageInfo(new ISelect() {
                        @Override
                        public void doSelect() {
                            deliveryMapper.selectByExample(example);
                        }
                    });
            return pageInfo;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void updateStatus(Long[] ids, Integer status) {
        try {
            // 创建示范对象
            Example example = new Example(Delivery.class);
            // 创建条件对象
            Example.Criteria criteria = example.createCriteria();
            // 创建In条件
            criteria.andIn("id", Arrays.asList(ids));
            Delivery delivery = new Delivery();
            delivery.setStatus(status);
            // 根据示范对象删除
            deliveryMapper.updateByExampleSelective(delivery, example);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}