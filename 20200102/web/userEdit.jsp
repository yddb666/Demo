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

    <title>修改用户</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/AdminLTE.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/skins/_all-skins.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="${pageContext.request.contextPath}/plugins/jQuery/jquery-2.2.3.min.js"></script>
    <script src="${pageContext.request.contextPath}/plugins/bootstrap/js/bootstrap.min.js"></script>

</head>


<body class="hold-transition skin-red sidebar-mini">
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
<!-- .box-body -->
<div class="box-header with-border">
    <h3 class="box-title">修改用户</h3>
</div>

<div class="box-body">
    <div class="col-md-4"></div>
    <div class="col-md-4">
        <form class="form-horizontal" method="post" action="${pageContext.request.contextPath}/user?action=saveOrUpdate">
            <div class="box-body">
                     <input type="hidden" name="id" value="${user.id}">
                    <div class="form-group">
                        <label for="username" class="col-sm-3 control-label">名称</label>
                        <div class="col-sm-9">
                            <input type="text" class="form-control" id="username" name="username" value="${user.username}" placeholder="名称">
                        </div>
                    </div>
                <div class="form-group">
                    <label for="password" class="col-sm-3 control-label">密码</label>
                    <div class="col-sm-9">
                        <input type="password" class="form-control" id="password" name="password" value="${user.password}"  placeholder="密码">
                    </div>
                </div>
                <div class="form-group">
                    <label for="phone" class="col-sm-3 control-label">手机</label>
                    <div class="col-sm-9">
                        <input type="text" class="form-control" id="phone" name="phone" value="${user.phone}" placeholder="手机">
                    </div>
                </div>
                <div class="form-group">
                    <label for="sex" class="col-sm-3 control-label">性别</label>
                    <div class="radio col-sm-9">
                        <label>
                            <input type="radio" name="sex"  value="1" ${user.sex==1?'checked':''}>男
                        </label>
                        <label>
                            <input type="radio" name="sex"  value="0" ${user.sex==0?'checked':''}>女
                        </label>
                    </div>
                </div>
                <div class="form-group">
                    <label for="email" class="col-sm-3 control-label">邮箱</label>
                    <div class="col-sm-9">
                        <input type="text" class="form-control" id="email" name="email" value="${user.email}" placeholder="邮箱">
                    </div>
                </div>
                <div class="form-group">
                    <label for="birthday" class="col-sm-3 control-label">生日</label>
                    <div class="col-sm-9">
                        <input type="date" class="form-control" id="birthday" name="birthday" value="${user.birthday}" placeholder="生日">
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