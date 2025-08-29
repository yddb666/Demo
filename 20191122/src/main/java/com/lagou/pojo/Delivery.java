package com.lagou.pojo;

import javax.persistence.Id;
import java.util.Date;

/**
 * Delivery 实体类
 * @date 2020-01-29 15:47:24
 * @version 1.0
 */
public class Delivery implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Long id;
	private Long uId;
	private Long cId;
	private Long rId;
	private Long vId;
	private Long jId;
	private Integer status;
	private Date date;

	/** setter and getter method */
	public void setId(Long id){
		this.id = id;
	}
	public Long getId(){
		return this.id;
	}
	public void setuId(Long uId){
		this.uId = uId;
	}
	public Long getuId(){
		return this.uId;
	}
	public void setcId(Long cId){
		this.cId = cId;
	}
	public Long getcId(){
		return this.cId;
	}
	public void setrId(Long rId){
		this.rId = rId;
	}
	public Long getrId(){
		return this.rId;
	}
	public void setvId(Long vId){
		this.vId = vId;
	}
	public Long getvId(){
		return this.vId;
	}
	public void setjId(Long jId){
		this.jId = jId;
	}
	public Long getjId(){
		return this.jId;
	}
	public void setStatus(Integer status){
		this.status = status;
	}
	public Integer getStatus(){
		return this.status;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}
}