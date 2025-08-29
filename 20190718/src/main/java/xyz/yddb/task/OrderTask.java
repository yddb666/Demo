package xyz.yddb.task;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import xyz.yddb.service.OrderService;

/**
 * @author yindadaibiao
 * @date 2019-07-19
 */
@Component
public class OrderTask {
    @Autowired
    private OrderService orderService;

    @Scheduled(cron = "0/5 * * * * *")
    public void allLottery() {
        orderService.personalLottery();
        orderService.allLottery();
    }

}
