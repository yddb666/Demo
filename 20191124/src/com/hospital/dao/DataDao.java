package com.hospital.dao;

import com.alibaba.fastjson.JSON;
import com.hospital.model.Doctor;
import com.hospital.model.Drug;
import com.hospital.model.Patient;
import com.hospital.model.User;
import com.hospital.utils.FileUtil;

import java.io.File;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @description: 数据源
 */
public class DataDao implements Serializable {

    private static DataDao dataDao = new DataDao();

    //用户
    private String userPath = "";
    private FileUtil<User> userFileUtil;
    private List<User> users = new ArrayList<User>();

    //医生数据
    private String doctorPath = "";
    private FileUtil<Doctor> doctorFileUtil;
    private List<Doctor> doctors = new ArrayList<Doctor>();

    //病人数据
    private String patientPath = "";
    private FileUtil<Patient> patientFileUtil;
    private List<Patient> patients = new ArrayList<Patient>();

    //药品数据
    private String drugPath = "";
    private FileUtil<Drug> drugFileUtil;
    private List<Drug> drugs = new ArrayList<Drug>();

    //初始化数据
    {
        System.out.println("开始初始化数据");
        try {

            String projectDir = "D:\\IdeaProject\\Demo\\20191124\\db\\";

            //用户数据
            userPath = projectDir + "users.txt";
            userFileUtil = new FileUtil<>(userPath, User.class);
            users = userFileUtil.readDataToFile();

            //医生数据
            doctorPath = projectDir + "doctors.txt";
            doctorFileUtil = new FileUtil<>(doctorPath, Doctor.class);
            doctors = doctorFileUtil.readDataToFile();

            //挂号（病人）数据
            patientPath = projectDir + "patients.txt";
            patientFileUtil = new FileUtil<>(patientPath, Patient.class);
            patients = patientFileUtil.readDataToFile();

            //药品数据
            drugPath = projectDir + "drugs.txt";
            drugFileUtil = new FileUtil<>(drugPath, Drug.class);
            drugs = drugFileUtil.readDataToFile();

            System.out.println("初始化数据完成");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //单例模式
    private DataDao() {
    }


    public static DataDao getInstance() {
        return dataDao;
    }

    //获取用户数据
    public List<User> getUserData() {
        return users;
    }

    //增加用户数据
    public void saveUserData(User user) {
        users.add(user);
        userFileUtil.saveDataToFile(JSON.toJSONString(users));
    }

    //获取医生数据
    public List<Doctor> getDoctorData() {
        return doctors;
    }

    //病人数据
    public void savePatient(Patient patient) {
        patients.add(patient);
        patientFileUtil.saveDataToFile(JSON.toJSONString(patients));
    }

    //病人数据
    public List<Patient> getPatientsData() {
        return patients;
    }


    //药品数据
    public List<Drug> getDrugsData() {
        return drugs;
    }

    //刷新所有数据
    public void refresh() {
        userFileUtil.saveDataToFile(JSON.toJSONString(users));
        doctorFileUtil.saveDataToFile(JSON.toJSONString(doctors));
        patientFileUtil.saveDataToFile(JSON.toJSONString(patients));

        patients = getPatientsData();
        users = getUserData();
        doctors = getDoctorData();
        drugs = getDrugsData();
    }


}