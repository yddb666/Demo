package com.demo.frame;

import com.demo.controller.Controller;
import com.demo.view.AddFrame;
import com.demo.view.BottonPanel;
import com.demo.view.EditFrame;
import com.demo.view.TablePanel;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {
    public MainFrame() {
        //设置标题
        setTitle("课表信息管理");
        //设置位置大小
        setBounds(500, 200, 500, 600);
        //设置空布局
        setLayout(null);
        //设置关闭按钮作用
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Container contentPane = getContentPane();
        //按钮
        BottonPanel bottonPanel = new BottonPanel();
        //编辑
        EditFrame editFrame = new EditFrame();
        contentPane.add(bottonPanel);
        //表格
        TablePanel tablePanel = new TablePanel();
        add(tablePanel, BorderLayout.CENTER);
        //新增
        AddFrame addFrame = new AddFrame();
        Controller controller = new Controller(bottonPanel, editFrame, tablePanel,addFrame);
        //设置窗口不能最大化
        setResizable(false);
        //设置显示
        setVisible(true);

    }


    public static void main(String[] args) {
        new MainFrame();
    }
}
