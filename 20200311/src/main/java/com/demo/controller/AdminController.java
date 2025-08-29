package com.demo.controller;

import com.demo.pojo.Admin;
import com.demo.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Objects;


@Controller
@RequestMapping(value = "/admin")
public class AdminController {

    @Autowired
    private AdminService adminService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private HttpServletResponse response;

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String login(String name, String password, Model model) {
        try {
            Admin admin = adminService.findByName(name);
            if (admin == null || !Objects.equals(admin.getPassword(), password)) {
                throw new RuntimeException("用户名或密码错误!");
            }
            session.setAttribute("admin", admin);
            return "redirect:/admin/index";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            return "admin/login";
        }
    }
    @RequestMapping(value = "/login", method = RequestMethod.GET)
    public String login() {
            return "admin/login";
    }

    @RequestMapping(value = "/findById")
    public String findById(Integer id, String view) {
        try {
            Admin admin = adminService.findById(id);
            request.setAttribute("entity", admin);
            return view;
        } catch (Exception e) {
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/findAll")
    public String findAll(Model model) {
        try {
            model.addAttribute("list", adminService.findAll());
            return "admin/adminList";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


    @RequestMapping(value = "/delete")
    public String delete(Integer id) {
        try {
            adminService.delete(id);
            return "redirect:/admin/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/update")
    public String update(Admin admin, String view,Model model) {
        try {
            if (admin.getPassword() == null || "".equals(admin.getPassword().trim())) {
                throw new RuntimeException("密码不能为空!");
            }
            if (admin.getRoot() == null) {
                throw new RuntimeException("是否为管理员不能为空!");
            }
            adminService.update(admin);
            return "redirect:" + view;
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", admin);
            return "/adminInfo".equals(view)?"admin/adminInfo":"admin/adminEdit";
        }

    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(Admin admin, Model model) {
        try {

            if (admin.getName() == null || "".equals(admin.getName().trim())) {
                throw new RuntimeException("用户名不能为空!");
            }
            Admin oAdmin = adminService.findByName(admin.getName());
            if (oAdmin != null) {
                throw new RuntimeException("用户名已存在!");
            }
            if (admin.getPassword() == null || "".equals(admin.getPassword().trim())) {
                throw new RuntimeException("密码不能为空!");
            }
            if (admin.getRoot() == null) {
                throw new RuntimeException("是否为管理员不能为空!");
            }
            adminService.save(admin);
            return "redirect:/admin/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", admin);
            return "admin/adminAdd";
        }
    }

    @RequestMapping(value = "toAdd")
    public String toAdd() {
        return "admin/adminAdd";
    }
}
