<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
  </head>
  <body>

	<div class="container-fluid" style="padding-top: 15px">
		<form acti on="${pageContext.request.contextPath}/userservlet?method=update" method="post">
			<div class="form-group">
				<label>用户id</label>
				<input type="hidden"  name="uid" value="${user.uid}">
				${user.uid}
			</div>
			<div class="form-group">
				<label>用户名</label>
				<input type="hidden"  name="uname" value="${user.uname}">
				${user.uname}
			</div>
			<div class="form-group">
				<label for="password">密码</label>
				<input type="password" id="password" name="upassword" value="${user.upassword}">
			</div>
			<div class="form-group">
				<label for="nick">昵称</label>
				<input type="text" id="nick" name="unick" value="${user.unick}">
			</div>
			<div class="form-group">
				<label for="sex">性别</label>
				男<input type="radio" id="sex" name="usex" value="0" ${user.usex==0?"checked":""}>
				女<input type="radio"  name="usex" value="1" ${user.usex==1?"checked":""}>
			</div>
			<div class="form-group">
				<label for="birthday">生日</label>
				<input type="date" id="birthday" name="ubirthday" value="${user.ubirthday}">
			</div>
			<div class="form-group">
				<label for="email">邮箱</label>
				<input type="text" id="email" name="uemail" value="${user.uemail}">
			</div>
			<button type="submit" class="btn btn-default">保存</button>
			<a href="${pageContext.request.contextPath}/userservlet?method=updatestatu&sustate=1&uid=${user.uid}" class="btn btn-link">注销用户</a>
		</form>

	</div>
</body>
  
</html>