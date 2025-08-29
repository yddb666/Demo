<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="page" %>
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
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <div class="row">
            <c:if test="${is}">
            <p class="text-right"><a href="${pageContext.request.contextPath}/picture?method=indexlist&end=32" class="btn btn-default" role="button">
            更多
        </a></p></c:if>
            <c:forEach items="${list}" var="picture">
            <div class="col-md-3">
                <a href="#" class="thumbnail">
                    <img src="${picture.ppath}">
                </a>
                <div class="caption">
                    <p>
                        <a href="${pageContext.request.contextPath}/picture?method=updateRaise&pid=${picture.pid}" class="btn btn-default" role="button">
                            点赞
                        </a>
                    </p>
                </div>
            </div>
            </c:forEach>
        </div>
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