package com.hospital.view;

import com.hospital.model.Patient;
import com.hospital.view.controller.DoctorController;
import com.hospital.view.controller.LoginController;
import com.hospital.view.controller.PatientController;
import com.hospital.view.controller.TabController;
import com.hospital.view.controller.TableRegister;
import com.hospital.view.controller.TreatmentController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * @description: 总控制器
 */
public class ViewMain extends Application {

    public static Stage primaryStage; // 主界面stage

    public static String doctorName;

    public static Patient patient;


    public void run(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        showLogin(primaryStage);
    }

    public void showLogin(Stage primaryStage) {
        try {
            //加载javafx界面
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("Login.fxml"));

            // 展示窗口
            primaryStage.setTitle("医院管理系统");
            primaryStage.setScene(new Scene(loader.load()));
            primaryStage.setResizable(false);
            primaryStage.getIcons().add(new Image(
                    getClass().getResourceAsStream("/img/icon.jpg")));
            primaryStage.show();


            LoginController controller = loader.getController();
            controller.setViewMain(this);

            this.primaryStage = primaryStage;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void showPatient() {
        try {

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("Patient.fxml"));

            Scene scene = new Scene(loader.load());
            primaryStage.close();
            primaryStage.setScene(scene);
            primaryStage.show();

            PatientController controller = loader.getController();
            controller.setViewMain(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //展示功能界面
    public void showTab() {
        try {

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("Tab.fxml"));

            Scene scene = new Scene(loader.load());
            primaryStage.close();
            primaryStage.setScene(scene);
            primaryStage.show();

            TabController controller = loader.getController();
            controller.setViewMain(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //展示门诊挂号
    public void showTableRegister() {
        try {

            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("TableRegister.fxml"));

            Scene scene = new Scene(loader.load());
            primaryStage.close();
            primaryStage.setScene(scene);
            primaryStage.show();

            TableRegister controller = loader.getController();
            controller.setViewMain(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //展示医生诊断列表
    public void showDoctorList(String name) {
        try {
            doctorName = name;
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("Doctor.fxml"));

            Scene scene = new Scene(loader.load());
            primaryStage.close();
            primaryStage.setScene(scene);
            primaryStage.show();
            DoctorController controller = loader.getController();
            controller.setViewMain(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //展示医生诊断页面
    public void showTreatment(Patient patient) {
        try {
            this.patient = patient;
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(getClass().getResource("Treatment.fxml"));
            Scene scene = new Scene(loader.load());
            primaryStage.close();
            primaryStage.setScene(scene);
            primaryStage.show();
            TreatmentController controller = loader.getController();
            controller.setViewMain(this);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}