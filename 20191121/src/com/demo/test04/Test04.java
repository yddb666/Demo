package com.demo.test04;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Test04 {
    public static void main(String[] args) {
        Bank bank = new Bank();
        bank.withDraw(100);
        try {
            bank.withDraw(1000000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
            e.printStackTrace();
        }
    }
}
