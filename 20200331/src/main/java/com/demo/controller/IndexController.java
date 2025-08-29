package com.demo.controller;

import com.demo.pojo.Admin;
import com.demo.pojo.City;
import com.demo.pojo.PageResult;
import com.demo.service.AdminService;
import com.demo.service.CityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
@RequestMapping("/index")
public class IndexController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private CityService cityService;
    @Autowired
    private HttpSession session;

    @RequestMapping("/admin/login")
    public Map<String, Object> adminLogin(@RequestBody Admin admin) {
        Map<String, Object> map = new HashMap<>();
        try {
            Admin dbAdmin = adminService.findOne(admin);
            if (dbAdmin == null) {
                map.put("msg", "用户名或密码错误!");
                map.put("success", false);
            } else if (dbAdmin.getIsEnabled() == 0) {
                map.put("msg", "帐号已停用!请联系超级管理员处理!");
                map.put("success", false);
            } else {
                Map<String,Object> login = new HashMap<>();
                login.put("type",1);
                login.put("user" ,dbAdmin);
                List<City> cityList = cityService.findByAId(dbAdmin.getId());
                List<Integer> cityIds = adminService.findCityIdsById(dbAdmin.getId());
                login.put("city" ,cityList);
                login.put("cityIds" ,cityIds);
                session.setAttribute("login",login);
                map.put("msg", "登录成功!");
                map.put("success", true);
            }
        } catch (Exception e) {
            e.printStackTrace();
            map.put("msg", "登录失败!");
            map.put("success", false);
        }
        return map;
    }

    @RequestMapping("/admin/logout")
    public void adminLogout() {
        try {
           session.removeAttribute("login");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    @RequestMapping("/admin/getLogin")
    public Map<String,Object> adminGetLogin() {
        try {
            return (Map<String, Object>) session.getAttribute("login");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @RequestMapping("/admin/getCityList")
    public List<City> getCityList() {
        try {
          return (List<City>) ((Map<String, Object>) session.getAttribute("login")).get("city");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
