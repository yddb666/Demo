package com.nit.dbms.pojo;

/**
 * @author yindadaibiao
 * @date 2019-07-15
 */
//员工人
public class Worker {
    private Integer w_no;//员工序号
    private String w_id;//员工编号
    private String w_name;//员工姓名
    private Integer w_sexy;//员工性别
    private Integer w_s;//员工密码
    private Integer w_tele;//员工电话
    private String w_department;//员工部门

    public Integer getW_no() {
        return w_no;
    }

    public void setW_no(Integer w_no) {
        this.w_no = w_no;
    }

    public String getW_id() {
        return w_id;
    }

    public void setW_id(String w_id) {
        this.w_id = w_id;
    }

    public String getW_name() {
        return w_name;
    }

    public void setW_name(String w_name) {
        this.w_name = w_name;
    }

    public Integer getW_sexy() {
        return w_sexy;
    }

    public void setW_sexy(Integer w_sexy) {
        this.w_sexy = w_sexy;
    }

    public Integer getW_s() {
        return w_s;
    }

    public void setW_s(Integer w_s) {
        this.w_s = w_s;
    }

    public Integer getW_tele() {
        return w_tele;
    }

    public void setW_tele(Integer w_tele) {
        this.w_tele = w_tele;
    }

    public String getW_department() {
        return w_department;
    }

    public void setW_department(String w_department) {
        this.w_department = w_department;
    }
}
