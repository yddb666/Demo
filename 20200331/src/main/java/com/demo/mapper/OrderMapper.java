package com.demo.mapper;

import com.demo.pojo.Order;
import org.apache.ibatis.annotations.Param;
import tk.mybatis.mapper.common.Mapper;

import java.util.List;
import java.util.Map;


public interface OrderMapper extends Mapper<Order>{
    List<Map<String, Object>> findCountByStartDateAndEndDateAndIds(@Param("order") Order order,@Param("ids") List<Integer> ids);

    List<Map<String, Object>> findSumAmountByStartDateAndEndDateAndIds(@Param("order") Order order,@Param("ids")  List<Integer> cityIds);
}