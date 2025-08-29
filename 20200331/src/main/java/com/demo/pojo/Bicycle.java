package com.demo.pojo;


import javax.persistence.Id;

public class Bicycle implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private String id;
	private Integer cId;
	private String status;

	/** setter and getter method */
	public void setId(String id){
		this.id = id;
	}
	public String getId(){
		return this.id;
	}

	public Integer getcId() {
		return cId;
	}

	public void setcId(Integer cId) {
		this.cId = cId;
	}

	public void setStatus(String status){
		this.status = status;
	}
	public String getStatus(){
		return this.status;
	}

}