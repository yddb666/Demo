package com.demo.test02;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Rectangle implements Computerable {
    private int width;
    private int height;

    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void getArea() {
        System.out.println("图形面积为:"+(width*height));
    }
}
