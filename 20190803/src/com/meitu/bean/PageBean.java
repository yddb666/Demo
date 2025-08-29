package com.meitu.bean;

import java.util.List;

/**
 * 通用的分页bean
 * @author Administrator
 * 查询不同表时 将分页显示的数据 对应的封装为T类型 eg: 用户数据分页时, T:User.  
 * @param <T>
 */
public class PageBean<T> {
	private int pagesize = 3;//每页显示3条记录.
	private int nowpage = 1;//默认查询第一页页码. ---- 从页面点击来的
	private int total; //数据中总记录数.  ---- 必须从数据查询
	private int lastpage; //共几页,最后一页的页码. ----有了total 能算.
	private List<T> datas;//每页里 数据对象 的集合. ---- 必须从数据库查
	
	private int first;//1显示 2不显示  ----知道nowpage是几 计算
	private int last;//1显示 2不显示    ----知道nowpage 和 lastpage 之间的对比 才能 知道 尾页要不要显示!
	private int previous;//1显示 2不显示 ----知道nowpage是几 计算
	private int next;//1显示 2不显示 ----知道nowpage 和 lastpage 之间的对比 才能
	
	public PageBean() {
		// TODO Auto-generated constructor stub
	}

	public int getPagesize() {
		return pagesize;
	}

	public void setPagesize(int pagesize) {
		this.pagesize = pagesize;
	}

	public int getNowpage() {
		return nowpage;
	}

	public void setNowpage(int nowpage) {
		this.nowpage = nowpage;
	}

	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
		//计算lastpage
		this.lastpage = total%pagesize==0?total/pagesize:total/pagesize+1;
		this.first = this.nowpage>1?1:2;
		this.last = this.nowpage<this.lastpage?1:2;
		this.previous = this.nowpage>1?1:2;
		this.next = this.nowpage<this.lastpage?1:2;
	}

	public int getLastpage() {
		return lastpage;
	}

	public void setLastpage(int lastpage) {
		this.lastpage = lastpage;
	}

	public List<T> getDatas() {
		return datas;
	}

	public void setDatas(List<T> datas) {
		this.datas = datas;
	}

	public int getFirst() {
		return first;
	}

	public void setFirst(int first) {
		this.first = first;
	}

	public int getLast() {
		return last;
	}

	public void setLast(int last) {
		this.last = last;
	}

	public int getPrevious() {
		return previous;
	}

	public void setPrevious(int previous) {
		this.previous = previous;
	}

	public int getNext() {
		return next;
	}

	public void setNext(int next) {
		this.next = next;
	}
	
	
}
