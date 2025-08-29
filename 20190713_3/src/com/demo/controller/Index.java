package com.demo.controller;

import com.demo.frame.ListFrame;
import com.demo.frame.LoginFrame;
import com.demo.frame.MainFrame;

/**
 * @author yindadaibiao
 * @date 2019-07-14
 */
public class Index {
    public static void main(String[] args) {
        LoginFrame loginFrame = new LoginFrame();
        ListFrame listFrame = new ListFrame();
        MainFrame kcFrame = new MainFrame("课程管理");
        MainFrame cjFrame = new MainFrame("成绩管理");
       Controller controller = new Controller(loginFrame,listFrame,kcFrame,cjFrame);
    }
}
