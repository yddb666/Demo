<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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

<div class="container-fluid" style="padding-top: 15px">
    <form role="form" method="post" action="${pageContext.request.contextPath}/notice?method=add">
        <input type="hidden" class="form-control" id="nid" value="${notice.nid}" name="nid" >
        <input type="hidden" class="form-control" id="nstate" value="${notice.nstate}" name="nstate" >
        <div class="form-group">
            <label for="nname">公告名</label>
            <input type="text" class="form-control" id="nname" value="${notice.nname}" name="nname"
                   placeholder="请输入名称">
        </div>
        <div class="form-group">
            <label for="ncontent">公告内容</label>
            <input type="text" class="form-control" id="ncontent" value="${notice.ncontent}" name="ncontent"
                   placeholder="请输入内容">
        </div>
        <div class="form-group">
            <label for="ntime">时间</label>
            <input type="date" class="form-control" id="ntime" value="<fmt:formatDate value="${notice.ntime}" pattern="yyyy-MM-dd"/>" name="time"
                   placeholder="请输入日期">
        </div>
        <button type="submit" class="btn btn-default">提交</button>
    </form>

</div>

</body>

</html>