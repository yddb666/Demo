<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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
            <li>管理员管理</li>
            <li>管理员列表</li>
        </ol>
    </div>
    <!-- 用户数据表格 -->
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <table class="table table-bordered table-hover">
            <tr>
                <th>管理员id</th>
                <th>用户名</th>
                <th>密码</th>
                <th>角色</th>
                <th>操作</th>
            </tr>
            <c:forEach items="${pagebean.datas }" var="role">
                <tr>
                    <td>${role.aid}</td>
                    <td>${role.aname}</td>
                    <td>${role.apassword}</td>
                    <td>${role.rname}</td>
                    <td>
                        <c:if test="${role.rname eq '超级管理员'}">
                            <a href="${pageContext.request.contextPath}/admin?method=updateRole&rid=2&aid=${role.aid}"
                               class="btn btn-default">设为普通管理员</a>
                        </c:if>
                        <c:if test="${role.rname eq '普通管理员'}">
                            <a href="${pageContext.request.contextPath}/admin?method=updateRole&rid=1&aid=${role.aid}"
                               class="btn btn-default">设为超级管理员</a>
                        </c:if>
                        <a href="${pageContext.request.contextPath}/admin?method=toedit&aid=${role.aid}" class="btn btn-default">修改密码</a>
                        <%--<div class="btn-group">--%>
                            <%--<button type="button" class="btn btn-default dropdown-toggle" data-toggle="dropdown">状态--%>
                                <%--<span class="caret"></span>--%>
                            <%--</button>--%>
                            <%--<ul class="dropdown-menu" role="menu">--%>
                                <%--<li>--%>
                                    <%--<a href="${pageContext.request.contextPath}/admin?method=updateStatus&rid=2">可用</a>--%>
                                <%--</li>--%>
                                <%--<li>--%>
                                    <%--<a href="${pageContext.request.contextPath}/admin?method=updateStatus&rid=2">冻结</a>--%>
                                <%--</li>--%>
                                <%--<li>--%>
                                    <%--<a href="${pageContext.request.contextPath}/admin?method=updateStatus&rid=2">注销</a>--%>
                                <%--</li>--%>
                            <%--</ul>--%>
                        <%--</div>--%>
                    </td>
                </tr>
            </c:forEach>
        </table>
    </div>
    <page:pig ppp="admin?method=list"></page:pig>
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