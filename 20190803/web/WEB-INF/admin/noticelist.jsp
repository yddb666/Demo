<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="page" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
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
            <li>公告管理</li>
            <li>公告列表</li>
        </ol>
    </div>
    <div style="padding-top: 15px">
        <form class="form-inline" action="后台程序">
            <a href="${pageContext.request.contextPath}/notice?method=toedit" class="btn btn-primary">新增</a>
        </form>
    </div>
    <!-- 用户数据表格 -->
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <table class="table table-bordered table-hover">
            <tr>
                <th>公告id</th>
                <th>公告名</th>
                <th>公告内容</th>
                <th>时间</th>
                <th>状态</th>
                <th>操作</th>
            </tr>
            <c:forEach items="${pagebean.datas }" var="notice">
                <tr>
                    <td>${notice.nid }</td>
                    <td>${notice.nname}</td>
                    <td>${notice.ncontent}</td>
                    <td>
                        <fmt:formatDate value='${notice.ntime}' pattern='yyyy-MM-dd'/></td>
                    <td>${notice.nstate==0?"待发布":""}${notice.nstate==1?"已发布":""}</td>
                    <td>
                        <c:if test="${notice.nstate==0}">
                            <a href="${pageContext.request.contextPath}/notice?method=updateStatus&nid=${notice.nid}&nstate=1"
                               class="btn btn-default">发布</a>
                        </c:if>
                        <a href="${pageContext.request.contextPath}/notice?method=toedit&nid=${notice.nid}"
                           class="btn btn-warning">修改</a>
                        <a href="${pageContext.request.contextPath}/notice?method=delete&nid=${notice.nid}"
                           class="btn btn-danger">删除</a>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
    <!-- 分页标签 -->
    <page:pig ppp="notice?method=list"></page:pig>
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