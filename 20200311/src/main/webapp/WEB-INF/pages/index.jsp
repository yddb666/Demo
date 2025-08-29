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
    <div id="carousel-example-generic" class="carousel slide" data-ride="carousel" data-interval="2000">
        <!-- Indicators -->
        <ol class="carousel-indicators">
            <c:forEach items="${advertisingList}" var="advertising" varStatus="advertisingIndex" end="4">
                <li data-target="#carousel-example-generic" data-slide-to="${advertisingIndex.index}"
                    class="<c:if test="${advertisingIndex.index eq 0}">active</c:if>"></li>
            </c:forEach>
        </ol>
        <!-- Wrapper for slides -->
        <div class="carousel-inner" role="listbox">
            <c:forEach items="${advertisingList}" var="advertising" varStatus="advertisingIndex" end="4">
                <div class="item <c:if test="${advertisingIndex.index eq 0}">active</c:if>">
                        <img src="${advertising.image}" alt="" style="height: 600px">
                </div>
            </c:forEach>
        </div>
        <!-- Controls -->
        <a class="left carousel-control" href="#carousel-example-generic" role="button" data-slide="prev">
            <span class="glyphicon glyphicon-chevron-left" aria-hidden="true"></span>
            <span class="sr-only">Previous</span>
        </a>
        <a class="right carousel-control" href="#carousel-example-generic" role="button" data-slide="next">
            <span class="glyphicon glyphicon-chevron-right" aria-hidden="true"></span>
            <span class="sr-only">Next</span>
        </a>
    </div>
</div>
<c:forEach items="${typeData}" var="type">
    <div id="row">
        <div class="col-md-12 yddb-row1">
            <img src="images/icon_6.jpg" alt="">
            <span>${type.type.name}</span>
        </div>
        <div class="col-md-12" style="padding: 10px 0 0 0">
            <c:forEach items="${type.list}" var="information" end="5">
                <div class="col-sm-6 col-md-2">
                    <a href="${pageContext.request.contextPath}/information/show?id=${information.id}">
                        <div class="thumbnail">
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

</c:forEach>

<script>
    $('#carousel-example-generic').carousel()
</script>
</body>
</html>