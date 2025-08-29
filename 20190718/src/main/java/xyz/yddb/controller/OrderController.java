package xyz.yddb.controller;

import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;
import xyz.yddb.pojo.Order;
import xyz.yddb.service.OrderService;

import java.util.Date;
import java.util.List;
import java.util.Map;

/**
 * @author yindadaibiao
 * @date 2019-07-18
 */
@Controller
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @RequestMapping("/add")
    public String add(Order order) {
        order.setCreateDate(new Date());
        orderService.add(order);
        return "redirect:/order/list/1/15";
    }


    @RequestMapping("/list/{pageNum}/{pageSize}")
    public ModelAndView list(Order order, @PathVariable Integer pageNum, @PathVariable Integer pageSize) {
        ModelAndView modelAndView = new ModelAndView();
        PageInfo pageInfo = orderService.findAll(order, pageNum, pageSize);
        modelAndView.addObject("pageInfo", pageInfo);
        modelAndView.setViewName("order-list");
        modelAndView.addObject("menuId", "order");
        return modelAndView;
    }


    @RequestMapping("/updateLotterySetting")
    public String updateLotterySetting(@RequestParam Map<String, String> map) {
        orderService.updateLotterySetting(map);
        return "redirect:toLotterySetting";
    }

    @RequestMapping("/toLotterySetting")
    public ModelAndView toLotterySetting() {
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("lottery-setting");
        modelAndView.addObject("personalNum", orderService.getPersonalNum());
        modelAndView.addObject("personalStart", orderService.getPersonalStart());
        modelAndView.addObject("personalEnd", orderService.getPersonalEnd());
        modelAndView.addObject("allNum", orderService.getAllNum());
        modelAndView.addObject("allStart", orderService.getAllStart());
        modelAndView.addObject("allEnd", orderService.getAllEnd());
        return modelAndView;
    }

    @RequestMapping("/findLottery")
    public ModelAndView findLottery(String name, String phone) {
        List<Order> list1 = orderService.findLottery(name, phone,1);
        List<Order> list2 = orderService.findLottery(name, phone,2);
        ModelAndView modelAndView = new ModelAndView();
        modelAndView.setViewName("findLottery");
        modelAndView.addObject("list1", list1);
        modelAndView.addObject("list2", list2);
        return modelAndView;
    }
}
