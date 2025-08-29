<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>大浪神经美图享享</title>
    <link rel="icon" href="${pageContext.request.contextPath}/img/favicon.png"/>
    <!-- Bootstrap css -->
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <!-- jq 和 bt 的js-->
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript"
            charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
    <style type="text/css">
        body {
            background: linear-gradient(to right, #222222, Crimson);
        }

        #minihead:hover {
            animation-name: xuan;
            animation-duration: 2s;
            animation-iteration-count: infinite;
            animation-direction: alternate;
        }

        @keyframes xuan {
            from {
                transform: rotateZ(0deg);
            }
            to {
                transform: rotateZ(360deg);
            }
        }
    </style>
</head>
<body>
<!-- 内置了 许多class 我们仅需要加入 指定的class即可完成效果 -->
<!-- 容器 container container-fluid-->
<div class="container">
    <div class="row" style="padding: 5px;">
        <div class="col-lg-2">
            <img src="img/logo.png"/>
        </div>
        <div class="col-lg-2 col-lg-offset-8 visible-lg visible-md">
            <c:if test="${user!=null}">
                <div class="btn-group">
                    <button type="button" class="btn btn-success dropdown-toggle" data-toggle="dropdown"
                            aria-haspopup="true" aria-expanded="false">
                        用户中心 <span class="caret"></span>
                    </button>
                    <ul class="dropdown-menu">
                        <li style="text-align: center;">
                            <img src="http://localhost:9090/${user.uphoto}" width="100px" height="100px" style="border-radius: 50%;"/><br/>
                                ${user.unick}
                        </li>
                        <li role="separator" class="divider"></li>
                        <li><a href="${pageContext.request.contextPath}/userservlet?method=toedit&uid=${user.uid}" target="mainwork">个人信息</a></li>
                        <li><a href="${pageContext.request.contextPath}/userservlet?method=toavatar"  target="mainwork">修改头像</a></li>
                        <li role="separator" class="divider"></li>
                        <li><a href="${pageContext.request.contextPath}/userservlet?method=logout">退出登录</a></li>
                    </ul>
                </div>
                <img src="${user.uphoto}" width="36px" height="36px" style="border-radius: 5px;" id="minihead"/>
            </c:if>
        </div>
    </div>
</div>
<!-- 导航-->
<div class="container">
    <nav class="navbar navbar-default" style="background-color: transparent;">
        <div class="container-fluid">
            <div class="navbar-header">
                <button type="button" class="navbar-toggle collapsed" data-toggle="collapse"
                        data-target="#bs-example-navbar-collapse-1" aria-expanded="false">
                    <span class="sr-only">Toggle navigation</span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                    <span class="icon-bar"></span>
                </button>
                <a class="navbar-brand" href="#">大浪浪曦</a>
            </div>

            <!-- Collect the nav links, forms, and other content for toggling -->
            <div class="collapse navbar-collapse" id="bs-example-navbar-collapse-1">
                <ul class="nav navbar-nav">
                    <li><a href="${pageContext.request.contextPath}/notice?method=find" target="mainwork">公告<span class="sr-only">(current)</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/picture?method=picturelist&nowpage=1" target="mainwork">查看图片<span class="sr-only">(current)</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/picture?method=raiselist&end=3" target="mainwork">点赞排行榜<span class="sr-only">(current)</span></a></li>
                    <c:if test="${user!=null}">
                    <li><a href="${pageContext.request.contextPath}/picture?method=list&uid=${user.uid}&nowpage=1" target="mainwork">我的分享<span class="sr-only">(current)</span></a></li>
                    <li><a href="${pageContext.request.contextPath}/picture?method=toadd" target="mainwork">分享图片<span class="sr-only">(current)</span></a></li>
                    </c:if>
                </ul>
                <ul class="nav navbar-nav navbar-right">
                    <%--为了减少servlet设计量,统一使用admin这个servlet来处理 admin相关的一切操作. --%>
                    <c:if test="${user==null}">
                        <li><a href="${pageContext.request.contextPath}/adminlogin.jsp">管理登录</a></li>
                        <li><a href="${pageContext.request.contextPath}/userlogin.jsp">用户登录</a></li>
                    </c:if>
                </ul>
            </div><!-- /.navbar-collapse -->
        </div><!-- /.container-fluid -->
    </nav>
</div>
<div class="container">
    <div class="row">
        <div class="col-lg-12 col-sm-12 col-xs-12" style="height: 480px;">
            <!-- iframe mainwork-->
            <div style="height:600px;">
                <iframe frameborder="0" height="600px" width="100%" scrolling="auto" src="${pageContext.request.contextPath}/picture?method=indexlist&end=8" name="mainwork"></iframe>
            </div>
        </div>
    </div>
</div>
<!-- 轮播图 -->
<div class="container">
    <div></div>
    <!-- 6个大格子的商品图片 ,课程介绍 -->
    <!-- footer-->
    <div class="container">
        <div>
            <h4 style="text-align: center;">
                <a href="#">友情链接</a>
                <a href="#">百度</a>
                <a href="#">先锋影音</a>
                <a href="#">码云</a>
                <a href="#">mvn仓库</a>
            </h4>
            <p style="text-align: center; color: white;">
                &copy; 中国大浪技术信息公司. 鲁ICP 20190609.
            </p>
        </div>
    </div>
</div>
</body>
</html>