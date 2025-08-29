package com.lagou.controller;

import com.github.pagehelper.PageInfo;
import com.lagou.pojo.*;
import com.lagou.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * DeliveryController 控制器类
 *
 * @version 1.0
 * @date 2020-01-29 15:47:39
 */
@RestController
@RequestMapping("/delivery")
public class DeliveryController {
    @Autowired
    private DeliveryService deliveryService;
    @Autowired
    private HttpSession session;
    @Autowired
    private FileService fileService;
    @Autowired
    private JobService jobService;
    @Autowired
    private CompanyService companyService;
    @Autowired
    private UserService userService;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public List<Delivery> findAll() {
        return deliveryService.findAll();
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public Result findByPage(Delivery delivery, @RequestParam(defaultValue = "1",required = false) Integer page,@RequestParam(defaultValue = "5",required = false)  Integer rows) {
        try {
            PageInfo pageInfo = deliveryService.findByPage(delivery, page, rows);
            List<Delivery> list = pageInfo.getList();
            List<Map<String, Object>> collect = list.stream().map(entity -> {
                Map<String, Object> map = new HashMap<>();
                File resume = fileService.findOne(entity.getrId());
                File video = fileService.findOne(entity.getvId());
                Company company = companyService.findOne(entity.getcId());
                Job job = jobService.findOne(entity.getjId());
                User user = userService.findOne(entity.getuId());
                map.put("resume", resume);
                map.put("video", video);
                map.put("company", company);
                map.put("job", job);
                map.put("delivery", entity);
                map.put("user", user);
                return map;
            }).collect(Collectors.toList());
            pageInfo.setList(collect);
            return new Result(true, "查询成功", pageInfo);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public Delivery findOne(Long id) {
        try {
            return deliveryService.findOne(id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public Result save(@RequestBody Delivery delivery) {
        try {
            Map<String, Object> loginUser = (Map<String, Object>) session.getAttribute("login");
            delivery.setuId(((User) loginUser.get("user")).getId());
            Delivery oldDelivery = deliveryService.findOne(delivery);
            if (oldDelivery != null) {
                return new Result(false, "请勿重复投递");
            } else {
                delivery.setDate(new Date());
                deliveryService.save(delivery);
            }
            return new Result(true, "投递成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "投递失败");
    }

    /**
     * 修改方法
     */
    @PostMapping("/update")
    public boolean update(@RequestBody Delivery delivery) {
        try {
            deliveryService.update(delivery);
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
    public Result delete(Long[] ids) {
        try {
            deliveryService.deleteAll(ids);
            return new Result(true, "删除成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "删除失败");
    }

    @GetMapping("/updateStatus")
    public Result updateStatus(Long[] ids,Integer status) {
        try {
            deliveryService.updateStatus(ids,status);
            return new Result(true, "操作成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "操作失败");
    }
}
