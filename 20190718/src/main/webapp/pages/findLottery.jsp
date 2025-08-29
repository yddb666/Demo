<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">

    <title>超市</title>
    <meta content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no" name="viewport">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/findLottery.css">
</head>
<body>
<div id="wrap">
    <div class="banner2"><img src="${pageContext.request.contextPath}/img/4081a2b5-b741-4fca-9cc0-352dcede7b49_0.jpg"/>
    </div>
    <div class="tabsbox tabsbox2">
        <div class="title1">个人免单</div>
        <c:forEach items="${list1}" var="order">
            <div class="Prize">
                <p>金额:${order.money}</p>
                <div>下单时间:<fmt:formatDate value="${order.createDate}"
                                          pattern="yyyy-MM-dd HH:mm:ss"/></div>
            </div>

        </c:forEach>
        <c:if test="${fn:length(list1)==0}">
            <div class="Prize">
                <div>未中奖</div>
            </div>
        </c:if>
    </div>
    <div class="tabsbox tabsbox2">
        <div class="title1">总店免单</div>
        <c:forEach items="${list2}" var="order">
            <div class="Prize">
                <p>金额:${order.money}</p>
                <div>下单时间:<fmt:formatDate value="${order.createDate}"
                                          pattern="yyyy-MM-dd HH:mm:ss"/></div>
            </div>
        </c:forEach>
        <c:if test="${fn:length(list2)==0}">
            <div class="Prize">
                <div>未中奖</div>
            </div>
        </c:if>
    </div>
</div>
</body>
</html>