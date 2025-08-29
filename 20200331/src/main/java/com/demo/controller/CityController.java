package com.demo.controller;

import java.util.List;

import com.demo.pojo.City;
import com.demo.pojo.PageResult;
import com.demo.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/city")
public class CityController {
    @Autowired
    private CityService cityService;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public List<City> findAll() {
        return cityService.findAll();
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public PageResult findByPage(City city, @RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "5") Integer rows) {
        try {
            return cityService.findByPage(city, page, rows);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public City findOne(Long id) {
        try {
            return cityService.findOne(id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public boolean save(@RequestBody City city) {
        try {
            cityService.save(city);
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
    public boolean update(@RequestBody City city) {
        try {
            cityService.update(city);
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
            cityService.deleteAll(ids);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

}
