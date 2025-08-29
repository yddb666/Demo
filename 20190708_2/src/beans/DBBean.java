package beans;
import java.sql.*;
public class DBBean {
	public String url="jdbc:mysql://127.0.0.1:3306/demo?user=root&password=123456&useUnicode=true&characterEncoding=UTF-8";
	char id,username,gander,birthday,cellphone,email,product,type;

	public Connection conn=null;
	public Statement stmt=null;

	public DBBean(){
		try{
			Class.forName("com.mysql.jdbc.Driver");
			conn=DriverManager.getConnection(url);
			stmt = conn.createStatement();
		}catch(Exception ex){
			ex.printStackTrace();System.out.println("无法连接数据库！");}
	}
	public int executeUpdate(String s){
		int result=0;
		try{
			result=stmt.executeUpdate(s);
		}catch(Exception ex){ex.printStackTrace();System.out.println("执行更新错误！");}
		return result;
	}
	public ResultSet executeQuery(String s){
		ResultSet rs=null;
		try{
			rs=stmt.executeQuery(s);
		}catch(Exception ex){System.out.println("执行查询错误！");}
		return rs;
	}
	public void close()
	{
		try{
			stmt.close();
			conn.close();
		}
		catch(Exception e){}
	}


}