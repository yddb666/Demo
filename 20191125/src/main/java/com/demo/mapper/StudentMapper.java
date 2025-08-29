package com.demo.mapper;

import com.demo.pojo.Student;
import org.apache.ibatis.annotations.Select;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;
import java.util.Map;


/**
 * StudentMapper 数据访问接口
 *
 * @version 1.0
 * @date 2019-11-25 16:36:28
 */
public interface StudentMapper extends Mapper<Student> {

    @Select("select id ,name text from tb_student")
    List<Map<String,String>> findStudentList();

}