<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">

	<head>
		<meta charset="utf-8">
		<meta http-equiv="X-UA-Compatible" content="IE=edge">
		<meta name="viewport" content="width=device-width, initial-scale=1">
		<title>前端首页</title>
		<link rel="icon" href="${pageContext.request.contextPath}/img/favicon.png" />
		<!-- Bootstrap css -->
		<link href="${pageContext.request.contextPath}/css/bootstrap.css" rel="stylesheet">
		<!-- jq 和 bt 的js-->
		<script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript" charset="utf-8"></script>
		<script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
		<style type="text/css">
			.myform{border: 2px dashed crimson; padding-bottom: 10px; border-radius: 20px;}
			.error{color: red;}
			.succok{color: green;}
		</style>
	</head>

	<body>

		<div class="container">
			<div class="row">
				<div style="height: 30px;"></div>
				<div class="col-lg-4 col-lg-offset-4 col-md-4 col-md-offset-4 col-sm-12 col-xs-12 myform">
					<h2 class="text-center" style="font-family: '楷体';">注册</h2>
					<form action="${pageContext.request.contextPath}/userservlet?method=register" id="regeForm" method="post">
				<div class="form-group">
					<label for="uname">username</label>
					<input type="text" class="form-control" id="uname" name="uname" placeholder="username" 
						required="required" pattern="^(?![a-zA-Z]+$)[a-zA-Z][0-9a-zA-Z]{3,7}$">
					<span class="help-block error" id="unamespan"></span>
				</div>
				<div class="form-group">
					<label for="nick">nick</label>
					<input type="text" class="form-control" id="nick" name="unick" placeholder="nick" 
						required="required" pattern="^[A-Z]{3,7}|[\u4e00-\u9af5]{2,10}$">
					<span class="help-block error" id="nickspan"></span>
				</div>
				<div class="form-group">
					<label for="upassword">password</label>
					<input type="password" class="form-control" id="upassword" name="upassword" placeholder="Password" 
						required="required" pattern="^[0-9A-Za-z]{4,8}$">
					<span class="help-block error"></span>
				</div>
				<div class="form-group">
					<label for="repassword">repassword</label>
					<input type="password" class="form-control" id="repassword" name="repassword" placeholder="rePassword">
					<span class="help-block error"></span>
				</div>
				<div class="form-group">
					<label for="sex">sex</label>
					<label class="radio-inline">
					  <input type="radio" name="usex" id="sex1" value="1">女
					</label>
					<label class="radio-inline">
					  <input type="radio" name="usex" id="sex2" value="2">男
					</label>
					<span class="help-block error"></span>
				</div>
				<div class="form-group">
					<label for="uemail">email</label>
					<input type="email" class="form-control" id="uemail" name="uemail" placeholder="email" 
						required="required" pattern="^[0-9a-zA-Z]{3,6}[@]((qq.com)|(126.cn))$">
					<span class="help-block error"></span>
				</div>
				<div class="form-group">
					<label for="ubirthday">birthday</label>
					<input type="date" class="form-control" id="ubirthday" name="ubirthday" placeholder="birthday" 
					required="required">
					<span class="help-block error"></span>
				</div>
				<button type="submit" class="btn btn-block btn-success" id="btnsunbmit">Submit</button>
				<a href="login.html" class="btn btn-block btn-primary">返回登录</a>
			</form>
					
				</div>
			</div>
			
		</div>

	</body>
	
	<script type="text/javascript">
	
	$("#uname").blur(function(){
		var nameV = $("#uname").val();
		//alert(nameV);
		//jquery 封装的ajax 让我们使用 ajax更简单 不需关系不同浏览器下的不同的XHR对象
		$.ajax({
			url:"${pageContext.request.contextPath}/userservlet",
			data:"method=findname&uname="+nameV,
			type:"post",
			async:true,
			dataType:"text",
			success:function(backdata){
				//页面dom操作!
				if (backdata=="no") {
					$("#unamespan").text("此名字太受欢迎.换一个!");
				}else{
					$("#unamespan").text("此名字可用!");
				}
			}
		});
	});
		
	
	$("#btnsunbmit").click(function(){
		var pv = $("#upassword").val();
		var rpv = $("#repassword").val();
		if (pv!=rpv) {
			return false;
		}
		if($("#unamespan").text()=="此名字太受欢迎.换一个!"){
			return false;
		}
		var len = $("input[type='radio'][name='usex']:checked").length;
		if(len==0){
			alert("必须选择性别!");
			return false;
		}
	});
		
	</script>
</html>