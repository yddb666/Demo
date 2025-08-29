<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
	<head>
		<!-- 页面meta -->
		<meta charset="utf-8">
		<meta http-equiv="X-UA-Compatible" content="IE=edge">

		<title>超市管理系统</title>
		<meta name="description" content="订单">
		<meta name="keywords" content="订单">

		<!-- Tell the browser to be responsive to screen width -->
		<meta content="width=device-width,initial-scale=1,maximum-scale=1,user-scalable=no" name="viewport">

		<!-- 引入css -->
		<jsp:include page="common/css.jsp"></jsp:include>
		<!-- 引入css /-->
	</head>

	<body class="hold-transition skin-blue sidebar-mini" style="overflow:scroll;overflow-x:hidden">

		<div class="wrapper">
			<!-- 页面头部 -->
			<jsp:include page="common/header.jsp"></jsp:include>
			<!-- 页面头部 /-->

			<!-- 导航侧栏 -->
			<jsp:include page="common/aside.jsp"></jsp:include>
			<!-- 导航侧栏 /-->

			<!-- 内容区域 -->
			<div class="content-wrapper">
				<!-- 内容头部 -->
				<section class="content-header">
					<h1>
						订单管理
					</h1>
				</section>
				<!-- 内容头部 /-->

				<!-- 正文区域 -->
				<section class="content"> <!-- .box-body -->
				<div class="box box-primary">
					<div class="box-header with-border">
						<h3 class="box-title">列表</h3>
					</div>
					<div class="box-body">
						<!-- 数据表格 -->
						<div class="table-box">
							<div class="pull-left">
								<div class="form-group form-inline">
									<div class="btn-group">
										<a type="button" href="/pages/order-add.jsp" class="btn btn-default">
											添加订单
										</a><a type="button" href="/order/list/1/15?status1=2" class="btn btn-default">
											个人中奖
										</a>
										<a type="button" href="/order/list/1/15?status2=2" class="btn btn-default">
											总店中奖
										</a>
									</div>
								</div>
							</div>
							<!--数据列表-->
							<table id="dataList"
								class="table table-bordered table-striped table-hover dataTable">
								<thead>
									<tr>
										<th >ID</th>

										<th>姓名</th>
										<th >电话</th>
										<th >金额</th>
										<th >下单时间</th>
										<th >个人抽奖</th>
										<th >总店抽奖</th>
									</tr>
								</thead>
								<tbody>
								<c:forEach items="${pageInfo.list}" var="order">
									<tr>
										<td><input name="ids" type="checkbox" value="${order.id}"/></td>
										<td>${order.name}</td>
										<td>${order.phone}</td>
										<td>${order.money}</td>
										<td>
											<fmt:formatDate value="${order.createDate}"
															pattern="yyyy-MM-dd HH:mm:ss" />
										</td>
										<td>
											<c:if test="${ order.status1 == 0 }">未抽奖</c:if>
											<c:if test="${ order.status1 == 1 }">已抽奖</c:if>
											<c:if test="${ order.status1 == 2 }">中奖</c:if>
										</td>
										<td>
											<c:if test="${ order.status2 == 0 }">未抽奖</c:if>
											<c:if test="${ order.status2 == 1 }">已抽奖</c:if>
											<c:if test="${ order.status2 == 2 }">中奖</c:if>
										</td>
									</tr>
								</c:forEach>
								</tbody>

							</table>
							<!--数据列表/-->
						</div>
						<!-- 数据表格 /-->

					</div>
					<!-- /.box-body -->

					<!-- .box-footer-->
					<jsp:include page="common/page.jsp"></jsp:include>
					<!-- /.box-footer-->

				</div>

				</section>
				<!-- 正文区域 /-->

			</div>
			<!-- 内容区域 /-->

			<!-- 底部导航 -->
			<jsp:include page="common/footer.jsp"></jsp:include>
			<!-- 底部导航 /-->

		</div>
	</body>
	<!-- 引入js -->
	<jsp:include page="common/js.jsp"></jsp:include>
	<!-- 引入js /-->
</html>