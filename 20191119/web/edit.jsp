<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String path = request.getContextPath();
    String basePath = request.getScheme() + "://"
            + request.getServerName() + ":" + request.getServerPort()
            + path + "/";
%>

<!DOCTYPE HTML PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN">
<html>
<head>
    <base href="<%=basePath%>">

    <title>编辑商品</title>

    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/bootstrap/css/bootstrap.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/AdminLTE.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/plugins/adminLTE/css/skins/_all-skins.min.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <script src="${pageContext.request.contextPath}/plugins/jQuery/jquery-2.2.3.min.js"></script>
    <script src="${pageContext.request.contextPath}/plugins/bootstrap/js/bootstrap.min.js"></script>

</head>


<body class="hold-transition skin-red sidebar-mini">
<!-- .box-body -->
<div class="box-header with-border">
    <h3 class="box-title">编辑商品</h3>
</div>

<div class="box-body">
    <div class="col-md-4"></div>
    <div class="col-md-4">
        <form class="form-horizontal" method="post" action="${pageContext.request.contextPath}/goods?action=saveOrUpdate">
            <div class="box-body">
        <input type="hidden" name="id" value="${goods.id}">
                    <div class="form-group">
                        <label for="name" class="col-sm-3 control-label">商品名称</label>
                        <div class="col-sm-9">
                            <input type="text" class="form-control" id="name" name="name" value="${goods.name}" placeholder="商品名称">
                        </div>
                    </div>

                <div class="form-group">
                    <label for="name" class="col-sm-3 control-label">商品类型</label>
                    <div class="col-sm-9">
                    <select name="type"  class="form-control">
                        <c:forEach items="${goodsType}" var="type">
                            <option ${type==goods.type?"selected":""} value="${type}">${type}</option>
                        </c:forEach>
                    </select>
                    </div>
                </div>
                <div class="form-group">
                    <label for="price" class="col-sm-3 control-label">商品价格</label>
                    <div class="col-sm-9">
                        <input type="text" class="form-control" id="price" name="price" value="${goods.price}" placeholder="商品价格">
                    </div>
                </div>
            </div>

                <div class="box-footer">
                    <button type="submit" class="btn btn-info pull-right">保存</button>
                </div>
            </div>
        </form>
    </div>
</div>

<!-- /.box-body -->
</body>


</html>