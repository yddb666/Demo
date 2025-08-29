package com.lagou.controller;

import com.lagou.pojo.Company;
import com.lagou.pojo.Result;
import com.lagou.pojo.User;
import com.lagou.service.CompanyService;
import com.lagou.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/**
 * @author yindadaibiao
 * @date 2020-01-06
 */
@RestController
public class IndexController {

    @Autowired
    private CompanyService companyService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletResponse response;
    @Autowired
    private UserService userService;

    @PostMapping("login")
    public Result login(@RequestBody Map<String, String> map) {
        try {
            String type = map.get("type");
            String email = map.get("email");
            String password = map.get("password");
            if ("0".equals(type)) {
                User user = userService.findOneByEmail(email);
                if (user != null) {
                    if (password.equals(user.getPassword())) {
                        Map<String, Object> login = new HashMap<String, Object>();
                        login.put("user", user);
                        login.put("type", type);
                        session.setAttribute("login", login);
                        return new Result(true, "登录成功", type);
                    }
                }
            } else if ("1".equals(type)) {
                Company company = companyService.findOneByEmail(email);
                if (company != null) {
                    if (password.equals(company.getPassword())) {
                        Map<String, Object> login = new HashMap<String, Object>();
                        login.put("user", company);
                        login.put("type", type);
                        session.setAttribute("login", login);
                        return new Result(true, "登录成功", type);
                    }
                }
            }
            return new Result(false, "邮箱或密码错误");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Result(false, "登录失败");
    }

    @PostMapping("register")
    public Result register(@RequestBody Map<String, String> map) {
        try {
            String type = map.get("type");
            String email = map.get("email");
            String password = map.get("password");
            if ("1".equals(type)) {
                Company company = companyService.findOneByEmail(email);
                if(company==null){
                    company = new Company();
                    company.setEmail(email);
                    company.setPassword(password);
                    companyService.save(company);
                }else {
                    return new Result(false, "邮箱已存在");
                }
            } else if ("0".equals(type)) {
                User user = userService.findOneByEmail(email);
                if(user==null){
                    user = new User();
                    user.setEmail(email);
                    user.setPassword(password);
                    userService.save(user);
                }else {
                    return new Result(false, "邮箱已存在");
                }
            }
            return new Result(true, "注册成功");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Result(false, "注册失败");
    }

    @GetMapping("getLogin")
    public Result getLogin() {
        try {
            return new Result(true, "获取成功", session.getAttribute("login"));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new Result(false, "获取失败");
    }

    @GetMapping("logout")
    public void logout() throws IOException {
        try {
            session.removeAttribute("login");
        } catch (Exception e) {
            e.printStackTrace();
        }
        response.sendRedirect("/index.html");
    }
}
