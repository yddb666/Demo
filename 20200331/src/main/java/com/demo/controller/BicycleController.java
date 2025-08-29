package com.demo.controller;

import java.util.List;
import java.util.Map;

import com.demo.pojo.Bicycle;
import com.demo.pojo.PageResult;
import com.demo.service.BicycleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.net.ssl.HttpsURLConnection;
import javax.servlet.http.HttpSession;

@RestController
@RequestMapping("/bicycle")
public class BicycleController {
    @Autowired
    private BicycleService bicycleService;
    @Autowired
    private HttpSession session;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public List<Bicycle> findAll() {
        return bicycleService.findAll();
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public PageResult findByPage(Bicycle bicycle, @RequestParam(defaultValue = "1") Integer page, @RequestParam(defaultValue = "5") Integer rows) {
        try {
            Map<String,Object> login = (Map<String, Object>) session.getAttribute("login");
            List<Integer> cityIds = (List<Integer>) login.get("cityIds");
            return bicycleService.findByPage(bicycle,cityIds, page, rows);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public Bicycle findOne(Long id) {
        try {
            return bicycleService.findOne(id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public boolean save(@RequestBody Bicycle bicycle) {
        try {
            bicycleService.save(bicycle);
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
    public boolean update(@RequestBody Bicycle bicycle) {
        try {
            bicycleService.update(bicycle);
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
            bicycleService.deleteAll(ids);
            return true;
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }

}
