package com.meitu.bean;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * @author yindadaibiao
 * @date 2019-08-06
 */
public class Notice {
    private Integer nid;
    private String nname;
    private String ncontent;
    private Date ntime;
    private Integer nstate;

    public Notice() {
    }

    public Integer getNid() {
        return nid;
    }

    public void setNid(Integer nid) {
        this.nid = nid;
    }

    public String getNname() {
        return nname;
    }

    public void setNname(String nname) {
        this.nname = nname;
    }

    public String getNcontent() {
        return ncontent;
    }

    public void setNcontent(String ncontent) {
        this.ncontent = ncontent;
    }

    public Date getNtime() {
        return ntime;
    }

    public void setNtime(String ntime) {
        DateFormat format1 = new SimpleDateFormat("yyyy-MM-dd");
        try {
            this.ntime = format1.parse(ntime);
        } catch (ParseException e) {
            e.printStackTrace();
        }
    }

    public void setNtime(Date ntime) {
        this.ntime = ntime;
    }

    public Integer getNstate() {
        return nstate;
    }

    public void setNstate(Integer nstate) {
        this.nstate = nstate;
    }
}

