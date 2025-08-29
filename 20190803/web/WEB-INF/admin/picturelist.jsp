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

    <div style="padding-top: 15px">
        <form class="form-inline"  action="${pageContext.request.contextPath}/picture">
            <div class="form-group">
                <input type="hidden" name="method" value="list">
                <input type="hidden" name="uid" value="${user.uid}">
                <input type="hidden" name="nowpage" value="1">
                图片名/图片描述:
                <input type="text" class="form-control" id="myserach"
                       name="search" value="${search}" placeholder="模糊查询">
            </div>
            <button type="submit" class="btn btn-default">查询</button>
        </form>
    </div>
    <!-- 用户数据表格 -->
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <table class="table table-bordered table-hover">
            <tr>
                <th>图片id</th>
                <th>图片名</th>
                <th>图片路径</th>
                <th>图片分类</th>
                <th>点赞数</th>
                <th>图片描述</th>
                <th>效果</th>
            </tr>
            <c:forEach items="${pagebean.datas }" var="picture">
                <tr>
                    <td>${picture.pid }</td>
                    <td>${picture.pname}</td>
                    <td>${picture.ppath}</td>
                    <td>${picture.cid}</td>
                    <td>${picture.praise}</td>
                    <td>${picture.pdisplay}</td>
                    <td><img width="40px" height="40px"
                             src="${picture.ppath}"/></td>
                </tr>
            </c:forEach>
        </table>
    </div>
    <!-- 分页标签 -->
    <page:pig ppp="picture?method=list&uid=${user.uid}&search=${search}"></page:pig>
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