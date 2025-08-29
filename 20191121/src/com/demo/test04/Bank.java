package com.demo.test04;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Bank {
    private int balance = 10000;

    public void withDraw(int amount) {
        if (amount<=balance){
            balance= balance-amount;
            System.out.println("取款成功!取款金额:"+amount+",余额:"+(balance-amount));
        }else {
            throw  new RuntimeException("取款失败!余额不足!");
        }
    }
}
