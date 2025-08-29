package com.lagou.controller;

import com.lagou.pojo.Result;
import com.lagou.pojo.User;
import com.lagou.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * UserController 控制器类
 *
 * @version 1.0
 * @date 2020-01-12 19:24:48
 */
@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private HttpSession session;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public List<User> findAll() {
        return userService.findAll();
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public Result findByPage(User user, @RequestParam(defaultValue = "1", required = false) Integer page, @RequestParam(defaultValue = "5", required = false) Integer rows) {
        try {
            return new Result(true, "查询成功", userService.findByPage(user, page, rows));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public User findOne(Long id) {
        try {
            return userService.findOne(id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public Result save(@RequestBody User user) {
        try {
            if (userService.findOneByEmail(user.getEmail()) == null) {
                userService.save(user);
                return new Result(true, "新增成功");
            }
            return new Result(false, "邮箱已存在");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "新增失败");
    }

    /**
     * 修改方法
     */
    @PostMapping("/update")
    public Result update(@RequestBody User user) {
        try {
            userService.update(user);
            return new Result(true, "保存成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "保存失败");
    }


    @PostMapping("/updateInfo")
    public Result updateInfo(@RequestBody User user) {
        try {
            userService.update(user);
            Map<String, Object> login = new HashMap<String, Object>();
            login.put("user", user);
            login.put("type", "0");
            session.setAttribute("login", login);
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
            userService.deleteAll(ids);
            return new Result(true, "删除成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "删除失败");
    }

    @PostMapping("/updatePwd")
    public Result updatePwd(@RequestBody Map<String, String> map) {
        try {
            String id = map.get("id");
            String oldPwd = map.get("oldPwd");
            String newPwd = map.get("newPwd");
            User user = userService.findOne(Long.parseLong(id));
            if (!oldPwd.equals(user.getPassword())) {
                return new Result(false, "旧密码错误");
            }
            user.setPassword(newPwd);
            userService.update(user);
            return new Result(true, "修改成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "修改失败");
    }
}
