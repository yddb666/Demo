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
    <title>商品列表</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/AdminLTE.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/skins/_all-skins.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="${pageContext.request.contextPath}/plugins/jQuery/jquery-2.2.3.min.js"></script>
    <script src="${pageContext.request.contextPath}/plugins/bootstrap/js/bootstrap.min.js"></script>
</head>

<body class="hold-transition skin-red sidebar-mini">
<!-- .box-body -->
<div class="box-header with-border">
    <h3 class="box-title">商品列表</h3>
</div>

<div class="box-body">

    <!-- 数据表格 -->
    <div class="table-box">

        <!--工具栏-->
        <div class="pull-left">
            <div class="form-group form-inline">
                <div class="btn-group">
                    <a href="${pageContext.request.contextPath}/goods?action=toEdit" class="btn btn-default" title="新建"><i
                            class="fa fa-file-o"></i> 新建</a>
                </div>
            </div>
        </div>
        <div class="box-tools pull-right">
            <div class="has-feedback">
                <form action="${pageContext.request.contextPath}/goods?action=list" method="post">
                    商品编号:<input name="searchId"/> 商品名称:<input name="searchName"/> <input value="搜索" type="submit"/>
                </form>
            </div>
        </div>
        <!--工具栏/-->

        <!--数据列表-->
        <table id="dataList" class="table table-bordered table-striped table-hover dataTable">
            <thead>
            <tr>
                <th class="sorting_asc">商品编号</th>
                <th class="sorting">商品名称</th>
                <th class="sorting">商品类型</th>
                <th class="sorting">商品价格</th>
                <th class="text-center">操作</th>
            </tr>
            </thead>
            <tbody>
            <c:forEach items="${list}" var="goods">
                <tr>
                    <td>
                        <c:out value="${goods.id}"/>
                    </td>
                    <td>
                        <c:out value="${goods.name}"/>
                    </td>
                    <td>
                        <c:out value="${goods.type}"/>
                    </td>
                    <td>
                        <c:out value="${goods.price}"/>
                    </td>
                    <td>
                        <a href="${pageContext.request.contextPath}/goods?action=delete&id=${goods.id}"
                           class="btn bg-olive btn-xs">删除</a>
                        <a href="${pageContext.request.contextPath}/goods?action=toEdit&id=${goods.id}"
                           class="btn bg-olive btn-xs">修改</a>
                    </td>
                </tr>
            </c:forEach>

            </tbody>
        </table>
        <!--数据列表/-->


    </div>
    <!-- 数据表格 /-->


</div>
</body>
</html>
