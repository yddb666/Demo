<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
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
                抽奖设置
            </h1>
        </section>
        <!-- 内容头部 /-->

        <!-- 正文区域 -->
        <section class="content"> <!--订单信息-->
            <form action="${pageContext.request.contextPath}/order/updateLotterySetting" method="post">

                <div class="panel panel-default">
                    <div class="panel-heading">抽奖信息</div>
                    <div class="row data-type">
                        <div class="col-md-4 title">个人单数</div>
                        <div class="col-md-8 data">
                            <input type="text" class="form-control" name="personalNum" value="${personalNum}"/>
                        </div>
                        <div class="col-md-4 title">个人金额</div>

                        <div class="col-md-8 data">
                            <div class="input-group">
                                <input type="text" class="form-control" name="personalStart" value="${personalStart}"/>
                                <span class="input-group-addon">至</span>
                                <input type="text" class="form-control" name="personalEnd" value="${personalEnd}"/>
                            </div>
                        </div>

                        <div class="col-md-4 title">总店单数</div>
                        <div class="col-md-8 data">
                            <input type="text" class="form-control" name="allNum" value="${allNum}"/>
                        </div>
                        <div class="col-md-4 title">总店金额</div>
                        <div class="col-md-8 data">
                            <div class="input-group">
                                <input type="text" class="form-control" name="allStart" value="${allStart}"/>
                                <span class="input-group-addon">至</span>
                                <input type="text" class="form-control" name="allEnd" value="${allStart}"/>
                            </div>

                        </div>
                    </div>
                </div>
                <!--订单信息/-->


                <!--工具栏-->
                <div class="box-tools text-center">
                    <button type="submit" class="btn bg-maroon">保存</button>
                    <button type="button" class="btn bg-default"
                            onclick="history.back(-1);">返回
                    </button>
                </div>
            </form>
            <!--工具栏/--> </section>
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