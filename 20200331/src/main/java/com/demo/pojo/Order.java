package com.demo.pojo;


import javax.persistence.Id;
import javax.persistence.Table;

@Table(name = "`order`")
public class Order implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer id;
	private Integer uId;
	private String bId;
	private Integer cId;
	private java.util.Date startDate;
	private java.util.Date endDate;
	private Long amount;
	private String status;

	/** setter and getter method */
	public void setId(Integer id){
		this.id = id;
	}
	public Integer getId(){
		return this.id;
	}
	public void setUId(Integer uId){
		this.uId = uId;
	}
	public Integer getUId(){
		return this.uId;
	}
	public void setCId(Integer cId){
		this.cId = cId;
	}
	public Integer getCId(){
		return this.cId;
	}
	public void setBId(String bId){
		this.bId = bId;
	}
	public String getBId(){
		return this.bId;
	}
	public void setStartDate(java.util.Date startDate){
		this.startDate = startDate;
	}
	public java.util.Date getStartDate(){
		return this.startDate;
	}
	public void setEndDate(java.util.Date endDate){
		this.endDate = endDate;
	}
	public java.util.Date getEndDate(){
		return this.endDate;
	}
	public void setAmount(Long amount){
		this.amount = amount;
	}
	public Long getAmount(){
		return this.amount;
	}
	public void setStatus(String status){
		this.status = status;
	}
	public String getStatus(){
		return this.status;
	}

}