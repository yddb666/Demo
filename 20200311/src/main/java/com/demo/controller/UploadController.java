package com.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Controller
public class UploadController {
    @Autowired
    private HttpServletRequest request;
    @RequestMapping(value="upload")
    @ResponseBody
    public Map upload(@RequestParam("file") MultipartFile file) throws IOException {
        // 获取文件存储路径（绝对路径）
        String path = request.getServletContext().getRealPath("/file");
        // 获取原文件名
        String fileName = file.getOriginalFilename();
        // 创建文件实例
        File filePath = new File(path, fileName);
        // 如果文件目录不存在，创建目录
        if (!filePath.getParentFile().exists()) {
            filePath.getParentFile().mkdirs();
            System.out.println("创建目录" + filePath);
        }
        // 写入文件
        file.transferTo(filePath);
        Map<Object,Object> map = new HashMap<>();
        map.put("errno",0);
        map.put("data",new  String[]{"http://localhost:8080/file/"+fileName});
        return map;
    }
}
