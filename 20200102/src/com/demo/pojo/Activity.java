package com.demo.pojo;
import java.io.Serializable;

public class Activity implements Serializable{

	private Integer id;


	private String title;
	private String content;
	private String date;
	private Integer num;
	private Integer total;
	private boolean isApply;

	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}

	public String getContent() {
		return content;
	}
	public void setContent(String content) {
		this.content = content;
	}

	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}

	public Integer getNum() {
		return num;
	}
	public void setNum(Integer num) {
		this.num = num;
	}

	public Integer getTotal() {
		return total;
	}
	public void setTotal(Integer total) {
		this.total = total;
	}

	public boolean getIsApply() {
		return isApply;
	}
	public void setIsApply(boolean isApply) {
		this.isApply = isApply;
	}
	
}
