<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" import="java.sql.*" errorPage="error.jsp" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>学生管理信息</title>
</head>
<body style="background: url(123.png);background-size:cover">
<div id="example1">
    <jsp:useBean id="db" class="beans.DBBean" scope="page"/>
    <h1>
        <center><a href=add.jsp>增加客户信息</a></center>
        <p></h1>
    <br>
    <table align=center width=500 border=1>
        <tr>
            <td>用户名</td>
            <td>性别</td>
            <td>生日</td>
            <td>电话</td>
            <td>邮箱</td>
            <td>爱好</td>
            <td>客户类型</td>
        </tr>
        <%
            String sql = "select * from s";
            ResultSet rs = db.executeQuery(sql);
            while (rs.next()) {
                out.println("<tr><td>" + rs.getString(2) + "</td><td>" + rs.getString(3) + "</td><td>" + rs.getString(4) + "</td><td>" + rs.getString(5) + "</td><td>" + rs.getString(6) + "</td><td>" + rs.getString(7) + "</td><td>" + rs.getString(8) + "</td><td><a href='DeleteServlet?id=" + rs.getString(1) + "'>删除</a>&nbsp;</td>+</td><td><a href='edit.jsp?id=" + rs.getString(1) + "'>修改</a>&nbsp;</td></tr>");
            }
            db.close();
        %>
    </table>
    <a href="login.jsp"><font size="1">退出登录</font></a>
</body>
</html>