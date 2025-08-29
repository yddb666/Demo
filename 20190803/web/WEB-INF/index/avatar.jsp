<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
    <script src="${pageContext.request.contextPath}/js/jquery-1.11.0.js" type="text/javascript" charset="utf-8"></script>
    <script src="${pageContext.request.contextPath}/js/bootstrap.js" type="text/javascript" charset="utf-8"></script>
      <script>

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
  </head>
  <body>
	<div class="container-fluid"  style="padding-top: 15px">
        <img style="${picture.ppath!=null?"":"display:none;"}" id="img" src="${pageContext.request.contextPath}/${picture.ppath}" height="150px"/>
        <form action="/userservlet">
            <div class="form-group">
                <input type="hidden" name="method" value="updateAvatar">
                <input type="hidden" name="uid" value="${user.uid}">
                <label for="inputfile">上传头像</label>
                <input type="file" id="inputfile">
                <input type="hidden" id="ppath" name="uphoto" value="${picture.uphoto}">
                <button type="button" onclick="upload()">上传</button>
                <br/>
            </div>
            <button>保存</button>
        </form>
    </div>

</body>
  
</html>