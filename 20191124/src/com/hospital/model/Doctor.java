package com.hospital.model;

/**
 * @description: 医生
 */
public class Doctor {
    private String name;
    //所属的科室名称
    private String department;

    //收入
    private double inCome;

    @Override
    public String toString() {
        return "Doctor{" +
                "name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", inCome=" + inCome +
                '}';
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getInCome() {
        return inCome;
    }

    public void setInCome(double inCome) {
        this.inCome = inCome;
    }

}