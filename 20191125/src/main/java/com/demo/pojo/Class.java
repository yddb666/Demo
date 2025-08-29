package com.demo.pojo;

import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Class 实体类
 * @date 2019-11-25 16:36:25
 * @version 1.0
 */
@Table(name="tb_class")
public class Class implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Integer id;
	private String name;
	private String teacher;
	private String createDate;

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
	public void setTeacher(String teacher){
		this.teacher = teacher;
	}
	public String getTeacher(){
		return this.teacher;
	}
	public void setCreateDate(String createDate){
		this.createDate = createDate;
	}
	public String getCreateDate(){
		return this.createDate;
	}

}