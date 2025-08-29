package com.hospital.view.controller;

import com.hospital.dao.DataDao;
import com.hospital.model.Drug;
import com.hospital.model.Patient;
import com.hospital.service.PatientServer;
import com.hospital.view.ViewMain;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

/**
 * @description: 医生开药
 */
public class TreatmentController {

    @FXML
    private Label patientName;
    @FXML
    private TextArea suggestion;
    @FXML
    private ScrollPane scrollPane;

    //保存增加的药品
    private Pane pane;

    private ViewMain viewMain;

    public ViewMain getViewMain() {
        return viewMain;
    }

    public void setViewMain(ViewMain viewMain) {
        this.viewMain = viewMain;
    }


    public void initialize() {
        patientName.setText(ViewMain.patient.getPatientName());
        pane = new Pane();
    }

    @FXML
    public void exit() {
        viewMain.showDoctorList(ViewMain.doctorName);
    }

    //添加药品
    @FXML
    public void addDrugs() {

        HBox hBox = new HBox();
        Label label = new Label();
        label.setText("药品名");
        ComboBox comboBox = new ComboBox();
        List<Drug> drugs = DataDao.getInstance().getDrugsData();
        List<String> drugNames = new ArrayList<>();
        for (Drug drug : drugs) {
            drugNames.add(drug.getName());
        }
        //设置药品名
        comboBox.getItems().addAll(drugNames);

        Label numLabel = new Label();
        numLabel.setText("数量");
        numLabel.setMaxWidth(50);
        TextField num = new TextField();
        num.setMaxWidth(50);
        Label sugg = new Label();
        sugg.setMaxWidth(30);
        sugg.setText("建议");
        TextField suggText = new TextField();
        suggText.setMaxWidth(85);
        hBox.getChildren().addAll(label, comboBox, numLabel, num, sugg, suggText);
        hBox.setLayoutY(pane.getChildren().size() * 30);
        pane.getChildren().add(hBox);
        scrollPane.setContent(pane);
    }

    //保存门诊
    @FXML
    public void save() {
        Patient patient = ViewMain.patient;
        patient.setSuggestion(suggestion.getText());

        ObservableList<Node> children = pane.getChildren();
        List<Drug> drugs = new ArrayList<>();
        for (Node child : children) {
            HBox hBox = (HBox) child;
            ObservableList<Node> hBoxChildren = hBox.getChildren();
            Drug drug = new Drug();
            //选择的药品
            ComboBox comboBox = (ComboBox) hBoxChildren.get(1);
            if (comboBox.getValue() == null) {
                JOptionPane.showMessageDialog(null, "药品名为空!", "消息提示", JOptionPane.ERROR_MESSAGE);
                return;
            } else {
                drug.setName(comboBox.getValue() + "");
            }

            //选择的数量
            TextField numField = (TextField) hBox.getChildren().get(3);
            //判断是否位数字
            try {
                drug.setNum(Integer.valueOf(numField.getText()));
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "数量有误!", "消息提示", JOptionPane.ERROR_MESSAGE);
                return;
            }

            TextField suggField = (TextField) hBox.getChildren().get(5);
            drug.setSuggestion(suggField.getText());
            drugs.add(drug);
        }

        patient.setDrugs(drugs);
        //持久化到文件
        patient.setStatus("已开药");
        PatientServer.getInstance().saveRegistered(patient);
        JOptionPane.showMessageDialog(null, "门诊成功", "消息提示", JOptionPane.PLAIN_MESSAGE);
        viewMain.showDoctorList(ViewMain.doctorName);
    }

}