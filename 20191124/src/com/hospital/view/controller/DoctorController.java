package com.hospital.view.controller;

import com.hospital.dao.DataDao;
import com.hospital.model.GHPatient;
import com.hospital.model.Patient;
import com.hospital.service.PatientServer;
import com.hospital.view.ViewMain;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import javax.swing.*;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * @description:
 * @author: zjt
 * @date: 2019-07-28 20:05
 */
public class DoctorController {

    @FXML
    private TableView<GHPatient> tableView;
    //对应table中的每一列
    @FXML
    private TableColumn<GHPatient, String> statusColumn;
    @FXML
    private TableColumn<GHPatient, String> doctorNameColumn;
    @FXML
    private TableColumn<GHPatient, String> dateColumn;
    @FXML
    private TableColumn<GHPatient, String> patientColumn;
    @FXML
    private TableColumn<GHPatient, String> numberColumn;

    @FXML
    private Button drug;

    @FXML
    private DatePicker dateStart;
    @FXML
    private DatePicker dateEnd;

    private ObservableList<GHPatient> patientDatas = FXCollections.observableArrayList();

    private String number;

    @FXML
    private Label doctorNameLabel;

    private ViewMain viewMain;


    public ViewMain getViewMain() {
        return viewMain;
    }

    public void setViewMain(ViewMain viewMain) {
        this.viewMain = viewMain;
    }

    public void initialize() {
        //设置列
        numberColumn.setCellValueFactory(cellData -> cellData.getValue().numberProperty());
        patientColumn.setCellValueFactory(cellData -> cellData.getValue().patientNameProperty());
        dateColumn.setCellValueFactory(cellData -> cellData.getValue().dateProperty());
        doctorNameColumn.setCellValueFactory(cellData -> cellData.getValue().doctorNameProperty());
        statusColumn.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

        PatientServer patientServer = PatientServer.getInstance();
        List<Patient> patients = patientServer.getPatientsByOption(ViewMain.doctorName, null, null);

        List<GHPatient> ghDatas = new ArrayList<>();

        patients.forEach(patient -> {
            GHPatient ghPatient = new GHPatient(patient.getNumber(),
                    patient.getPatientName(), patient.getDate(),
                    patient.getDoctorName(), patient.getStatus());
            ghDatas.add(ghPatient);
        });

        //设置label
        doctorNameLabel.setText(ViewMain.doctorName);

        patientDatas.addAll(ghDatas);
        tableView.setItems(patientDatas);

        //绑定监听事件
        tableView.getSelectionModel().selectedItemProperty().addListener(new ChangeListener<GHPatient>() {
            @Override
            public void changed(
                    ObservableValue<? extends GHPatient> observableValue,
                    GHPatient oldItem, GHPatient newItem) {
                if (newItem != null) {
                    number = newItem.getNumber();
                    if ("已挂号".equals(newItem.getStatus())) {
                        drug.setVisible(true);
                    } else {
                        drug.setVisible(false);
                    }
                }
            }
        });
    }

    //看病界面
    @FXML
    public void opendrug() {
        Patient patient = PatientServer.getInstance().getPatientByNumber(number);
        viewMain.showTreatment(patient);
    }

    @FXML
    public void reload() {

        if (dateStart.getValue() == null || dateEnd.getValue() == null) {
            JOptionPane.showMessageDialog(null, "请填写完整时间段!", "消息提示", JOptionPane.ERROR_MESSAGE);
            return;
        }

        //转为date类型
        Date beg = Date.from(dateStart.getValue().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());
        Date end = Date.from(dateEnd.getValue().atStartOfDay().atZone(ZoneId.systemDefault()).toInstant());

        DataDao.getInstance().refresh();
        patientDatas.clear();
        PatientServer patientServer = PatientServer.getInstance();
        List<Patient> patients = patientServer.getPatientsByOption(ViewMain.doctorName, beg, end);
        List<GHPatient> ghDatas = new ArrayList<>();
        patients.forEach(patient -> {
            GHPatient ghPatient = new GHPatient(patient.getNumber(),
                    patient.getPatientName(), patient.getDate(),
                    patient.getDoctorName(), patient.getStatus());
            ghDatas.add(ghPatient);
        });
        //设置label
        doctorNameLabel.setText(ViewMain.doctorName);

        patientDatas.addAll(ghDatas);
        tableView.setItems(patientDatas);
    }

    @FXML
    public void exit(){
        viewMain.showLogin(ViewMain.primaryStage);
    }


}