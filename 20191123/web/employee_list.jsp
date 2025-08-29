<%@page import="java.text.SimpleDateFormat" %>
<%@page import="java.util.Date" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>

    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Insert title here</title>

</head>
<body background="001.jpg">
<a></a>

<h1 align="center">欢迎
    <font color="blue">${loginUser.username }</font>
    登录</h1>
</br>
<p align="center">今天是<%=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) %>
</p>
<h2 align="center">员工信息列表</h2>
<table border="1px" bgcolor="#f0ffff" width="70%" align="center" cellspacing="0px">
    <tr>
        <th></th>
        <th>Lastname</th>
        <th>Email</th>
        <th>Gender</th>
        <th>DeptName</th>
        <th><a href="empToEditServlet">新增</a></th>
    </tr>
    <tr>
        <th colspan="6"><form action="/empFindServlet" method="post">姓名:<input name="search"><input type="submit" value="查询"></form></th>
    </tr>
    <!-- 通过循环显示员工数据
          items:指定要迭代的集合
          var：代表当前迭代出的元素-->
    <c:forEach items="${list}" var="emp">
    <tr align="center">
        <td>${emp.id }</td>
        <td>${emp.lastName }</td>
        <td>${emp.email }</td>
        <td>${emp.gender==0?"女":"男" }</td>
        <td>${emp.dept.deptName }</td>
        <td>
            <a href="empToEditServlet?id=${emp.id}">修改</a>
            &nbsp;&nbsp;
            <a href="empDeleteServlet?id=${emp.id}">删除</a>
        </td>
    <tr>
        </c:forEach>
</table>
<c:if test="${empty list }">
    <h2 align="center">没有任何员工信息</h2>
</c:if>
<c:if test="${empty list }">
    <h3 align="center"><a href="empToEditServlet">Add New Emp</a></h3>
</c:if>

</body>
</html>