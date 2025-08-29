<%@ page language="java" contentType="text/html; charset=UTF-8"
		 pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<!-- 页面meta -->
		<meta charset="utf-8">
		<meta http-equiv="X-UA-Compatible" content="IE=edge">

        <title>超市管理系统</title>		<meta name="description" content="404">
		<meta name="keywords" content="404">

		<!-- Tell the browser to be responsive to screen width -->
		<meta content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no" name="viewport">

		<!-- 引入css -->
		<jsp:include page="pages/common/css.jsp"></jsp:include>
		<!-- 引入css /-->

	</head>

	<body class="hold-transition skin-blue sidebar-mini" style="overflow:scroll;overflow-x:hidden">

		<div class="wrapper">

			<!-- 页面头部 -->
			<jsp:include page="pages/common/header.jsp"></jsp:include>
			<!-- 页面头部 /-->

			<!-- 导航侧栏 -->
			<jsp:include page="pages/common/aside.jsp"></jsp:include>
			<!-- 导航侧栏 /-->

            <!-- 内容区域 -->
            <div class="content-wrapper">
                <!-- Content Header (Page header) -->
                <section class="content-header">
                    <h1>
                        404
                    </h1>

                </section>

                <!-- Main content -->
                <section class="content">
                    <div class="error-page">
                        <h2 class="headline text-yellow"> 404</h2>

                        <div class="error-content">
                            <h3><i class="fa fa-warning text-yellow"></i> Oops! 页面没有找到.</h3>

                            <p>
                                没有找到你请求的页面
                            </p>

                        </div>
                        <!-- /.error-content -->
                    </div>
                    <!-- /.error-page -->
                </section>
                <!-- /.content -->
            </div>
            <!-- 内容区域 /-->

			<!-- 底部导航 -->
			<jsp:include page="pages/common/footer.jsp"></jsp:include>
			<!-- 底部导航 /-->
		</div>
	</body>
	<!-- 引入js -->
	<jsp:include page="pages/common/js.jsp"></jsp:include>
	<!-- 引入js /-->
</html>