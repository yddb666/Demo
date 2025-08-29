package com.lagou.service;


import com.lagou.pojo.Admin;

/**
 * AdminService 服务接口
 *
 * @version 1.0
 * @date 2020-01-12 19:24:45
 */
public interface AdminService {
    /**
     * 根据主键id查询
     */
    Admin findOne(Admin admin);
}