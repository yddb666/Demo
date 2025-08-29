package com.lagou.pojo;

import javax.persistence.Id;
import java.util.Date;

/**
 * Job 实体类
 * @date 2020-01-08 19:56:45
 * @version 1.0
 */
public class Job implements java.io.Serializable{

	private static final long serialVersionUID = 1L;
	@Id
	private Long id;
	private String name;
	private String dept;
	private String jobNature;
	private Integer salaryMin;
	private Integer salaryMax;
	private String workAddress;
	private String workYear;
	private String education;
	private String positionDescription;
	private String positionAddress;
	private Long companyId;
	private Date createDate;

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
	public void setDept(String dept){
		this.dept = dept;
	}
	public String getDept(){
		return this.dept;
	}
	public void setJobNature(String jobNature){
		this.jobNature = jobNature;
	}
	public String getJobNature(){
		return this.jobNature;
	}
	public void setSalaryMin(Integer salaryMin){
		this.salaryMin = salaryMin;
	}
	public Integer getSalaryMin(){
		return this.salaryMin;
	}
	public void setSalaryMax(Integer salaryMax){
		this.salaryMax = salaryMax;
	}
	public Integer getSalaryMax(){
		return this.salaryMax;
	}
	public void setWorkAddress(String workAddress){
		this.workAddress = workAddress;
	}
	public String getWorkAddress(){
		return this.workAddress;
	}
	public void setWorkYear(String workYear){
		this.workYear = workYear;
	}
	public String getWorkYear(){
		return this.workYear;
	}
	public void setEducation(String education){
		this.education = education;
	}
	public String getEducation(){
		return this.education;
	}
	public void setPositionDescription(String positionDescription){
		this.positionDescription = positionDescription;
	}
	public String getPositionDescription(){
		return this.positionDescription;
	}
	public void setPositionAddress(String positionAddress){
		this.positionAddress = positionAddress;
	}
	public String getPositionAddress(){
		return this.positionAddress;
	}
	public void setCompanyId(Long companyId){
		this.companyId = companyId;
	}
	public Long getCompanyId(){
		return this.companyId;
	}
	public Date getCreateDate() {
		return createDate;
	}
	public void setCreateDate(Date createDate) {
		this.createDate = createDate;
	}
}