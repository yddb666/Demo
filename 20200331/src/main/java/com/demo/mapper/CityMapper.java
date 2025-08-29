package com.demo.mapper;

import com.demo.pojo.City;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;


public interface CityMapper extends Mapper<City>{


    List<City> findByAId(Integer id);
}