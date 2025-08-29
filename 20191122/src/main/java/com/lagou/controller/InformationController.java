package com.lagou.controller;

import com.lagou.pojo.Information;
import com.lagou.pojo.Result;
import com.lagou.service.InformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

/**
 * InformationController 控制器类
 *
 * @version 1.0
 * @date 2020-02-14 19:18:06
 */
@RestController
@RequestMapping("/information")
public class InformationController {

    @Autowired
    private InformationService informationService;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public List<Information> findAll() {
        return informationService.findAll();
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public Result findByPage(Information information, @RequestParam(defaultValue = "1", required = false) Integer page, @RequestParam(defaultValue = "5", required = false) Integer rows) {
        try {
            return new Result(true, "查询成功", informationService.findByPage(information, page, rows));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public Result findOne(Long id) {
        try {
            return new Result(true, "查询成功", informationService.findOne(id));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public Result save(@RequestBody Information information) {
        try {
            information.setDate(new Date());
            informationService.save(information);
            return new Result(true, "新增成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "新增失败");
    }

    /**
     * 修改方法
     */
    @PostMapping("/update")
    public Result update(@RequestBody Information information) {
        try {
            information.setDate(new Date());
            informationService.update(information);
            return new Result(true, "保存成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "保存失败");
    }

    /**
     * 删除方法
     */
    @GetMapping("/delete")
    public Result delete(Long[] ids) {
        try {
            informationService.deleteAll(ids);
            return new Result(true, "删除成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "删除失败");
    }

}
