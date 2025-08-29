package com.hospital.view.controller;

import com.hospital.dao.DataDao;
import com.hospital.model.Doctor;
import com.hospital.model.Patient;
import com.hospital.service.PatientServer;
import com.hospital.view.ViewMain;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;

import javax.swing.*;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @description:
 * @author: zjt
 * @date: 2019-07-27 21:57
 */
public class PatientController {

    @FXML
    private TextField patientName;
    @FXML
    private ComboBox combobox;
    @FXML
    private TextField departmentName;
    @FXML
    private TextField age;
    @FXML
    private TextField sex;
    @FXML
    private TextField ceco;
    @FXML
    private TextField initMoney;
    @FXML
    private TextField number;

    private String doctorName;

    private ViewMain viewMain;

    public ViewMain getViewMain() {
        return viewMain;
    }

    public void setViewMain(ViewMain viewMain) {
        this.viewMain = viewMain;
    }

    //初始化
    @FXML
    public void initialize() {
        number.setText(System.currentTimeMillis() + "");

        //初始化医生 和 科室
        DataDao dataDao = DataDao.getInstance();
        List<Doctor> doctors = dataDao.getDoctorData();

        List<String> doctorNames = new ArrayList<>();
        //科室和医生是一对多
        doctors.forEach(doctor -> {
            doctorNames.add(doctor.getName());
        });
        combobox.getItems().addAll(doctorNames);
        //监听选择事件
        combobox.getSelectionModel().selectedItemProperty().addListener(new ChangeListener() {
            @Override
            public void changed(ObservableValue observable, Object oldValue, Object newValue) {
                DataDao dataDao = DataDao.getInstance();
                List<Doctor> doctors = dataDao.getDoctorData();
                if (!"".equals(newValue)) {
                    for (Doctor doctor : doctors) {
                        if (newValue.equals(doctor.getName())) {
                            departmentName.setText(doctor.getDepartment());
                            doctorName = String.valueOf(newValue);
                            break;
                        }
                    }

                }
            }
        });
    }


    //确定保存
    @FXML
    public void determine() {
        Patient patient = new Patient();
        patient.setAge(age.getText());
        patient.setCeco(ceco.getText());
        patient.setDate(new Date());
        patient.setDepartmentName(departmentName.getText());
        patient.setNumber(number.getText());
        patient.setSex(sex.getText());
        patient.setStatus("已挂号");
        patient.setPatientName(patientName.getText());
        patient.setInitMoney(Double.parseDouble(initMoney.getText()));
        patient.setDoctorName(doctorName);

        PatientServer patientServer = PatientServer.getInstance();
        patientServer.saveRegistered(patient);
        JOptionPane.showMessageDialog(null, "挂号成功!", "消息提示", JOptionPane.PLAIN_MESSAGE);
        viewMain.showTab();
    }

    @FXML
    public void dropPage() {
        viewMain.showTab();
    }
}