package xyz.yddb.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tk.mybatis.mapper.entity.Example;
import xyz.yddb.dao.DicDao;
import xyz.yddb.dao.OrderDao;
import xyz.yddb.pojo.Order;
import xyz.yddb.service.OrderService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderDao orderDao;
    @Autowired
    private DicDao dicDao;
    private Integer personalNum;
    private Integer personalStart;
    private Integer personalEnd;
    private Integer allNum;
    private Integer allStart;
    private Integer allEnd;

    public void add(Order order) {
        orderDao.insertSelective(order);
    }

    public void lottery(List<Order> orderList, Integer start, Integer end, Integer index) {
        List<Integer> idList = orderList
                .stream()
                .map(Order::getId).collect(Collectors.toList());
        Example example = new Example(Order.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andIn("id", idList);
        Order o = new Order();
        List<Order> collect = orderList
                .stream()
                .filter(order -> order.getMoney().compareTo(new BigDecimal(String.valueOf(personalEnd))) == 0 ||
                        order.getMoney().compareTo(new BigDecimal(String.valueOf(start))) == 0 ||
                        (order.getMoney().compareTo(new BigDecimal(String.valueOf(end))) == -1 &&
                                order.getMoney().compareTo(new BigDecimal(String.valueOf(start))) == 1))
                .collect(Collectors.toList());
        if (collect != null && collect.size() > 0) {
            int i = new Random().nextInt(collect.size());
            Order order = collect.get(i);
            if (index == 1) {
                o.setStatus1(1);
                order.setStatus1(2);
            } else if (index == 2) {
                o.setStatus2(1);
                order.setStatus2(2);
            }
            orderDao.updateByExampleSelective(o, example);
            orderDao.updateByPrimaryKeySelective(order);
        }
    }

    public void personalLottery() {

        List<String> lotteryName = orderDao.findLotteryName(1, getPersonalNum());
        lotteryName.forEach(s -> {
            Example example = new Example(Order.class);
            Example.Criteria criteria = example.createCriteria();
            criteria.andEqualTo("name", s);
            criteria.andEqualTo("status1", 0);
            example.setOrderByClause("create_date ASC");
            PageHelper.startPage(0, getPersonalNum());
            Page<Order> page = (Page<Order>) orderDao.selectByExample(example);
            if (page.getResult().size() == getPersonalNum()) {
                lottery(page.getResult(), getPersonalStart(), getPersonalEnd(), 1);
            }
        });
    }

    public void allLottery() {

        Example example = new Example(Order.class);
        Example.Criteria criteria = example.createCriteria();
        criteria.andEqualTo("status2", 0);
        example.setOrderByClause("create_date ASC");
        PageHelper.startPage(1, getAllNum());
        Page<Order> page = (Page<Order>) orderDao.selectByExample(example);
        if (page.getResult().size() == getAllNum()) {
            lottery(page.getResult(), getAllStart(), getAllEnd(), 2);
        }
    }


    @Override
    public void updateLotterySetting(Map<String, String> map) {
        map.forEach((k, v) -> {
            if (v != null && !v.trim().equals("")) {
                dicDao.update(k, v);
            }
        });
        personalNum = null;
        personalStart = null;
        personalEnd = null;
        allNum = null;
        allStart = null;
        allEnd = null;
    }

    @Override
    public List<Order> findLottery(String name, String phone,Integer index) {
        return orderDao.findLottery(name,phone,index);
    }

    public Integer getPersonalNum() {
        if (personalNum == null) {
            personalNum = Integer.parseInt(dicDao.findOne("personalNum").get("value"));
        }
        return personalNum;
    }

    public Integer getPersonalStart() {
        if (personalStart == null) {
            personalStart = Integer.parseInt(dicDao.findOne("personalStart").get("value"));
        }
        return personalStart;
    }

    public Integer getPersonalEnd() {
        if (personalEnd == null) {
            personalEnd = Integer.parseInt(dicDao.findOne("personalEnd").get("value"));
        }
        return personalEnd;
    }

    public Integer getAllNum() {
        if (allNum == null) {
            allNum = Integer.parseInt(dicDao.findOne("allNum").get("value"));
        }

        return allNum;
    }

    public Integer getAllStart() {
        if (allStart == null) {
            allStart = Integer.parseInt(dicDao.findOne("allStart").get("value"));
        }

        return allStart;
    }

    public Integer getAllEnd() {
        if (allEnd == null) {
            allEnd = Integer.parseInt(dicDao.findOne("allEnd").get("value"));
        }
        return allEnd;
    }

    @Override
    public PageInfo findAll(Order order, Integer pageNum, Integer pageSize) {
        PageHelper.startPage(pageNum, pageSize);
        Example example = new Example(Order.class);
        Example.Criteria criteria = example.createCriteria();
        if (order != null) {
            if (order.getStatus1() != null) {
                criteria.andEqualTo("status1", order.getStatus1());
            }
            if (order.getStatus2() != null) {
                criteria.andEqualTo("status2", order.getStatus2());
            }
        }
        example.setOrderByClause("create_date DESC");
        return new PageInfo<Order>(orderDao.selectByExample(example));
    }
}
