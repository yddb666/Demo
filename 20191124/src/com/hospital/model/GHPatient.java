package com.hospital.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @description: 表格的一行
 */
public class GHPatient {

    private StringProperty number, patientName, date, doctorName, status;

    public String getNumber() {
        return number.get();
    }

    public StringProperty numberProperty() {
        return number;
    }

    public void setNumber(String number) {
        this.number.set(number);
    }

    public String getPatientName() {
        return patientName.get();
    }

    public StringProperty patientNameProperty() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName.set(patientName);
    }

    public String getDate() {
        return date.get();
    }

    public StringProperty dateProperty() {
        return date;
    }

    public void setDate(String date) {
        this.date.set(date);
    }

    public String getDoctorName() {
        return doctorName.get();
    }

    public StringProperty doctorNameProperty() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName.set(doctorName);
    }

    public String getStatus() {
        return status.get();
    }

    public StringProperty statusProperty() {
        return status;
    }

    public void setStatus(String status) {
        this.status.set(status);
    }


    public GHPatient(String number, String patientName, Date date, String doctorName, String status) {

        this.number = new SimpleStringProperty(number);
        this.patientName = new SimpleStringProperty(patientName);
        //装换date格式
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        this.date = new SimpleStringProperty(format.format(date));
        this.doctorName = new SimpleStringProperty(doctorName);
        this.status = new SimpleStringProperty(status);

    }

    @Override
    public String toString() {
        return "GHPatient{" +
                "number=" + number +
                ", patientName=" + patientName +
                ", date=" + date +
                ", doctorName=" + doctorName +
                ", status=" + status +
                '}';
    }
}