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
		<section class="content">
			<div class="error-page">
				<div class="error-content">
					<h3><i class="fa fa-warning text-yellow"></i>${msg}</h3>
					<p>
						<a href="${pageContext.request.contextPath}${url}">点击返回</a>
					</p>

				</div>
				<!-- /.error-content -->
			</div>
			<!-- /.error-page -->
		</section>
	</div>
</body>
  
</html>