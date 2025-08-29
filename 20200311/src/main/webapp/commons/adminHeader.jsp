<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<nav class="navbar navbar-default navbar-static-top">
    <div class="container">
        <div class="navbar-header">
            <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" data-target="#navbar"
                    aria-expanded="false" aria-controls="navbar">
                <span class="sr-only">Toggle navigation</span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
                <span class="icon-bar"></span>
            </button>
            <a class="navbar-brand" href="${pageContext.request.contextPath}/index"><span
                    class="glyphicon glyphicon-blackboard"></span> XX网</a>
        </div>
        <div id="navbar" class="navbar-collapse collapse" aria-expanded="false" style="height: 1px;">
            <ul class="nav navbar-nav">
                <c:if test="${not empty sessionScope.admin}">
                <li ><a href="${pageContext.request.contextPath}/admin/index">首页</a></li>
                <li ><a href="${pageContext.request.contextPath}/information/findAll">资讯管理</a></li>
                <li ><a href="${pageContext.request.contextPath}/type/findAll">分类管理</a></li>
                <li ><a href="${pageContext.request.contextPath}/advertising/findAll">轮播图管理</a></li>
                <li ><a href="${pageContext.request.contextPath}/user/findAll">用户管理</a></li>
                </c:if>
                <c:if test="${sessionScope.admin.root}">
                    <li ><a href="${pageContext.request.contextPath}/admin/findAll">管理员管理</a></li>
                </c:if>
            </ul>
            <ul class="nav navbar-nav navbar-right">
                <c:if test="${empty sessionScope.admin}">
                    <li><a href="${pageContext.request.contextPath}/login">登录</a></li>
                    <li><a href="${pageContext.request.contextPath}/registered">注册</a></li>
                    <li><a href="${pageContext.request.contextPath}/admin/login">管理员登录</a></li>
                </c:if>
                <c:if test="${not empty sessionScope.admin}">
                    <li class="dropdown">
                        <a href="#" class="dropdown-toggle" data-toggle="dropdown" role="button" aria-haspopup="true"
                           aria-expanded="false"><span class="glyphicon glyphicon-user"
                                                       aria-hidden="true"></span>&nbsp;${sessionScope.admin.name}<span
                                class="caret"></span></a>
                        <ul class="dropdown-menu">
                            <li>
                                <a href="${pageContext.request.contextPath}/admin/findById?id=${sessionScope.admin.id}&view=admin/adminInfo">修改密码</a>
                            </li>
                            <li role="separator" class="divider"></li>
                            <li><a href="${pageContext.request.contextPath}/logout">退出</a></li>
                        </ul>
                    </li>
                </c:if>
            </ul>
        </div><!--/.nav-collapse -->
    </div>
</nav>