package com.demo.mapper;

import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.Mapper;

import com.demo.pojo.Admin;

import java.util.List;


public interface AdminMapper extends Mapper<Admin>{
    List<Integer> findCityIdsById(Integer id);

    void deleteCityIds(Integer id);

    void saveCityIds(@Param("aId") Integer aId,@Param("ids") Long[] ids);
}