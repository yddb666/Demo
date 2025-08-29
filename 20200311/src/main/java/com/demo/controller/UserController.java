package com.demo.controller;

import java.util.List;
import java.util.Objects;

import javax.jws.WebParam;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.demo.pojo.User;
import com.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;


@Controller
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private HttpServletResponse response;

    @RequestMapping(value = "/login", method = RequestMethod.POST)
    public String login(String name, String password, Model model) {
        try {
            User user = userService.findByName(name);
            if (user == null || !Objects.equals(user.getPassword(), password)) {
                throw new RuntimeException("用户名或密码错误!");
            }
            session.setAttribute("user", user);
            return "redirect:/index";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            return "login";
        }
    }

    @RequestMapping(value = "/registered", method = RequestMethod.POST)
    public String registered(User user, Model model) {
        try {

            if (user.getName() == null || "".equals(user.getName().trim())) {
                throw new RuntimeException("用户名不能为空!");
            }
            User oUser = userService.findByName(user.getName());
            if (oUser != null) {
                throw new RuntimeException("用户名已存在!");
            }
            if (user.getPassword() == null || "".equals(user.getPassword().trim())) {
                throw new RuntimeException("密码不能为空!");
            }
            if (user.getPhone() == null || "".equals(user.getPhone().trim())) {
                throw new RuntimeException("手机不能为空!");
            }
            if (user.getSex() == null || "".equals(user.getSex().trim())) {
                throw new RuntimeException("性别不能为空!");
            }
            if (user.getBirthday() == null || "".equals(user.getBirthday().trim())) {
                throw new RuntimeException("生日不能为空!");
            }

            userService.save(user);
            return "redirect:/login";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", user);
            return "registered";
        }
    }

    @RequestMapping(value = "/findById")
    public String findById(Integer id, String view) {
        try {
            User user = userService.findById(id);
            request.setAttribute("entity", user);
            return view;
        } catch (Exception e) {
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/findAll")
    public String findAll(Model model) {
        try {
            model.addAttribute("list", userService.findAll());
            return "admin/userList";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


    @RequestMapping(value = "/delete")
    public String delete(Integer id) {
        try {
            userService.delete(id);
            return "redirect:/user/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/update")
    public String update(User user, String view, Model model) {
        try {
            if (user.getPassword() == null || "".equals(user.getPassword().trim())) {
                throw new RuntimeException("密码不能为空!");
            }
            if (user.getPhone() == null || "".equals(user.getPhone().trim())) {
                throw new RuntimeException("手机不能为空!");
            }
            if (user.getSex() == null || "".equals(user.getSex().trim())) {
                throw new RuntimeException("性别不能为空!");
            }
            if (user.getBirthday() == null || "".equals(user.getBirthday().trim())) {
                throw new RuntimeException("生日不能为空!");
            }
            userService.update(user);
            return "redirect:" + view;
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", user);
            return "/userInfo".equals(view)?"userInfo":"admin/userEdit";
        }

    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(User user, Model model) {
        try {
            if (user.getName() == null || "".equals(user.getName().trim())) {
                throw new RuntimeException("用户名不能为空!");
            }
            User oUser = userService.findByName(user.getName());
            if (oUser != null) {
                throw new RuntimeException("用户名已存在!");
            }
            if (user.getPassword() == null || "".equals(user.getPassword().trim())) {
                throw new RuntimeException("密码不能为空!");
            }
            if (user.getPhone() == null || "".equals(user.getPhone().trim())) {
                throw new RuntimeException("手机不能为空!");
            }
            if (user.getSex() == null || "".equals(user.getSex().trim())) {
                throw new RuntimeException("性别不能为空!");
            }
            if (user.getBirthday() == null || "".equals(user.getBirthday().trim())) {
                throw new RuntimeException("生日不能为空!");
            }
            userService.save(user);
            return "redirect:/user/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", user);
            return "admin/userAdd";
        }
    }

    @RequestMapping(value = "toAdd")
    public String toAdd() {
        return "admin/userAdd";
    }

}
