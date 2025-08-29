package com.hospital.view.controller;

import com.hospital.dao.DataDao;
import com.hospital.model.Drug;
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
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextInputDialog;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * @description: 门诊挂号列表
 */
public class TableRegister {

    @FXML
    private TableView<GHPatient> tableView;
    @FXML
    private Button payment;
    @FXML
    private Button retreat;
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

    private ObservableList<GHPatient> patientDatas = FXCollections.observableArrayList();

    //选择的挂号行
    private String number = "";

    private ViewMain viewMain;

    public ViewMain getViewMain() {
        return viewMain;
    }

    public void setViewMain(ViewMain viewMain) {
        this.viewMain = viewMain;
    }


    //初始化
    public void initialize() {
        patientDatas.clear();
        //设置列
        numberColumn.setCellValueFactory(cellData -> cellData.getValue().numberProperty());
        patientColumn.setCellValueFactory(cellData -> cellData.getValue().patientNameProperty());
        dateColumn.setCellValueFactory(cellData -> cellData.getValue().dateProperty());
        doctorNameColumn.setCellValueFactory(cellData -> cellData.getValue().doctorNameProperty());
        statusColumn.setCellValueFactory(cellData -> cellData.getValue().statusProperty());

        DataDao dataDao = DataDao.getInstance();
        List<Patient> patients = dataDao.getPatientsData();

        List<GHPatient> ghDatas = new ArrayList<>();

        patients.forEach(patient -> {
            GHPatient ghPatient = new GHPatient(patient.getNumber(),
                    patient.getPatientName(), patient.getDate(),
                    patient.getDoctorName(), patient.getStatus());
            ghDatas.add(ghPatient);
        });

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
                        retreat.setVisible(true);
                        payment.setVisible(false);
                    } else if ("已开药".equals(newItem.getStatus())) {
                        retreat.setVisible(false);
                        payment.setVisible(true);
                    } else {
                        retreat.setVisible(false);
                        payment.setVisible(false);
                    }
                }
            }
        });
    }

    @FXML
    public void retreat() {
        if ("".equals(number)) {
            JOptionPane.showMessageDialog(null, "请选择一行进行操作!", "消息提示", JOptionPane.ERROR_MESSAGE);
            return;
        }
        PatientServer patientServer = PatientServer.getInstance();
        Patient patient = patientServer.getPatientByNumber(number);
        patient.setStatus("已退号");
        patientServer.saveRegistered(patient);
        patientDatas.clear();
        initialize();
        number = "";
        JOptionPane.showMessageDialog(null, "退号成功!", "消息提示", JOptionPane.PLAIN_MESSAGE);
    }

    @FXML
    public void exit() {
        viewMain.showTab();
    }

    @FXML
    public void openPayment() {

        Patient patient = PatientServer.getInstance().getPatientByNumber(number);
        //计算要缴费的金额
        double money = 0;
        List<Drug> drugs = patient.getDrugs();
        for (Drug drug : drugs) {
            double price = 0;
            //根据药名称找价格
            List<Drug> drugsData = DataDao.getInstance().getDrugsData();
            for (Drug dr : drugsData) {
                if (dr.getName().equals(drug.getName())){
                    price = dr.getPrice();
                    break;
                }
            }
            money += price * drug.getNum();
        }

        TextInputDialog dialog = new TextInputDialog(money + "");
        dialog.setTitle("缴费");
        dialog.setHeaderText("确认金额");
        dialog.setContentText("缴费金额");
        Optional<String> result = dialog.showAndWait();
        //点击确定按钮
        if (result.isPresent()) {
            patient.setStatus("已缴费");
            PatientServer.getInstance().saveRegistered(patient);
            initialize();
        }
    }
}