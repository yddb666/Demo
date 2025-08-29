package com.demo.test03;

import java.util.Random;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Computer extends Player {


    public Computer() {
        this.name = "电脑";
    }

    @Override
    public int punch() {
        return new Random().nextInt(3)+1;
    }
}
