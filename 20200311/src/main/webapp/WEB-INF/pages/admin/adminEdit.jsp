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
<div id="row">

    <div class="col-md-12 text-center"><h1>修改管理员</h1></div>
    <div class="col-md-4"></div>
    <div class="col-md-4">
        <form class="form-horizontal" action="${pageContext.request.contextPath}/admin/update" method="post" role="form">
            <input type="hidden" name="id" value="${entity.id}">
            <input type="hidden" name="view" value="/admin/findAll">
            <div class="form-group">
                <label for="name" class="col-sm-3 control-label">用户名</label>
                <div class="col-sm-6">
                    <input type="text" class="form-control" id="name" name="name" readonly="readonly" value="${entity.name}" placeholder="请输入用户名">
                </div>
                <div class="col-md-3"></div>
            </div>
            <div class="form-group">
                <label for="password" class="col-sm-3 control-label">密码</label>
                <div class="col-sm-6">
                    <input type="password" class="form-control" id="password" name="password" value="${entity.password}" placeholder="请输入密码">
                </div>
                <div class="col-md-3"></div>
            </div>

           <div class="form-group">
            <label for="sex" class="col-sm-3 control-label">超级管理员</label>
            <div class="col-sm-6">
                <select id="sex" name="root" value="${entity.root}" class="form-control">
                    <option value="false" <c:if test="${!entity.root}">selected</c:if>>否</option>
                    <option value="true" <c:if test="${entity.root}">selected</c:if>>是</option>
                </select>
            </div>
            <div class="col-md-3"></div>
        </div>
            <div class="form-group">
                <div class="col-sm-offset-3 col-sm-6">
                    <button type="submit" class="btn b -default btn-lg btn-block">保存</button>
                    <br>
                    <c:if test="${!empty msg}">
                        <div class="alert alert-danger">${msg}</div>
                    </c:if>
                </div>
            </div>
        </form>
    </div>
    <div class="col-md-4"></div>
</div>
</body>
</html>