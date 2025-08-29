package xyz.yddb.service;

import com.github.pagehelper.PageInfo;
import xyz.yddb.pojo.Order;

import java.util.List;
import java.util.Map;

public interface OrderService {
    void add(Order order);

    void personalLottery();

    void allLottery();


    PageInfo findAll(Order order, Integer pageNum, Integer pageSize);

    Integer getPersonalNum() ;
    Integer getPersonalStart() ;
    Integer getPersonalEnd() ;
    Integer getAllNum() ;
    Integer getAllStart() ;
    Integer getAllEnd() ;

    void updateLotterySetting(Map<String, String> map);

    List<Order> findLottery(String name, String phone,Integer index);
}
