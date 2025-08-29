package com.demo.test03;

import java.util.Scanner;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Test03 {
    public static void main(String[] args) {
        System.out.println("-- 欢迎进入游戏世界 --");
        System.out.println("********* 猜拳,开始 *********");
        System.out.println("出拳规则:1.剪刀 2.石头 3.布");
        System.out.println("要开始吗?(y/n)");
        String next = new Scanner(System.in).next();
        if ("y".equals(next)){
            People people = new People();
            Crab crab = new Crab();
            Computer computer = new Computer();
            Referee referee = new Referee();
            referee.judgment(people,crab);
            referee.judgment(computer,crab);
            referee.judgment(people,computer);
        }
    }
}
