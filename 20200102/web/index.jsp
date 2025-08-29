<%@ page language="java" pageEncoding="utf-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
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
    <title>XXX社团</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/AdminLTE.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/skins/_all-skins.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="${pageContext.request.contextPath}/plugins/jQuery/jquery-2.2.3.min.js"></script>
    <script src="${pageContext.request.contextPath}/plugins/bootstrap/js/bootstrap.min.js"></script>
</head>

<body class="hold-transition skin-red sidebar-mini">
    <nav class="navbar navbar-inverse" role="navigation">
        <div class="container-fluid">
            <div class="navbar-header">
                <a class="navbar-brand" href="#">XXX社团</a>
            </div>
            <div>
                <c:if test="${LoginUser==null}">
                <ul class="nav navbar-nav">
                    <li><a href="${pageContext.request.contextPath}/login.jsp">登录</a></li>
                    <li><a href="${pageContext.request.contextPath}/registered.jsp">注册</a></li>
                </ul>
                </c:if>
                <c:if test="${LoginUser!=null}">
                <ul class="nav navbar-nav">
                    <c:if test="${LoginUser.role=='社团管理员'}">
                    <li><a href="${pageContext.request.contextPath}/user?action=list&page=1&size=5">用户管理</a></li>
                    </c:if>
                    <li><a href="${pageContext.request.contextPath}/activity?action=list&page=1&size=5">活动管理</a></li>
                    <li><a href="${pageContext.request.contextPath}/user?action=toEdit&id=${LoginUser.id}">个人信息</a></li>
                </ul>
                </c:if>
            </div>
        </div>
    </nav>
    <div class="box-body">
        <div class="col-md-4"></div>
        <div class="col-md-4">
           <h1>欢迎访问!</h1>
        </div>
    </div>

    <!-- /.box-body -->
</body>
</html>
