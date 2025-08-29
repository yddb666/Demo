package com.lagou.pojo;

import javax.persistence.Id;

/**
 * Company 实体类
 * @date 2020-01-09 19:52:36
 * @version 1.0
 */
public class Company implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Long id;
	private String name;
	private String companyScale;
	private String email;
	private String password;
	private String field;
	private String progressionStage;
	private String companyAddress;

	/** setter and getter method */
	public void setId(Long id){
		this.id = id;
	}
	public Long getId(){
		return this.id;
	}
	public void setName(String name){
		this.name = name;
	}
	public String getName(){
		return this.name;
	}
	public void setCompanyScale(String companyScale){
		this.companyScale = companyScale;
	}
	public String getCompanyScale(){
		return this.companyScale;
	}
	public void setEmail(String email){
		this.email = email;
	}
	public String getEmail(){
		return this.email;
	}
	public void setPassword(String password){
		this.password = password;
	}
	public String getPassword(){
		return this.password;
	}
	public void setField(String field){
		this.field = field;
	}
	public String getField(){
		return this.field;
	}
	public void setProgressionStage(String progressionStage){
		this.progressionStage = progressionStage;
	}
	public String getProgressionStage(){
		return this.progressionStage;
	}
	public void setCompanyAddress(String companyAddress){
		this.companyAddress = companyAddress;
	}
	public String getCompanyAddress(){
		return this.companyAddress;
	}
}