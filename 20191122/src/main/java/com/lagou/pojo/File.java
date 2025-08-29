package com.lagou.pojo;

import javax.persistence.Column;
import javax.persistence.Id;

/**
 * File 实体类
 * @date 2020-01-15 17:04:10
 * @version 1.0
 */
public class File implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Long id;
	private String name;
	private String url;
	private Integer type;
	@Column(name="u_id")
	private Long uId;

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
	public void setUrl(String url){
		this.url = url;
	}
	public String getUrl(){
		return this.url;
	}
	public void setUId(Long uId){
		this.uId = uId;
	}
	public Long getUId(){
		return this.uId;
	}
	public Integer getType() {
		return type;
	}
	public void setType(Integer type) {
		this.type = type;
	}
}