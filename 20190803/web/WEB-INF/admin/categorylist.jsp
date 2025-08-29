<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>userlist</title>
    <link rel="icon" href="${pageContext.request.contextPath}/img/favicon.png"/>
    <!-- Bootstrap css -->
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <!-- jq 和 bt 的js-->
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript"
            charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
</head>
<body>

<div class="container-fluid">
    <div style="padding :10px 3px;height: 40px;">
        <ol class="breadcrumb">
            <li>分类管理</li>
            <li>分类列表</li>
        </ol>
    </div>
    <div style="padding-top: 15px">
        <a href="${pageContext.request.contextPath}/category?method=toedit&pid=${pid}" class="btn btn-primary">新增</a>
    </div>
    <!-- 用户数据表格 -->
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <table class="table table-bordered table-hover">
            <tr>
                <th>分类id</th>
                <th>分类名</th>
                <th>操作</th>
            </tr>
            <c:forEach items="${list }" var="category">
                <tr>
                    <td>${category.cid}</td>
                    <td>${category.cname}</td>
                    <td>
                        <c:if test="${category.pid==0}">
                            <a href="${pageContext.request.contextPath}/category?method=list&pid=${category.cid}"
                               class="btn btn-default">查询小分类</a>
                        </c:if>
                        <c:if test="${category.pid!=0}">
                            <a href="${pageContext.request.contextPath}/category?method=list&pid=0"
                               class="btn btn-default">返回上级</a>
                        </c:if>
                        <a href="${pageContext.request.contextPath}/category?method=toedit&cid=${category.cid}" class="btn btn-warning">修改</a>
                        <a href="${pageContext.request.contextPath}/category?method=delete&cid=${category.cid}" class="btn btn-danger">删除</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
</div>

</body>
<script type="text/javascript">
    $("table tr").hover(
        function () {
            $(this).addClass("info");
        },
        function () {
            $(this).removeClass("info");
        }
    );
</script>
</html>