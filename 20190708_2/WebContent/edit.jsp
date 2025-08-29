<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" import="java.sql.*" %>
<!DOCTYPE html>
<html>
  <head>
    <title>修改客户信息</title>
 </head>
  <body style="background: url(123.png);background-size:cover">
<jsp:useBean id="db" class="beans.DBBean" scope="page"/>
  	<%
  	request.setCharacterEncoding("UTF-8");
  	String id=request.getParameter("id");
  	String sql="select * from s where id="+id;
	ResultSet rs=db.executeQuery(sql);
	rs.next();
   %>
   <form action="UpdateServlet" method="post">
   <table width="50%" border="1" align="center">
	<CAPTION>修改学生信息</CAPTION>
	  <tr>
	       <th width="30%">用户名：</th>
               <td width="70%">
          <input name="username" type="text" value="<%=rs.getString(2)%>"></td>
          </tr>
	  <tr>
	    <th>密码：</th>
	    <td><input name="password" type="text" value="<%=rs.getString(9)%>"></td>
	  </tr><tr>
	    <th>性别：</th>
	    <td><input name="gender" type="text" value="<%=rs.getString(3)%>"></td>
	  </tr>
	  <tr>
	    <th>生日：</th>
	    <td><input name="birthday" type="text" value="<%=rs.getString(4)%>"></td>
	  </tr>
	  <tr>
	    <th>电话：</th>
	    <td><input name="cellphone" type="text" value="<%=rs.getString(5)%>"></td>
	  </tr>
	  <tr>
	    <th>邮箱：</th>
	    <td><input name="email" type="text" value="<%=rs.getString(6)%>"></td>
	  </tr>
	  <tr>
	    <th>爱好：</th>
	    <td><input name="product" type="text" value="<%=rs.getString(7)%>"></td>
	  </tr>
	  <tr>
	    <th>客户类型：</th>
	    <td><input name="type" type="text" value="<%=rs.getString(8)%>"></td>
	  </tr>
	  <tr>
	    <th colspan="2">
	    <input type="hidden" name="id" value="<%=id%>">
	    <input type="submit" value="修改">
	    <input type="reset" value="重置">
	    </th>
	  </tr>
	</table>
</form>
<%
  db.close();
 %>
  <a href="login.jsp"><font size="3">退出登录</font></a>
</body>
</html>