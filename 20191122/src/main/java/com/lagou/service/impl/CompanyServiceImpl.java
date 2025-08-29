package com.lagou.service.impl;

import com.github.pagehelper.ISelect;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.lagou.mapper.CompanyMapper;
import com.lagou.mapper.DeliveryMapper;
import com.lagou.mapper.JobMapper;
import com.lagou.pojo.Company;
import com.lagou.pojo.Delivery;
import com.lagou.pojo.Job;
import com.lagou.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;

import java.io.Serializable;
import java.util.Arrays;
import java.util.List;

/**
 * CompanyServiceImpl 服务接口实现类
 *
 * @version 1.0
 * @date 2020-01-09 19:52:28
 */
@Service
public class CompanyServiceImpl implements CompanyService {

    @Autowired
    private CompanyMapper companyMapper;
    @Autowired
    private JobMapper jobMapper;
    @Autowired
    private DeliveryMapper deliveryMapper;

    /**
     * 添加方法
     */
    public void save(Company company) {
        try {
            companyMapper.insertSelective(company);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 修改方法
     */
    public void update(Company company) {
        try {
            companyMapper.updateByPrimaryKeySelective(company);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 根据主键id删除
     */
    public void delete(Serializable id) {
        try {
            companyMapper.deleteByPrimaryKey(id);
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
            Example companyExample = new Example(Company.class);
            // 创建条件对象
            Example.Criteria companyCriteria = companyExample.createCriteria();
            // 创建In条件
            companyCriteria.andIn("id", Arrays.asList(ids));
            // 根据示范对象删除
            companyMapper.deleteByExample(companyExample);

            // 创建示范对象
            Example jobExample = new Example(Job.class);
            // 创建条件对象
            Example.Criteria jobCriteria = jobExample.createCriteria();
            // 创建In条件
            jobCriteria.andIn("companyId", Arrays.asList(ids));
            // 根据示范对象删除
            jobMapper.deleteByExample(jobExample);

            // 创建示范对象
            Example deliveryExample = new Example(Delivery.class);
            // 创建条件对象
            Example.Criteria deliveryCriteria = deliveryExample.createCriteria();
            // 创建In条件
            deliveryCriteria.andIn("cId", Arrays.asList(ids));
            // 根据示范对象删除
            deliveryMapper.deleteByExample(deliveryExample);

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 根据主键id查询
     */
    public Company findOne(Serializable id) {
        try {
            return companyMapper.selectByPrimaryKey(id);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 查询全部
     */
    public List<Company> findAll() {
        try {
            return companyMapper.selectAll();
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    /**
     * 多条件分页查询
     */
    public PageInfo findByPage(Company company, int page, int rows) {
        try {
            PageInfo<Company> pageInfo = PageHelper.startPage(page, rows)
                    .doSelectPageInfo(new ISelect() {
                        public void doSelect() {
                            companyMapper.selectAll();
                        }
                    });
            return pageInfo;
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    public Company findOneByEmail(String email) {
        try {
            Company company = new Company();
            company.setEmail(email);
            return companyMapper.selectOne(company);
        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

}