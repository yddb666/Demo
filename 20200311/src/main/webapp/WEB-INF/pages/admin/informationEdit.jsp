<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%
    String jsUrl = request.getContextPath() + "/public/js/";
    String cssUrl = request.getContextPath() + "/public/css/";
    String imgUrl = request.getContextPath() + "/public/img/";
%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>XX网</title>
    <link href="<%=cssUrl%>bootstrap.min.css" rel="stylesheet">

    <link href="<%=cssUrl%>index.css" rel="stylesheet">

    <script type="text/javascript" src="<%=jsUrl%>jquery-3.2.1.min.js"></script>
    <script type="text/javascript" src="<%=jsUrl%>bootstrap.min.js"></script>
    <script type="text/javascript" src="<%=jsUrl%>wangEditor.min.js"></script>
    <script >
        function upload() {
            if ($("#file").val() == '') {
                return;
            }
            var formData = new FormData();
            formData.append('file', document.getElementById('file').files[0]);
            $.ajax({
                url:"${pageContext.request.contextPath}/upload",
                type:"post",
                data: formData,
                contentType: false,
                processData: false,
                success: function(data) {
                    if (data.errno == 0) {
                        $("#image").attr("src", data.data[0]);
                        $("#file1").val(data.data[0]);
                    } else {
                        alert("上传失败");
                    }
                },
                error:function(data) {
                    alert("上传失败")
                }
            });
        }

    </script>
</head>

<body class="container-fluid" style="padding: 0 0 0 0">
<%--引入头部--%>
<%@ include file="/commons/adminHeader.jsp" %>
<div id="row">

    <div class="col-md-12 text-center"><h1>修改资讯</h1></div>
    <div class="col-md-3"></div>
    <div class="col-md-5">
        <form class="form-horizontal" action="${pageContext.request.contextPath}/information/update" method="post"
              role="form">
            <input type="hidden" name="id" value="${entity.id}">
            <div class="form-group">
                <label for="title" class="col-sm-3 control-label">标题</label>
                <div class="col-sm-6">
                    <input type="text" class="form-control" id="title"  name="title" value="${entity.title}"
                           placeholder="请输入标题">
                </div>
                <div class="col-md-3"></div>
            </div>
            <div class="form-group">
                <label for="sex" class="col-sm-3 control-label">分类</label>
                <div class="col-sm-6">
                    <select id="sex" name="type"  class="form-control">
                        <c:forEach var="type" items="${typeList}">
                            <option <c:if test="${entity.type eq type.id}">selected</c:if> value="${type.id}">${type.name}</option>
                        </c:forEach>
                    </select>
                </div>
                <div class="col-md-3"></div>
            </div>
            <div class="form-group">
                <label for="title" class="col-sm-3 control-label">图片</label>
                <div class="col-sm-6">
                    <a href="javascript:void(0)" class="thumbnail">
                        <img src="${entity.image}" id="image" alt="请上传图片">
                    </a>
                </div>
                <div class="col-md-3"></div>
            </div>
            <div class="form-group">
                <label for="title" class="col-sm-3 control-label"></label>
                <div class="col-sm-4">
                    <input type="file" id="file" >

                    <input type="hidden" id="file1" name="image" value="${entity.image}">
                </div>
                <div class="col-sm-2"><button type="button" class="btn btn-default" onclick="upload()">上传</button></div>
                <div class="col-md-3"></div>
            </div>
            <div class="form-group">
                <div id="editor"></div>
            </div>
            <input type="hidden" id="content" name="content">
            <div class="form-group">
                <div class="col-sm-offset-3 col-sm-6">
                    <button type="submit" class="btn b -default btn-lg btn-block">保存</button>
                    <br>
                    <c:if test="${!empty msg}">
                        <div class="alert alert-danger">${msg}</div>
                    </c:if>
                </div>
            </div>
        </form>
    </div>
    <div class="col-md-4"></div>
    <script type="text/javascript">
        //初始化
        var E = window.wangEditor
        var editor = new E('#editor')
        //图片上传
        editor.customConfig.uploadImgServer = '/upload';
        editor.customConfig.uploadFileName = 'file';
        //更新到提交隐藏框
        editor.customConfig.onchange = function (html) {
            // 监控变化，同步更新到 textarea
            $("#content").val(html)
        }
        editor.create()
        //回显
        editor.txt.html('${entity.content}');
    </script>
</div>
</body>
</html>