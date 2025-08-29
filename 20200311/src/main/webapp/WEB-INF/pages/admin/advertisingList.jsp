<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String jsUrl = request.getContextPath() + "/public/js/";
    String cssUrl = request.getContextPath() + "/public/css/";
    String imgUrl = request.getContextPath() + "/public/img/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>XX网</title>
    <link href="<%=cssUrl%>bootstrap.min.css" rel="stylesheet">

    <link href="<%=cssUrl%>index.css" rel="stylesheet">

    <script type="text/javascript" src="<%=jsUrl%>jquery-3.2.1.min.js"></script>
    <script type="text/javascript" src="<%=jsUrl%>bootstrap.min.js"></script>
</head>
<body class="container-fluid" style="padding: 0 0 0 0">
<%--引入头部--%>
<%@ include file="/commons/adminHeader.jsp" %>
<div id="row" style="padding: 10px 0 0 0">
    <a class="btn btn-default" href="${pageContext.request.contextPath}/advertising/toAdd">新增</a>
    <div class="table-responsive">
        <table class="table">
            <thead>
            <tr>
                <th>图片</th>
                <th>操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach var="advertising" items="${list}">
                <tr>
                    <th>
                        <img src="${advertising.image}"
                           style="height: 100px" alt="通用的占位符缩略图">
                   </th>
                    <th>
                        <a class="btn btn-default"
                           href="${pageContext.request.contextPath}/advertising/findById?id=${advertising.id}">修改</a>
                        <a class="btn btn-default"
                           href="${pageContext.request.contextPath}/advertising/delete?id=${advertising.id}">删除</a>
                    </th>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>
</div>
</body>
</html>