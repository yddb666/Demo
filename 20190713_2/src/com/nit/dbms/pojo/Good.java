package com.nit.dbms.pojo;

/**
 * @author yindadaibiao
 * @date 2019-07-15
 */
//耗材
public class Good {
    private Integer g_no;//耗材序号
    private String g_name;//耗材名称
    private Integer g_stock;//库存
    private Integer g_id;//耗材编号

    public Integer getG_no() {
        return g_no;
    }

    public void setG_no(Integer g_no) {
        this.g_no = g_no;
    }

    public String getG_name() {
        return g_name;
    }

    public void setG_name(String g_name) {
        this.g_name = g_name;
    }

    public Integer getG_stock() {
        return g_stock;
    }

    public void setG_stock(Integer g_stock) {
        this.g_stock = g_stock;
    }

    public Integer getG_id() {
        return g_id;
    }

    public void setG_id(Integer g_id) {
        this.g_id = g_id;
    }
}
