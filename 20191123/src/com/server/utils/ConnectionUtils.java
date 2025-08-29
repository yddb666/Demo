package com.server.utils;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnectionUtils {
	private static String driver=null ;
	private static String url =null;
	private static String username =null;
	private static String password =null;
	private static Properties pros = new Properties();
	
	private static ThreadLocal<Connection> tl =new ThreadLocal<>();
	//静态代码块，只执行一次
	static{
		try {
			InputStream in = ConnectionUtils.class.getClassLoader().getResourceAsStream("db.properties");
			pros.load(in);
			 driver = pros.getProperty("driver");
			url = pros.getProperty("url");
			 username = pros.getProperty("username");
			 password = pros.getProperty("password");
			Class.forName(driver);
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	public static Connection getConn() throws Exception{
		Connection conn =tl.get();
		if (conn ==null) {
			conn =DriverManager.getConnection(url, username, password);
			tl.set(conn);
		}
		return conn;
	}
	public static void Closeconn() throws Exception{
		Connection conn =tl.get();
		if (conn !=null) {
			conn.close();
		}
		tl.set(null);
	}

	
	
	
	
	
	
	
	
	
	
	
	
}
