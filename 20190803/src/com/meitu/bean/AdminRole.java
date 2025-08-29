package com.meitu.bean;

/**
 * 管理员角色 模型对象 数据中没有 ,只是为了 页面里方便展示数据
 * @author Administrator
 *
 */
public class AdminRole extends Admin{ //哪个表里的数据多 就继承哪个
	
	private String rname;
	private String rdisplay;
	
	public AdminRole() {
		// TODO Auto-generated constructor stub
	}

	public String getRname() {
		return rname;
	}

	public void setRname(String rname) {
		this.rname = rname;
	}

	public String getRdisplay() {
		return rdisplay;
	}

	public void setRdisplay(String rdisplay) {
		this.rdisplay = rdisplay;
	}

	@Override
	public String toString() {
		return "AdminRole [rname=" + rname + ", rdisplay=" + rdisplay + "]" + super.toString();
	}

	
}
