<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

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
</head>
<body>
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
    function upload() {
        var formData = new FormData();
        formData.append("file",$("#inputfile")[0].files[0]);
        formData.append("path",'picture');
        $.ajax({
            url:'${pageContext.request.contextPath}/upload', /*接口域名地址*/
            type:'post',
            data: formData,
            contentType: false,
            processData: false,
            success:function(res){
                $("#img").attr("src","${pageContext.request.contextPath}"+res);
                $("#ppath").val(res);
                $("#img").show();
            }
        })
    }
</script>
<div class="container-fluid" style="padding-top: 15px">
    <form action="${pageContext.request.contextPath}/picture?method=add" method="post">
        <input type="hidden" name="uid" value="${user.uid}">
        <div class="form-group">
            <label for="pname">图片分类</label>
            <select id="select1" onchange="find()">
                <option>请选择</option>
                <c:forEach items="${clist}" var="c">
                    <option value="${c.cid}">${c.cname}</option>
                </c:forEach>
            </select>
            <select name="cid" id="select2">
                <option>请选择</option>
            </select>
        </div>
        <div class="form-group">
            <label for="pname">图片名称</label>
            <input type="text" id="pname" name="pname" value="${picture.pname}">
        </div>
        <div class="form-group">
            <label for="pdisplay">图片描述</label>
            <input type="text" id="pdisplay" name="pdisplay" value="${picture.pdisplay}">
        </div>
        <div class="form-group">
            <label for="inputfile">上传图片</label>
            <input type="file" id="inputfile">
            <input type="hidden" id="ppath" name="ppath" value="${picture.ppath}">
            <button type="button" onclick="upload()">上传</button>
            <br/>
            <img style="${picture.ppath!=null?"":"display:none;"}" id="img" src="${picture.ppath}" height="100px"/>
        </div>
        <button type="submit" class="btn btn-default">保存</button>
    </form>
</div>

</body>

</html>