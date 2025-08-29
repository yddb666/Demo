<%@ page language="java" pageEncoding="utf-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://"
            + request.getServerName() + ":" + request.getServerPort()
            + path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <base href="<%=basePath%>">
    <title>显示用户信息</title>

    <style type="text/css">
        input[type="text"]{
            height: auto;
            margin-bottom: 15px;
            padding: 3px 9px;
        }
    </style>
</head>

<body>

<form action="${pageContext.request.contextPath}/student?action=list" method="post">
    &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
    学号：<input type="text" name="searchId" placeholder="学生学号...">
    <i class="icon-search"></i>&nbsp;<button type="submit" class="btn btn-inverse"> 查找</button>
</form>
<a href="${pageContext.request.contextPath}/edit.jsp">新增</a>
<table  class="table table-hover table-condensed">
    <tr>
        <td align="center">
            <strong>学号</strong>
        </td>
        <td align="center">
            <strong>姓名</strong>
        </td>
        <td align="center">
            <strong>性别</strong>
        </td>
        <td align="center">
            <strong>年龄</strong>
        </td>
        <td align="center">
            <strong>电话</strong>
        </td>
        <td align="center">
            <strong>状态</strong>
        </td>
        <td align="center" >
            <strong>执行操作</strong>
        </td>
    </tr>
    <c:forEach items="${list}" var="goods">
        <tr>
            <td>
                <c:out value="${goods.stId}" />
            </td>
            <td>
                <c:out value="${goods.stName}" />
            </td>
            <td>
                <c:out value="${goods.stSex}" />
            </td>
            <td>
                <c:out value="${goods.stAge}" />
            </td>
            <td>
                <c:out value="${goods.stTel}" />
            </td>
            <td>
                <c:out value="${goods.stState}" />
            </td>
            <td>
                <a href="${pageContext.request.contextPath}/student?action=delete&id=${goods.stId}" class="btn btn-danger">删除</a>
                <a href="${pageContext.request.contextPath}/student?action=toEdit&id=${goods.stId}" class="btn btn-danger">修改</a>
            </td>
        </tr>
    </c:forEach>
</table>

<hr>
<a href="main.jsp" class="btn btn-success">返回主菜单</a>
<hr>


</body>
</html>
