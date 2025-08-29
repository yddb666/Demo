package com.demo.service.impl;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.List;

import com.demo.mapper.BicycleMapper;
import com.demo.pojo.Bicycle;
import com.demo.pojo.PageResult;
import com.demo.service.BicycleService;
import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;

@Service
public class BicycleServiceImpl implements BicycleService {

    @Autowired
    private BicycleMapper bicycleMapper;

    /**
     * 添加方法
     */
    public void save(Bicycle bicycle) {
        try {
            bicycleMapper.insertSelective(bicycle);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 修改方法
     */
    public void update(Bicycle bicycle) {
        try {
            bicycleMapper.updateByPrimaryKeySelective(bicycle);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 根据主键id删除
     */
    public void delete(Serializable id) {
        try {
            bicycleMapper.deleteByPrimaryKey(id);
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
            Example example = new Example(Bicycle.class);
            // 创建条件对象
            Example.Criteria criteria = example.createCriteria();
            // 创建In条件
            criteria.andIn("id", Arrays.asList(ids));
            // 根据示范对象删除
            bicycleMapper.deleteByExample(example);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 根据主键id查询
     */
    public Bicycle findOne(Serializable id) {
        try {
            return bicycleMapper.selectByPrimaryKey(id);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 查询全部
     */
    public List<Bicycle> findAll() {
        try {
            return bicycleMapper.selectAll();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 多条件分页查询
     */
    public PageResult findByPage(Bicycle bicycle, List<Integer> cityIds, int page, int rows) {
        try {

            PageInfo<Bicycle> pageInfo = PageHelper.startPage(page, rows)
                    .doSelectPageInfo(new ISelect() {
                        @Override
                        public void doSelect() {
                            // 创建示范对象
                            Example example = new Example(Bicycle.class);
                            // 创建条件对象
                            Example.Criteria criteria = example.createCriteria();
                            // 创建In条件
                            criteria.andIn("cId", cityIds);
                            if (bicycle.getStatus()!=null&&!"".equals(bicycle.getStatus().trim())) {
                                try {
                                    bicycle.setStatus(new String(bicycle.getStatus().getBytes("ISO8859-1"), "UTF-8"));
                                } catch (UnsupportedEncodingException e) {
                                    e.printStackTrace();
                                }
                                criteria.andEqualTo("status", bicycle.getStatus());
                            }
                            if (bicycle.getcId() != null) {
                                criteria.andEqualTo("cId", bicycle.getcId());
                            }
                            bicycleMapper.selectByExample(example);
                        }
                    });
            return new PageResult(pageInfo.getPages(), pageInfo.getList());
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}