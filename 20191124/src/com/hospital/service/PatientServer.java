package com.hospital.service;

import com.hospital.dao.DataDao;
import com.hospital.model.Patient;

import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @description: 病人
 */
public class PatientServer {

    private static PatientServer patientServer = new PatientServer();

    public static PatientServer getInstance() {
        return patientServer;
    }

    private PatientServer() {
    }

    //保存病人（挂号/门诊）
    public void saveRegistered(Patient patient) {
        DataDao dataDao = DataDao.getInstance();
        List<Patient> patients = dataDao.getPatientsData();

        //根据时间戳判断是否重复 重复则覆盖
        Iterator<Patient> iterator = patients.iterator();
        while (iterator.hasNext()) {
            Patient p = iterator.next();
            if (patient.getNumber().equals(p.getNumber())) {
                iterator.remove();
            }
        }
        patients.add(patient);
        //刷新数据
        dataDao.refresh();
    }

    //number 是唯一的  所以 根据number来取patient
    public Patient getPatientByNumber(String number) {
        DataDao dataDao = DataDao.getInstance();
        List<Patient> patientsData = dataDao.getPatientsData();
        for (Patient patient : patientsData) {
            if (number.equals(patient.getNumber())) {
                return patient;
            }
        }
        return null;
    }

    //根据条件获取
    public List<Patient> getPatientsByOption(String name, Date begDate, Date endDate) {
        DataDao dataDao = DataDao.getInstance();
        dataDao.refresh();
        List<Patient> patientsData = dataDao.getPatientsData();
        List<Patient> patients = null;
        if (begDate != null) {
            patients = patientsData.stream().filter(patient ->
                    patient.getDoctorName().equals(name)
            ).filter(patient -> begDate.getTime() <= patient.getDate().getTime())
                    .filter(patient -> endDate.getTime() >= patient.getDate().getTime())
                    .collect(Collectors.toList());
        } else {
            patients = patientsData.stream().filter(patient ->
                    patient.getDoctorName().equals(name)
            ).collect(Collectors.toList());
        }
        return patients;
    }
}