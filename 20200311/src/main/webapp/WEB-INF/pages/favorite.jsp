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

<div id="row">
    <div class="col-md-12 yddb-row1">
        <img src="${pageContext.request.contextPath}/images/icon_6.jpg" alt="">
        <span>我的收藏</span>
    </div>
    <div class="col-md-12" style="padding: 10px 0 0 0">
        <c:forEach var="information" items="${list}">
        <div class="col-sm-6 col-md-2">
            <a href="${pageContext.request.contextPath}/information/show?id=${information.id}">
                <div class="thumbnail">
                    <%--<img src="${pageContext.request.contextPath}/images/jiangxuan_4.jpg"--%>
                    <img src="${information.image}"
                         alt="通用的占位符缩略图">
                    <div class="caption">
                        <h3>${information.title}</h3>
                    </div>
                </div>
            </a>
        </div>
        </c:forEach>
    </div>
</div>
<script>
    $('#carousel-example-generic').carousel()
</script>
</body>
</html>