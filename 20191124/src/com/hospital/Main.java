package com.hospital;

import com.hospital.dao.DataDao;
import com.hospital.view.ViewMain;

/**
 * @description: 运行的主界面
 * @author:
 * @date: 2019-07-25 22:28
 */
public class Main {


    public static void main(String[] args) {
        //数据加载
        DataDao.getInstance().refresh();
        ViewMain viewController = new ViewMain();
        viewController.run(args);
    }

}
