package com.lagou.controller;

import com.lagou.pojo.Admin;
import com.lagou.pojo.Result;
import com.lagou.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;

/**
 * @author yindadaibiao
 * @date 2020-02-10
 */
@RestController
@RequestMapping("admin")
public class AdminController {
    @Autowired
    private AdminService adminService;
    @Autowired
    private HttpSession session;

    @PostMapping("login")
    Result login(@RequestBody Admin admin) {
        try {
            Admin oldAdmin = adminService.findOne(admin);
            if (oldAdmin != null) {
                session.setAttribute("adminName", oldAdmin.getName());
                return new Result(true, "登录成功");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Result(false, "用户名或密码不存在");
    }

    @GetMapping("logout")
    Result logout() {
        try {
            session.removeAttribute("adminName");
            return new Result(true, "退出成功");

        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Result(false, "操作失败");
    }

    @GetMapping("getAdminName")
    Result getAdminName() {
        try {
            return new Result(true, "获取成功", session.getAttribute("adminName"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Result(false, "获取失败");
    }
}
