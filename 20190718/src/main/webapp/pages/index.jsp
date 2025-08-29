<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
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
<div class="banner2"><img src="${pageContext.request.contextPath}/img/4081a2b5-b741-4fca-9cc0-352dcede7b49_0.jpg"/>
</div>
<div id="fromBox" class="fromBox">
    <form action="${pageContext.request.contextPath}/order/findLottery" method="post" onsubmit="return toSubmit()">
        <div class="from">
            <input type="text" id="name" name="name" placeholder="姓名">
            <input type="text" id="phone" name="phone" placeholder="电话">
        </div>

        <button id="btn-lq" class="btn3">确定</button>
    </form>

</div>
<script type="text/javascript">
    function toSubmit() {
        if ($("#name").val() == "" || $("#phone").val() == "") {
            return false;
        }
        return true;
    }
</script>
<script
        src="${pageContext.request.contextPath}/plugins/jQuery/jquery-2.2.3.min.js"></script>
</body>
</html>