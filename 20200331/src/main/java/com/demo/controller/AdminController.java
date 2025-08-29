package com.demo.controller;

import com.demo.pojo.Admin;
import com.demo.pojo.PageResult;
import com.demo.service.AdminService;

import java.util.List;

import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminService adminService;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public List<Admin> findAll() {
        return adminService.findAll();
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public PageResult findByPage(Admin admin, @RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "5") Integer rows) {
        try {
            return adminService.findByPage(admin, page, rows);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public Admin findOne(Long id) {
        try {
            return adminService.findOne(id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public boolean save(@RequestBody Admin admin) {
        try {
            adminService.save(admin);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    /**
     * 修改方法
     */
    @PostMapping("/update")
    public boolean update(@RequestBody Admin admin) {
        try {
            adminService.update(admin);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    /**
     * 删除方法
     */
    @GetMapping("/delete")
    public boolean delete(Long[] ids) {
        try {
            adminService.deleteAll(ids);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

    /**
     * 查询全部方法
     */
    @GetMapping("/findCityIdsById")
    public List<Integer> findCityIdsById(Integer id) {
        return adminService.findCityIdsById(id);
    }

    @PostMapping("/saveCityIds")
    public boolean saveCityIds(@RequestBody Long[] ids,Integer id) {
        try {
            adminService.saveCityIds(ids,id);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }
}
