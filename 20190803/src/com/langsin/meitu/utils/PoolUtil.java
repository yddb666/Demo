package com.langsin.meitu.utils;

import com.alibaba.druid.pool.DruidDataSourceFactory;

import javax.sql.DataSource;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Properties;

/**
 * 连接池工具类
 * @author Administrator
 *
 */
public class PoolUtil {
	
	private static DataSource dataSource;
	
	static{
		//application.getRealPath("/XXX") / web引用根目录 , 获取web应用里某资源的路径 . 重要.
		//读取类路径下的配置文件. 重要. 知识点: 反射里的类加载器(加载类的)
		InputStream is = PoolUtil.class.getClassLoader().getResourceAsStream("druid.properties");
		Properties prop = new Properties();
		try {
			prop.load(is); // druid.properties 的 属性和值的 键值对 就都加载到 prop对象中.
			//使用druid api 里的一个工厂获取 连接池对象.
			dataSource = DruidDataSourceFactory.createDataSource(prop);
		} catch (IOException e) {
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**
	 * 提供公共访问获取连接池方法
	 * @return 连接池对象
	 */
	public static DataSource getDataSource(){
		return dataSource;
	}
	
	/**
	 * 提供公共访问获取连接的方法
	 * @return 连接池里一个链接对象
	 */
	public static Connection getCon(){
		try {
			return dataSource.getConnection();
		} catch (SQLException e) {
			e.printStackTrace();
			throw new RuntimeException(e); // 也可以将sql异常 转型为 自己设计的自定义异常, 如果设计自定义异常 则需要提供一个异常包.
										//一般的自定义异常 分为 用户业务异常 和 系统本身异常
		}
	}
}
