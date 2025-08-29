package com.langsin.meitu.utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

/**
 * 包装了 Spring-secuity 里的 BcryptPasswrodEncoder 里的两个方法是成员方法,改为静态方法.
 * @author Administrator
 *
 */
public class BcryptUtil {
	/**
	 * 根据 明文 密码 生成 密文 密码 .
	 * @param password 明文 密码
	 * @return 密文 密码 
	 */
	public static String getBcryptPSW(String password){
		BCryptPasswordEncoder bpe = new BCryptPasswordEncoder();
		String encode = bpe.encode(password);
		return encode;
	}
	
	public static boolean match(String password,String encode){
		BCryptPasswordEncoder bpe = new BCryptPasswordEncoder();
		return bpe.matches(password, encode);
	}
}
