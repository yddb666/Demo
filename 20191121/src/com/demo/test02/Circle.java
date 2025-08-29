package com.demo.test02;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Circle implements Computerable {
    private int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public void getArea() {
        System.out.println("图形面积为:"+(radius*radius*3.14));
    }
}
