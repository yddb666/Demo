<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
  <head>
    <meta charset="utf-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>用户登录</title>
    <link rel="icon" href="${pageContext.request.contextPath}/img/favicon.png"/>
    <!-- Bootstrap css -->
    <link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
    <!-- jq 和 bt 的js-->
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
    <style type="text/css">
    	.myloginbox{
    		border: 2px solid #222222; border-radius:10px ; padding-bottom: 10px;
    	}
    	.myloginbox:hover{
    		transition-duration: 0.5s;
    		border: 2px solid crimson;
    		box-shadow: 3px 3px 3px white;
    	}
    </style>
  </head>
  <body>
		<!-- 背景轮播-->
    <div class="container-fluid" style="position: absolute;left: 0px; top:0px;z-index: -1;">
		  <div id="carousel-example-generic" class="carousel slide" data-ride="carousel" data-interval="3000">
			  <!-- Wrapper for slides -->
			  <div class="carousel-inner" role="listbox">
			    <div class="item active">
			      <img src="${pageContext.request.contextPath}/img/banner00.jpg" alt="...">
			    </div>
			    <div class="item">
			      <img src="${pageContext.request.contextPath}/img/banner01.jpg" alt="...">
			    </div>
			    <div class="item">
			      <img src="${pageContext.request.contextPath}/img/banner02.jpg" alt="...">
			    </div>
			    <div class="item">
			      <img src="${pageContext.request.contextPath}/img/banner03.jpg" alt="...">
			    </div>
			    <div class="item">
			      <img src="${pageContext.request.contextPath}/img/banner04.jpg" alt="...">
			    </div>
			  </div>
			</div>
    </div>
    <!-- login box-->
    <div class="container">
    	<div class="row" style="padding-top: 50px;">
    		<div class="col-lg-4 col-lg-offset-4 col-md-6 col-md-offset-3 col-sm-12 myloginbox">
    			
    			<h2 style="color: white;" class="text-center">美图前台用户登录</h2>
    			<h2 style="color: red;" class="text-center">${msg }</h2>
    			<form action="${pageContext.request.contextPath}/userservlet?method=login" method="post">
					  <div class="form-group">
					    <label for="uname">username</label>
					    <input type="text" class="form-control" id="uname" name="uname" placeholder="username">
					  </div>
					  <div class="form-group">
					    <label for="upassword">Password</label>
					    <input type="password" class="form-control" id="upassword" name="upassword" placeholder="Password">
					  </div>
					  <div class="checkbox">
					    <label>
					      <input type="checkbox" name="remeberme"> 记住密码
					    </label>
					  </div>
					  <button type="submit" class="btn btn-default btn-info btn-block">Submit</button>
					  <a  href="${pageContext.request.contextPath}/userregister.jsp" type="submit" class="btn btn-danger btn-info btn-block">注册</a>
					</form>
					
    		</div>
    	</div>
    </div>
  </body>
</html>