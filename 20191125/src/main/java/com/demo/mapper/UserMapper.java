package com.demo.mapper;

import com.demo.pojo.User;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;

/**
 * @author yindadaibiao
 * @date 2019-11-28
 */
public interface UserMapper extends Mapper<User> {
    @Select("select * from tb_user where name = #{name}")
    List<User> findByName(String name);
    @Select("select * from tb_user where name = #{name} and password = #{password}")
    List<User> findByNameAndPassword(@Param(value="name") String name,@Param(value="password")  String password);
}
