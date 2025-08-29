package xyz.yddb.dao;

import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import tk.mybatis.mapper.common.Mapper;
import xyz.yddb.pojo.Order;

import java.util.List;

public interface OrderDao extends Mapper<Order> {
    @Select("select name from t_order where status#{statusIndex} = 0 GROUP BY `name` HAVING COUNT(name) >= #{num}")
    List<String> findLotteryName(@Param("statusIndex") Integer statusIndex, @Param("num") Integer num);

    @Select("select * from t_order where name = #{name} and phone = #{phone} and status#{index} = 2 ")
    List<Order> findLottery(@Param("name")String name, @Param("phone")String phone, @Param("index")Integer index);
}
