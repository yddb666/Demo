package com.demo.controller;

import com.demo.pojo.User;
import com.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author yindadaibiao
 * @date 2019-11-28
 */
@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private HttpSession session;

    @PostMapping("login")
    public boolean login(@RequestBody User user) {
        List<User> list = userService.findByNameAndPassword(user.getName(),user.getPassword());
        if (list != null && list.size() == 1) {
            session.setAttribute("user", list.get(0));
            return true;
        }
        return false;
    }


    @PostMapping("register")
    public Map<String, Object> register(@RequestBody User user) {
        List<User> list = userService.findByName(user.getName());
        Map<String, Object> map = new HashMap<>();
        if (list != null && list.size() > 0) {
            map.put("success", false);
            map.put("msg", "用户名已存在");
        } else {
            userService.save(user);
            map.put("success", true);
        }
        return map;
    }

    @PostMapping("updatePassword")
    public void updatePassword(@RequestBody User newUser) {
        User user = (User) session.getAttribute("user");
        user.setPassword(newUser.getPassword());
        userService.update(user);
        session.removeAttribute("user");
    }
    @GetMapping("getUserName")
    public String getUserName() {
        User user = (User) session.getAttribute("user");
        return user.getName();
    }


}
