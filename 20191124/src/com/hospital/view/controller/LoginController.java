package com.hospital.view.controller;

import com.hospital.model.User;
import com.hospital.service.UserService;
import com.hospital.view.ViewMain;
import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

/**
 * @description:
 * @author: zjt
 * @date: 2019-07-25 22:34
 */
public class LoginController {

    private ViewMain viewMain;

    public ViewMain getViewMain() {
        return viewMain;
    }

    public void setViewMain(ViewMain viewMain) {
        this.viewMain = viewMain;
    }

    @FXML
    private CheckBox checkbox;
    @FXML
    private Label errmsg;
    @FXML
    private TextField textField;
    @FXML
    private PasswordField passwordField;


    //判断是否选中医生
    @FXML
    private void changeSelected() {
        boolean selected = checkbox.isSelected();
    }

    @FXML
    private void login() {

        String account = textField.getText();
        String password = passwordField.getText();

        //查找符合条件的密码
        UserService userService = UserService.getInstance();
        User user = userService.checkUser(account, password, checkbox);

        if (user == null) {
            errmsg.setText("请检查账号或密码错误");
        } else {
            errmsg.setText("登录成功 加载中...");
            //判断是否为医生
            if (user.isDoctor()) {
                viewMain.showDoctorList(user.getAccount());
            } else {
                viewMain.showTab();
            }

        }

    }

}