package com.lagou.pojo;

import javax.persistence.Id;
import java.util.Date;

/**
 * Information 实体类
 * @date 2020-02-14 19:17:56
 * @version 1.0
 */
public class Information implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Long id;
	private String title;
	private String content;
	private Date date;

	/** setter and getter method */
	public void setId(Long id){
		this.id = id;
	}
	public Long getId(){
		return this.id;
	}
	public void setTitle(String title){
		this.title = title;
	}
	public String getTitle(){
		return this.title;
	}
	public void setContent(String content){
		this.content = content;
	}
	public String getContent(){
		return this.content;
	}
	public void setDate(Date date){
		this.date = date;
	}
	public Date getDate(){
		return this.date;
	}

}