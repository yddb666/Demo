package com.lagou.controller;

import com.lagou.pojo.Company;
import com.lagou.pojo.Job;
import com.lagou.pojo.Result;
import com.lagou.service.CompanyService;
import com.lagou.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * JobController 控制器类
 *
 * @version 1.0
 * @date 2020-01-08 15:48:14
 */
@RestController
@RequestMapping("/job")
public class JobController {

    @Autowired
    private HttpSession session;
    @Autowired
    private JobService jobService;
    @Autowired
    private CompanyService companyService;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public Result findAll() {
        try {
            Map<String, Object> loginUser = (Map<String, Object>) session.getAttribute("login");
            if (loginUser!=null){
            return new Result(true, "查询成功",jobService.findByCompanyId((Long)loginUser.get("id")));
            }else {
                return new Result(false, "请登录");
            }
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public Result findByPage(Job job, @RequestParam(defaultValue = "1",required = false) Integer page, @RequestParam(defaultValue = "5",required = false) Integer rows) {
        try {
            return new Result(true, "查询成功",jobService.findByPage(job, page, rows));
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
            return new Result(true, "查询成功",jobService.findOne(id));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public Result save(@RequestBody Job job) {
        try {
            Map<String, Object> loginUser = (Map<String, Object>) session.getAttribute("login");
            job.setCompanyId(((Company) loginUser.get("user")).getId());
            job.setCreateDate(new Date());
            jobService.save(job);
            return new Result(true, "发布成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "发布失败");
    }

    /**
     * 修改方法
     */
    @PostMapping("/update")
    public Result update(@RequestBody Job job) {
        try {
            jobService.update(job);
            return new Result(true, "发布成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "发布失败");
    }

    /**
     * 删除方法
     */
    @GetMapping("/delete")
    public Result delete(Long id) {
        try {
            jobService.delete(id);
            return new Result(true, "删除成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "删除失败");
    }

    @GetMapping("/findJob")
    public Result findJob(Long id) {
        try {
            Job job = jobService.findOne(id);
            Long companyId = job.getCompanyId();
            Company company = companyService.findOne(companyId);
            Map<String, Object> map = new HashMap<String, Object>();
            map.put("job",job);
            map.put("company",company);
            return new Result(true, "查询成功",map);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }
}
