package com.lagou.controller;

import com.lagou.pojo.File;
import com.lagou.pojo.Result;
import com.lagou.pojo.User;
import com.lagou.service.FileService;
import com.lagou.utils.DownloadUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.Map;
import java.util.UUID;

/**
 * FileController 控制器类
 *
 * @version 1.0
 * @date 2020-01-15 17:10:46
 */
@RestController
@RequestMapping("/file")
public class FileController {
    @Autowired
    private FileService fileService;
    @Autowired
    private HttpServletResponse response;
    @Autowired
    private HttpSession session;

    /**
     * 查询全部方法
     */
    @GetMapping("/findAll")
    public Result findAll(Integer type) {
        try {
            Map<String, Object> loginUser = (Map<String, Object>) session.getAttribute("login");
            return new Result(true, "查询成功",fileService.findAll(type,((User) loginUser.get("user")).getId()));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 多条件分页查询方法
     */
    @GetMapping("/findByPage")
    public Result findByPage(File file,@RequestParam(defaultValue = "1",required = false) Integer page,@RequestParam(defaultValue = "5",required = false) Integer rows) {
        try {
            return new Result(true, "查询成功",fileService.findByPage(file, page, rows));
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "查询失败");
    }

    /**
     * 根据主键id查询方法
     */
    @GetMapping("/findOne")
    public File findOne(Long id) {
        try {
            return fileService.findOne(id);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return null;
    }

    /**
     * 添加方法
     */
    @PostMapping("/save")
    public Result save(@RequestBody File file) {
        try {
            Map<String, Object> loginUser = (Map<String, Object>) session.getAttribute("login");
            file.setUId(((User) loginUser.get("user")).getId());
            fileService.save(file);
            return new Result(true, "保存成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "保存失败");
    }

    /**
     * 修改方法
     */
    @PostMapping("/update")
    public boolean update(@RequestBody File file) {
        try {
            fileService.update(file);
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
    public Result delete(Long id) {
        try {
            fileService.delete(id);
            return new Result(true, "删除成功");
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "删除失败");
    }

    @PostMapping("/uploadFile")
    public Result uploadFile(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return new Result(false, "请选择文件");
            }
            String fileName = file.getOriginalFilename();
            String filePath = this.getClass().getClassLoader().getResource("").getPath() + "path/";
            java.io.File file1 = new java.io.File(filePath);
            file1.mkdirs();
            java.io.File dest = new java.io.File(file1, UUID.randomUUID().toString() + fileName);
            file.transferTo(dest);
            return new Result(true, "上传成功", dest.getPath());
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "上传失败");
    }

    @GetMapping("/downloadFile")
    public Result downloadFile(String url) {
        try {
            java.io.File file = new java.io.File(url);
            if (!file.exists()) {
                return new Result(false, "文件不存在");
            }
            new DownloadUtil().prototypeDownload(file, file.getName(), response, false);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new Result(false, "下载失败");
    }
}
