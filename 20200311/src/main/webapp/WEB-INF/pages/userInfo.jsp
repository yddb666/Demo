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
<%@ include file="/commons/header.jsp" %>
<div id="row">

    <div class="col-md-12 text-center"><h1>个人信息</h1></div>
    <div class="col-md-4"></div>
    <div class="col-md-4">
        <form class="form-horizontal" action="${pageContext.request.contextPath}/user/update" method="post" role="form">
            <input type="hidden" name="id" value="${entity.id}">
            <input type="hidden" name="view" value="/user/findById?id=${entity.id}&view=userInfo">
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
                <label for="birthday" class="col-sm-3 control-label">生日</label>
                <div class="col-sm-6">
                    <input type="date" class="form-control" id="birthday"  name="birthday" value="${entity.birthday}" placeholder="请输入生日">
                </div>
                <div class="col-md-3"></div>
            </div>
            <div class="form-group">
                <label for="phone" class="col-sm-3 control-label">手机</label>
                <div class="col-sm-6">
                    <input type="text" class="form-control" id="phone"  name="phone" value="${entity.phone}" placeholder="手机">
                </div>
                <div class="col-md-3"></div>
            </div> <div class="form-group">
            <label for="sex" class="col-sm-3 control-label">性别</label>
            <div class="col-sm-6">
                <select id="sex" name="sex" value="${entity.sex}" class="form-control">
                    <option <c:if test="${entity.sex eq '男'}">selected</c:if>>男</option>
                    <option <c:if test="${entity.sex eq '女'}">selected</c:if>>女</option>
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