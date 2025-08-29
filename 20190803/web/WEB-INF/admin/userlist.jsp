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
    <div style="padding :10px 3px;height: 40px;">
        <ol class="breadcrumb">
            <li>用户管理</li>
            <li>用户列表</li>
        </ol>
    </div>
    <div style="padding-top: 15px">
        <form class="form-inline" action="后台程序">
            <div class="form-group">
                <input type="text" class="form-control" id="myserach"
                       name="myserach" placeholder="模糊查询">
            </div>
            <button type="submit" class="btn btn-default">查询</button>
        </form>
    </div>
    <!-- 用户数据表格 -->
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <table class="table table-bordered table-hover">
            <tr>
                <th>用户id</th>
                <th>用户名</th>
                <th>密码</th>
                <th>昵称</th>
                <th>性别</th>
                <th>生日</th>
                <th>邮箱</th>
                <th>头像</th>
                <th>状态</th>
                <th>操作</th>
            </tr>
            <c:forEach items="${pagebean.datas }" var="user">
                <tr>
                    <td>${user.uid }</td>
                    <td>${user.uname}</td>
                    <td>${user.upassword}</td>
                    <td>${user.unick}</td>
                    <td>${user.usex==0?"男":"女"}</td>
                    <td>${user.ubirthday}</td>
                    <td>${user.uemail}</td>
                    <td><img width="40px" height="40px"
                             src="http://localhost:9090/meitu/photo/${user.uphoto }"/></td>
                    <td>${user.ustate==1?"可用":""}${user.ustate==2?"冻结":""}${user.ustate==3?"注销":""}</td>
                    <td>
                        <div class="btn-group">
                            <button type="button" class="btn btn-default dropdown-toggle" data-toggle="dropdown">状态
                                <span class="caret"></span>
                            </button>
                            <ul class="dropdown-menu" role="menu">
                                <li>
                                    <a href="${pageContext.request.contextPath}/userservlet?method=updatestatus&ustate=1&uid=${user.uid }">可用</a>
                                </li>
                                <li>
                                    <a href="${pageContext.request.contextPath}/userservlet?method=updatestatus&ustate=2&uid=${user.uid }">冻结</a>
                                </li>
                                <li class="${adminrole.rname eq "普通管理员"?"disabled":""}">
                                    <a  href="${pageContext.request.contextPath}/userservlet?method=updatestatus&ustate=3&uid=${user.uid }">注销</a>
                                </li>
                            </ul>
                        </div>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
    <!-- 分页标签 -->
    <page:pig ppp="userservlet?method=userlist"></page:pig>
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