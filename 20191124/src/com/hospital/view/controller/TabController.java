package com.hospital.view.controller;

import com.hospital.view.ViewMain;
import javafx.fxml.FXML;

/**
 * @description:
 */
public class TabController {

    private ViewMain viewMain;

    public ViewMain getViewMain() {
        return viewMain;
    }

    public void setViewMain(ViewMain viewMain) {
        this.viewMain = viewMain;
    }

    //门诊挂号
    @FXML
    public void goToPatient() {
        viewMain.showPatient();
    }

    //挂号列表
    @FXML
    public void goToList() {
        viewMain.showTableRegister();
    }

    @FXML
    public void exit() {
        viewMain.showLogin(ViewMain.primaryStage);
    }

}