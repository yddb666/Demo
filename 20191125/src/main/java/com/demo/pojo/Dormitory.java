package com.demo.pojo;

import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Dormitory 实体类
 * @date 2019-11-25 16:36:25
 * @version 1.0
 */
@Table(name="tb_dormitory")
public class Dormitory implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer id;
	private String name;
	private String type;
	private Integer price;
	private Integer bed;
	private Integer leftBed;
	private String phone;

	/** setter and getter method */
	public void setId(Integer id){
		this.id = id;
	}
	public Integer getId(){
		return this.id;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return this.name;
	}
	public void setType(String type){
		this.type = type;
	}
	public String getType(){
		return this.type;
	}
	public void setPrice(Integer price){
		this.price = price;
	}
	public Integer getPrice(){
		return this.price;
	}
	public void setBed(Integer bed){
		this.bed = bed;
	}
	public Integer getBed(){
		return this.bed;
	}
	public void setLeftBed(Integer leftBed){
		this.leftBed = leftBed;
	}
	public Integer getLeftBed(){
		return this.leftBed;
	}
	public void setPhone(String phone){
		this.phone = phone;
	}
	public String getPhone(){
		return this.phone;
	}

}