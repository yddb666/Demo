<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://"
            + request.getServerName() + ":" + request.getServerPort()
            + path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <base href="<%=basePath%>">

    <title>修改活动</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/AdminLTE.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/skins/_all-skins.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="${pageContext.request.contextPath}/plugins/jQuery/jquery-2.2.3.min.js"></script>
    <script src="${pageContext.request.contextPath}/plugins/bootstrap/js/bootstrap.min.js"></script>

</head>


<body class="hold-transition skin-red sidebar-mini">
<!-- .box-body -->
<nav class="navbar navbar-inverse" role="navigation">
    <div class="container-fluid">
        <div class="navbar-header">
            <a class="navbar-brand" href="#">XXX社团</a>
        </div>
        <div>
            <ul class="nav navbar-nav">
                <c:if test="${LoginUser.role eq '社团管理员'}">
                    <li><a href="${pageContext.request.contextPath}/user?action=list&page=1&size=5">用户管理</a></li>
                </c:if>
                <li><a href="${pageContext.request.contextPath}/activity?action=list&page=1&size=5">活动管理</a></li>
                <li><a href="${pageContext.request.contextPath}/user?action=toEdit&id=${LoginUser.id}">个人信息</a></li>
            </ul>
        </div>
    </div>
</nav>
<div class="box-header with-border">
    <h3 class="box-title">修改活动</h3>
</div>

<div class="box-body">

    <div class="col-md-4"></div>
    <div class="col-md-4">
        <form class="form-horizontal" method="post"
              action="${pageContext.request.contextPath}/activity?action=saveOrUpdate">
            <input type="hidden" name="id" value="${activity.id}">
            <div class="box-body">
                <div class="form-group">
                    <label for="title" class="col-sm-3 control-label">主题</label>
                    <div class="col-sm-9">
                        <input type="text" class="form-control" id="title" value="${activity.title}" name="title" placeholder="主题">
                    </div>
                </div>
                <div class="form-group">
                    <label for="content" class="col-sm-3 control-label">内容</label>
                    <div class="col-sm-9">
                        <input type="text" class="form-control" id="content" value="${activity.content}" name="content" placeholder="内容">
                    </div>
                </div>
                <div class="form-group">
                    <label for="date" class="col-sm-3 control-label">时间</label>
                    <div class="col-sm-9">
                        <input type="date" class="form-control" id="date" name="date" value="${activity.date}" placeholder="时间">
                    </div>
                </div>
                <input type="hidden" name="num" value="${activity.num}">
                <div class="form-group">
                    <label for="total" class="col-sm-3 control-label">人数</label>
                    <div class="col-sm-9">
                        <input type="text" class="form-control" id="total" name="total" value="${activity.total}" placeholder="人数">
                    </div>
                </div>
                <div class="box-footer">
                    <button type="submit" class="btn btn-info pull-right">保存</button>
                </div>
            </div>
        </form>
    </div>
</div>

<!-- /.box-body -->
</body>


</html>