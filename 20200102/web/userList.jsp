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
    <title>用户管理</title>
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
            <ul class="nav navbar-nav">
                <c:if test="${LoginUser.role eq '社团管理员'}">
                    <li><a href="${pageContext.request.contextPath}/user?action=list&page=1&size=5">用户管理</a></li>
                </c:if>
                <li><a href="${pageContext.request.contextPath}/activity?action=list&page=1&size=5">活动管理</a></li>
                <li><a href="${pageContext.request.contextPath}/user?action=toEdit&id=${LoginUser.id}">个人信息</a></li>
            </ul>
        </div>
    </div>
</nav>
<!-- .box-body -->
<div class="box-header with-border">
    <h3 class="box-title">用户列表</h3>
</div>

<div class="box-body">

    <!-- 数据表格 -->
    <div class="table-box">
        <!--工具栏/-->

        <!--数据列表-->
        <table id="dataList" class="table table-bordered table-striped table-hover dataTable">
            <thead>
            <tr>
                <th class="sorting_asc">id</th>
                <th class="sorting">名称</th>
                <th class="sorting">角色</th>
                <th class="sorting">性别</th>
                <th class="sorting">手机</th>
                <th class="sorting">邮箱</th>
                <th class="sorting">生日</th>
                <th class="text-center">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${list}" var="user">
                <tr>
                    <td>
                        <c:out value="${user.id}"/>
                    </td>
                    <td>
                        <c:out value="${user.username}"/>
                    </td>
                    <td>
                        <c:out value="${user.role}"/>
                    </td>
                    <td>
                        <c:out value="${user.sex==1?'男':'女'}"/>
                    </td>
                    <td>
                        <c:out value="${user.phone}"/>
                    </td>
                    <td>
                        <c:out value="${user.email}"/>
                    </td>
                    <td>
                        <c:out value="${user.birthday}"/>
                    </td>
                    <td>
                        <div class="btn-group">
                            <button type="button" class="btn btn-primary dropdown-toggle" data-toggle="dropdown">设置角色
                                <span class="caret"></span>
                            </button>
                            <ul class="dropdown-menu" role="menu">
                                <li>
                                    <a href="${pageContext.request.contextPath}/user?action=updateRole&id=${user.id}&role=新用户">新用户</a>
                                </li>
                                <li>
                                    <a href="${pageContext.request.contextPath}/user?action=updateRole&id=${user.id}&role=社团正式成员">社团正式成员</a>
                                </li>
                                <li>
                                    <a href="${pageContext.request.contextPath}/user?action=updateRole&id=${user.id}&role=社团部门主管">社团部门主管</a>
                                </li>
                                <li>
                                    <a href="${pageContext.request.contextPath}/user?action=updateRole&id=${user.id}&role=社团管理员">社团管理员</a>
                                </li>
                            </ul>
                        </div>
                    </td>
                </tr>
            </c:forEach>

            </tbody>
        </table>
        <!--数据列表/-->
        <div class="box-tools pull-right">
            <ul class="pagination" style="margin: 0px;">
                <c:if test="${1!=page}">
                    <li><a href="${pageContext.request.contextPath}/user?action=list&page=${page-1}&size=5">上一页</a></li>
                </c:if>
                <c:forEach begin="1" end="${pages}" var="i">
                    <li class="paginate_button ${page==i ? 'active':''}"><a
                            href="${pageContext.request.contextPath}/user?action=list&page=${i}&size=5">${i}</a></li>
                </c:forEach>
                <c:if test="${pages!=page}">
                    <li><a href="${pageContext.request.contextPath}/user?action=list&page=${page+1}&size=5">下一页</a></li>
                </c:if>
            </ul>
        </div>

    </div>
    <!-- 数据表格 /-->


</div>
</body>
</html>
