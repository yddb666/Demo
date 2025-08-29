package com.demo.test03;

import java.util.Scanner;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class People extends Player {
    public People() {
        this.name = "人";
    }



    @Override
    public int punch() {
        System.out.println("请输入人出拳:");
        return new Scanner(System.in).nextInt();
    }
}
