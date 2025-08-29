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

<%@ include file="/commons/header.jsp" %>
<div id="row" class="text-center">
    <div class="col-md-12"><h2>${entity.title}</h2></div>
    <div class="col-md-3">发布者:${entity.createUser}</div>
    <div class="col-md-3">发布时间:${entity.createDate}</div>
    <div class="col-md-3">分类:${typeMap["type".concat(entity.type)]}</div>
    <c:if test="${empty favorite || !favorite}">
        <div class="col-md-3"><a
                href="${pageContext.request.contextPath}/information/favorite?id=${entity.id}&status=true">收藏</a></div>
    </c:if>
    <c:if test="${not empty favorite && favorite}">
        <div class="col-md-3"><a
                href="${pageContext.request.contextPath}/information/favorite?id=${entity.id}&status=false">取消收藏</a>
        </div>
    </c:if>
    <div class="col-md-12 yddb-row2"></div>
    <div class="col-md-12">${entity.content}</div>
    <div class="col-md-12" style="padding-top: 30px;">
        <form class="bs-example bs-example-form" method="post" action="${pageContext.request.contextPath}/comment/save" role="form">
            <div class="input-group">
                <input type="text" class="form-control" name="comment">
                <input type="hidden" name="information" value="${entity.id}">
                <span class="input-group-btn">
                        <button class="btn btn-default" type="submit">发表评论</button>
                    </span>
            </div><!-- /input-group -->
        </form>
    </div>
</div>
<div id="row">
    <div class="col-md-12 yddb-row1">
        <img src="${pageContext.request.contextPath}/images/icon_6.jpg" alt="">
        <span>评论区</span>
    </div>
    <c:forEach items="${comment}" var="comment">


    <div class="col-md-12">
        <div class="panel panel-default">
            <div class="panel-heading">
                <h3 class="panel-title">
                    ${comment.createDate}---${comment.createUser}
                </h3>
            </div>
            <div class="panel-body">
                    ${comment.comment}
            </div>
        </div>
    </div>
    </c:forEach>
</div>

</body>
</html>