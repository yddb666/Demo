package com.demo.pojo;

import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Student 实体类
 * @date 2019-11-25 16:36:25
 * @version 1.0
 */
@Table(name="tb_student")
public class Student implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer id;
	private String name;
	private String sex;
	private Integer cId;
	private String phone;
	private String birthday;
	private String politicalStatus;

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
	public void setSex(String sex){
		this.sex = sex;
	}
	public String getSex(){
		return this.sex;
	}
	public void setCId(Integer cId){
		this.cId = cId;
	}
	public Integer getCId(){
		return this.cId;
	}
	public void setPhone(String phone){
		this.phone = phone;
	}
	public String getPhone(){
		return this.phone;
	}
	public void setBirthday(String birthday){
		this.birthday = birthday;
	}
	public String getBirthday(){
		return this.birthday;
	}
	public void setPoliticalStatus(String politicalStatus){
		this.politicalStatus = politicalStatus;
	}
	public String getPoliticalStatus(){
		return this.politicalStatus;
	}

}