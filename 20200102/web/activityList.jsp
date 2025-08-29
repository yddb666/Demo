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
    <title>活动管理</title>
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
    <h3 class="box-title">活动列表</h3>
</div>

<div class="box-body">

    <!-- 数据表格 -->
    <div class="table-box">
        <!--工具栏/-->
        <div class="pull-left">
            <c:if test="${LoginUser.role eq '社团部门主管'}">

                <div class="form-group form-inline">
                    <div class="btn-group">
                        <a href="${pageContext.request.contextPath}/activity?action=toAdd" class="btn btn-default"
                           title="新建"><i
                                class="fa fa-file-o"></i> 新建</a>
                    </div>
                </div>
            </c:if>
        </div>
        <div class="box-tools pull-right">
            <div class="has-feedback">
                <form action="${pageContext.request.contextPath}/activity?action=list&page=1&size=5" method="post">
                    活动时间:<input type="date" name="date1" value="${date1}"/>-<input type="date" name="date2"
                                                                                   value="${date2}"/> <input value="搜索"
                                                                                                             type="submit"/>
                </form>
            </div>
        </div>
        <!--数据列表-->
        <table id="dataList" class="table table-bordered table-striped table-hover dataTable">
            <thead>
            <tr>
                <th class="sorting_asc">id</th>
                <th class="sorting">主题</th>
                <th class="sorting">内容</th>
                <th class="sorting">报名人数</th>
                <th class="sorting">活动人数</th>
                <th class="sorting">时间</th>
                <th class="text-center">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${list}" var="activity">
                <tr>
                    <td>
                        <c:out value="${activity.id}"/>
                    </td>
                    <td>
                        <c:out value="${activity.title}"/>
                    </td>
                    <td>
                        <c:out value="${activity.content}"/>
                    </td>
                    <td>
                        <c:out value="${activity.num}"/>
                    </td>
                    <td>
                        <c:out value="${activity.total}"/>
                    </td>
                    <td>
                        <c:out value="${activity.date}"/>
                    </td>
                    <td>
                        <c:if test="${LoginUser.role eq '社团部门主管'}">

                            <a href="${pageContext.request.contextPath}/activity?action=delete&id=${activity.id}"
                               class="btn btn-primary">删除</a>
                            <a href="${pageContext.request.contextPath}/activity?action=toEdit&id=${activity.id}"
                               class="btn btn-primary">修改</a>
                            <a href="${pageContext.request.contextPath}/activity?action=findApplyUser&id=${activity.id}"
                               class="btn btn-primary">查看报名成员</a>
                        </c:if>
                        <c:if test="${activity.num!=activity.total}">
                            <a href="${pageContext.request.contextPath}/activity?action=apply&aid=${activity.id}&uid=${LoginUser.id}"
                               class="${activity.isApply?'disabled':''} btn btn-primary">${activity.isApply?'已报名':'报名'}</a>
                        </c:if>
                        <c:if test="${activity.num==activity.total}">
                            <a href="#" class="disabled btn btn-primary">满人</a>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>

            </tbody>
        </table>
        <!--数据列表/-->
        <div class="box-tools pull-right">
            <ul class="pagination" style="margin: 0px;">
                <c:if test="${1!=page}">
                    <li>
                        <a href="${pageContext.request.contextPath}/activity?action=list&page=${page-1}&size=5&date1=${date1}&date2=${date2}">上一页</a>
                    </li>
                </c:if>
                <c:forEach begin="1" end="${pages}" var="i">
                    <li class="paginate_button ${page==i ? 'active':''}"><a
                            href="${pageContext.request.contextPath}/activity?action=list&page=${i}&size=5&date1=${date1}&date2=${date2}">${i}</a>
                    </li>
                </c:forEach>
                <c:if test="${pages>page}">
                    <li>
                        <a href="${pageContext.request.contextPath}/activity?action=list&page=${page+1}&size=5&date1=${date1}&date2=${date2}">下一页</a>
                    </li>
                </c:if>
            </ul>
        </div>

    </div>
    <!-- 数据表格 /-->


</div>
</body>
</html>
