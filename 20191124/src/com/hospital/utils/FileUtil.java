package com.hospital.utils;

import com.alibaba.fastjson.JSON;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * @description: 存储json文件的工具类
 * @author:
 * @date: 2019-07-26 21:04
 */
public class FileUtil<T> {


    private String path = "";
    private Class clazz;

    public FileUtil(String path, Class clazz) {
        this.path = path;
        this.clazz = clazz;
    }

    //存数据到文件
    public void saveDataToFile(String data) {
        try {
            File writeName = new File(path);
            writeName.createNewFile();
            try (FileWriter writer = new FileWriter(writeName);
                 BufferedWriter out = new BufferedWriter(writer)
            ) {
                out.write(data);
                out.flush();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //读取文件
    public List<T> readDataToFile() {
        StringBuilder buffer = new StringBuilder();
        try {
            File writeName = new File(path);
            writeName.createNewFile();
            //try-with-resources可以优雅关闭文件，异常时自动关闭文件
            try (FileReader reader = new FileReader(path);
                 BufferedReader br = new BufferedReader(reader)
            ) {
                String line;
                while ((line = br.readLine()) != null) {
                    // 一次读入一行数据
                    buffer.append(line);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        //根据泛型来装换数据
        String read = buffer.toString();
        if ("".equals(read)) {
            read = "[]";
        }
        List<T> list = JSON.parseArray(read, clazz);
        if (list == null) {
            list = new ArrayList<T>();
        }
        return list;
    }
}