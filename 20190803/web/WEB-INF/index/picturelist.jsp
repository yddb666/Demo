<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib tagdir="/WEB-INF/tags" prefix="page" %>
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
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript"
            charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
    <script>
        function find() {
            $.ajax({
                url:"${pageContext.request.contextPath}/category",
                data:"method=findJson&pid="+$("#select1").val(),
                type:"get",
                dataType:"json",
                success: function (result) {
                    $("#select2").html("<option>请选择</option>");
                    for(var i=0;i<result.length;i++){
                        var smallcate = result[i];
                        var $op = $("<option></option>");
                        $op.attr("value",smallcate.cid);
                        $op.text(smallcate.cname);
                        $("#select2").append($op);
                    }
                }
            });
        }
    </script>
</head>
<body>

<div class="container-fluid">

    <div style="padding-top: 15px">
        <form class="form-inline"  action="${pageContext.request.contextPath}/picture">
            <input type="hidden" name="method" value="picturelist">
            <input type="hidden" name="nowpage" value="1">
            <div class="form-group">
                <label >图片分类</label>
                <select id="select1" onchange="find()">
                    <option value="">请选择</option>
                    <c:forEach items="${clist}" var="c">
                        <option value="${c.cid}">${c.cname}</option>
                    </c:forEach>
                </select>
                <select name="cid"  id="select2">
                    <option value="">请选择</option>
                </select>
            </div>
            <div class="form-group">
                <input type="hidden" name="method" value="list">
                <input type="hidden" name="nowpage" value="1">
                图片名/图片描述:
                <input type="text" class="form-control" id="myserach"
                       name="search" value="${search}" placeholder="模糊查询">
            </div>
            <button type="submit" class="btn btn-default">查询</button>
        </form>
    </div>
    <!-- 用户数据表格 -->
    <div style="margin-top: 10px; background-color: #FAFAD2;">
        <div class="row">
            <c:forEach items="${pagebean.datas }" var="picture">
            <div class="col-md-4">
                <a href="#" class="thumbnail">
                    <img src="${picture.ppath}">
                </a>
            </div>
            </c:forEach>
        </div>
    </div>
    <!-- 分页标签 -->
    <page:pig ppp="picture?method=picturelist&search=${search}"></page:pig>
</div>

</body>
<script type="text/javascript">
    $("table tr").hover(
        function () {
            $(this).addClass("info");
        },
        function () {
            $(this).removeClass("info");
        }
    );
</script>
</html>