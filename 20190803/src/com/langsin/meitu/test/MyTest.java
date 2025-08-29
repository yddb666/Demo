package com.langsin.meitu.test;

import com.langsin.meitu.utils.PoolUtil;
import com.meitu.bean.*;
import com.meitu.dao.AdminDao;
import com.meitu.dao.UserDao;
import com.meitu.dao.impl.AdminDaoImpl;
import com.meitu.dao.impl.UserDaoImpl;
import org.junit.Test;

import java.sql.Connection;
import java.util.List;

/**
 * junit 单元测试 无须跑服务器 无须手写main ,底层内置了main
 * @author Administrator
 *
 */
public class MyTest {
	
	@Test
	public void testDruid() throws Exception {
		//使用 工具类获取连接池
		Connection con = PoolUtil.getCon();
		System.out.println(con);
	}
	
	@Test
	public void testAdminDaoLogin() throws Exception {
		AdminDao ad = new AdminDaoImpl();
		Admin login = new Admin();
		login.setAname("admin");
		login.setApassword("123");
		AdminRole adminrole = ad.login(login);
		System.out.println(adminrole);
	}
	
	@Test
	public void testUserLIST() throws Exception {
		UserDao ud = new UserDaoImpl();
		List<User> userlist = ud.userlist();
		System.out.println(userlist);
	}
	
	@Test
	public void testUserLall() throws Exception {
		UserDao ud = new UserDaoImpl();
		//System.out.println(ud.queryAll());
	}
	
	@Test
	public void testPageLimit() throws Exception {
		UserDao ud = new UserDaoImpl();
		PageBean<User> pagebean = new PageBean<User>();
		pagebean.setNowpage(6);
//		List<User> datas = ud.querypagelimit(pagebean);
//		for (User user : datas) {
//			System.out.println(user);
//		}
	}
	
	@Test
	public void testquerysmallbycid() throws Exception {
//		SmallCategroyDao scd = new SmallCategroyDaoImpl();
//		List<SmallCategory> lss = scd.querySmallByCid(2001);
//		System.out.println(lss);
	}
}
