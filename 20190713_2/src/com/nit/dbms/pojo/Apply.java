package com.nit.dbms.pojo;

/**
 * @author yindadaibiao
 * @date 2019-07-15
 */
//申请单
public class Apply {
    private Integer a_no;//领用编号
    private Integer g_no;//耗材序号
    private Integer w_no;//员工序号
    private Integer m_no;//管理人序号
    private Integer a_number;//领用数
    private String a_a;//领用申请

    public Integer getA_no() {
        return a_no;
    }

    public void setA_no(Integer a_no) {
        this.a_no = a_no;
    }

    public Integer getG_no() {
        return g_no;
    }

    public void setG_no(Integer g_no) {
        this.g_no = g_no;
    }

    public Integer getW_no() {
        return w_no;
    }

    public void setW_no(Integer w_no) {
        this.w_no = w_no;
    }

    public Integer getM_no() {
        return m_no;
    }

    public void setM_no(Integer m_no) {
        this.m_no = m_no;
    }

    public Integer getA_number() {
        return a_number;
    }

    public void setA_number(Integer a_number) {
        this.a_number = a_number;
    }

    public String getA_a() {
        return a_a;
    }

    public void setA_a(String a_a) {
        this.a_a = a_a;
    }
}
