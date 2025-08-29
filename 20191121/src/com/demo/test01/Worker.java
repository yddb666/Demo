package com.demo.test01;

/**
 * @author yindadaibiao
 * @date 2019-11-21
 */
public class Worker {
    private String name;
    private Integer id;
    private String department;
    private Double wage;

    public Worker() {
    }

    public Worker(String name, Integer id, Double wage, String department) {
        this.name = name;
        this.id = id;
        this.wage = wage;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getWage() {
        return wage;
    }

    public void setWage(Double wage) {
        this.wage = wage;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }
    public void display(){
        System.out.println("工号:"+id+",姓名:"+name+",部门:"+department+",薪资:"+wage);
    }
}
