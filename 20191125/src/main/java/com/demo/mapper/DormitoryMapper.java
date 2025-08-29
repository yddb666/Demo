package com.demo.mapper;

import com.demo.pojo.Dormitory;
import org.apache.ibatis.annotations.Select;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;
import java.util.Map;


/**
 * DormitoryMapper 数据访问接口
 * @date 2019-11-25 16:36:28
 * @version 1.0
 */
public interface DormitoryMapper extends Mapper<Dormitory>{

    @Select("select id ,name text from tb_dormitory")
    List<Map<String,String>> findDormitoryList();

}