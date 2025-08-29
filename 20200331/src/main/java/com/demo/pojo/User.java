package com.demo.pojo;

import javax.persistence.Id;

public class User implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer id;
	private String name;
	private Integer sex;
	private String phone;
	private String password;
	private Long amount;
	private Integer isEnabled;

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
	public void setSex(Integer sex){
		this.sex = sex;
	}
	public Integer getSex(){
		return this.sex;
	}
	public void setPhone(String phone){
		this.phone = phone;
	}
	public String getPhone(){
		return this.phone;
	}
	public void setPassword(String password){
		this.password = password;
	}
	public String getPassword(){
		return this.password;
	}
	public void setAmount(Long amount){
		this.amount = amount;
	}
	public Long getAmount(){
		return this.amount;
	}
	public void setIsEnabled(Integer isEnabled){
		this.isEnabled = isEnabled;
	}
	public Integer getIsEnabled(){
		return this.isEnabled;
	}

}