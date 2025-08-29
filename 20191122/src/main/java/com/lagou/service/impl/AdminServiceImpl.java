package com.lagou.service.impl;

import com.lagou.mapper.AdminMapper;
import com.lagou.pojo.Admin;
import com.lagou.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * AdminServiceImpl 服务接口实现类
 * @date 2020-01-12 19:24:45
 * @version 1.0
 */
@Service
public class AdminServiceImpl implements AdminService {

	@Autowired
	private AdminMapper adminMapper;

	/** 根据主键id查询 */
	public Admin findOne(Admin admin){
		try {
			return adminMapper.selectOne(admin);
		}catch (Exception ex){
			throw new RuntimeException(ex);
		}
	}

}