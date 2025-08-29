<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>前端首页</title>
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

        .panel-default {
            background-color: #222222;
        }

        .panel-body a {
            color: white;
        }
    </style>
</head>
<body>
<!-- 内置了 许多class 我们仅需要加入 指定的class即可完成效果 -->
<!-- 容器 container container-fluid-->
<div class="container">
    <div class="row" style="padding: 5px;">
        <div class="col-lg-2">
            <img src="${pageContext.request.contextPath}/img/logo.png"/>
        </div>
        <div class="col-lg-2 col-lg-offset-8 visible-lg visible-md">

            <div class="btn-group">
                <button type="button" class="btn btn-success dropdown-toggle" data-toggle="dropdown"
                        aria-haspopup="true" aria-expanded="false">
                    用户中心 <span class="caret"></span>
                </button>
                <ul class="dropdown-menu">
                    <li style="text-align: center;">
                        <img src="${pageContext.request.contextPath}/img/head.jpg" width="100px" height="100px"
                             style="border-radius: 50%;"/><br/>
                        ${adminrole.aname } - ${adminrole.rname }
                    </li>
                    <li role="separator" class="divider"></li>
                    <li><a href="#">个人信息</a></li>
                    <li><a href="#">修改密码</a></li>
                    <li role="separator" class="divider"></li>
                    <li><a href="#">退出登录</a></li>
                </ul>
            </div>
            <img src="${pageContext.request.contextPath}/img/head.jpg" width="36px" height="36px"
                 style="border-radius: 5px;" id="minihead"/>

        </div>
    </div>
</div>
<!-- main-->
<div class="container">
    <div class="row">
        <div class="col-lg-2 col-sm-12 col-xs-12" style="height: 480px;">
            <!-- 手风琴式的 超链接-->
            <div class="panel-group" id="accordion" role="tablist" aria-multiselectable="true">
                <div class="panel panel-default">
                    <div class="panel-heading" role="tab" id="headingOne">
                        <a class="btn btn-block btn-info" role="button" data-toggle="collapse" data-parent="#accordion"
                           href="#collapseOne" aria-expanded="true" aria-controls="collapseOne">
                            用户管理
                        </a>
                    </div>
                    <div id="collapseOne" class="panel-collapse collapse in" role="tabpanel"
                         aria-labelledby="headingOne">
                        <div class="panel-body">
                            <!-- target: iframe的名字 -->
                            <a href="${pageContext.request.contextPath}/userservlet?method=userlist&nowpage=1"
                               target="mainwork" class="btn btn-block btn-success">用户列表</a><br/>
                            <a href="${pageContext.request.contextPath}/toPageServlet?method=adduser"
                               class="btn btn-block btn-success">用户新增</a><br/>
                        </div>
                    </div>
                </div>
                <div class="panel panel-default">
                    <div class="panel-heading" role="tab" id="headingTwo">
                        <a class="collapsed btn btn-block btn-info" role="button" data-toggle="collapse"
                           data-parent="#accordion" href="#collapseTwo" aria-expanded="false"
                           aria-controls="collapseTwo">
                            公共管理
                        </a>
                    </div>
                    <div id="collapseTwo" class="panel-collapse collapse" role="tabpanel" aria-labelledby="headingTwo">
                        <div class="panel-body">
                            <a href="${pageContext.request.contextPath}/notice?method=list&nowpage=1"
                               class="btn btn-block btn-success" target="mainwork">公告列表</a><br/>
                        </div>
                    </div>
                </div>
                <div class="panel panel-default">
                    <div class="panel-heading" role="tab" id="headingThree">
                        <a class="collapsed btn btn-block btn-info" role="button" data-toggle="collapse"
                           data-parent="#accordion" href="#collapseThree" aria-expanded="false"
                           aria-controls="collapseThree">
                            分类管理
                        </a>
                    </div>
                    <div id="collapseThree" class="panel-collapse collapse" role="tabpanel"
                         aria-labelledby="headingThree">
                        <div class="panel-body">
                            <a href="${pageContext.request.contextPath}/category?method=list&pid=0"
                               class="btn btn-block btn-success" target="mainwork">分类列表</a><br/>
                        </div>
                    </div>
                </div>
                <div class="panel panel-default">
                    <div class="panel-heading" role="tab" id="heading4">
                        <a class="collapsed btn btn-block btn-info" role="button" data-toggle="collapse"
                           data-parent="#accordion" href="#collapse4" aria-expanded="false"
                           aria-controls="collapse4">
                            管理员管理
                        </a>
                    </div>
                    <div id="collapse4" class="panel-collapse collapse" role="tabpanel"
                         aria-labelledby="heading4">
                        <div class="panel-body">
                            <a href="${pageContext.request.contextPath}/admin?method=list&nowpage=1"
                               class="btn btn-block btn-success" target="mainwork">管理员列表</a><br/>
                        </div>
                    </div>
                </div>
            </div>
        </div>
        <div class="col-lg-10 col-sm-12 col-xs-12" style="height: 480px;">
            <!-- iframe mainwork-->
            <div style="height:440px;">
                <iframe frameborder="0" height="440px" width="100%" scrolling="auto" name="mainwork"></iframe>
            </div>
        </div>
    </div>
</div>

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