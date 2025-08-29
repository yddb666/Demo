package com.demo.pojo;

import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Accommodation 实体类
 * @date 2019-11-25 16:36:25
 * @version 1.0
 */
@Table(name="tb_accommodation")
public class Accommodation implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer id;
	private String sId;
	private String dId;
	private String checkInDate;

	/** setter and getter method */
	public void setId(Integer id){
		this.id = id;
	}
	public Integer getId(){
		return this.id;
	}
	public void setSId(String sId){
		this.sId = sId;
	}
	public String getSId(){
		return this.sId;
	}
	public void setDId(String dId){
		this.dId = dId;
	}
	public String getDId(){
		return this.dId;
	}
	public void setCheckInDate(String checkInDate){
		this.checkInDate = checkInDate;
	}
	public String getCheckInDate(){
		return this.checkInDate;
	}

}