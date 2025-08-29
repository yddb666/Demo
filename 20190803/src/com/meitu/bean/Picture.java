package com.meitu.bean;

/**
 * @author yindadaibiao
 * @date 2019-08-08
 */
public class Picture {
    private Integer pid;
    private String pname;
    private String ppath;
    private Integer cid;
    private Integer praise;
    private String pdisplay;
    private Integer uid;

    public Integer getPid() {
        return pid;
    }

    public void setPid(Integer pid) {
        this.pid = pid;
    }

    public String getPname() {
        return pname;
    }

    public void setPname(String pname) {
        this.pname = pname;
    }

    public String getPpath() {
        return ppath;
    }

    public void setPpath(String ppath) {
        this.ppath = ppath;
    }

    public Integer getCid() {
        return cid;
    }

    public void setCid(Integer cid) {
        this.cid = cid;
    }

    public Integer getPraise() {
        return praise;
    }

    public void setPraise(Integer praise) {
        this.praise = praise;
    }

    public String getPdisplay() {
        return pdisplay;
    }

    public void setPdisplay(String pdisplay) {
        this.pdisplay = pdisplay;
    }

    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }
}
