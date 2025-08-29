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
  </head>
  <body>
	<div class="container-fluid"  style="padding-top: 15px">
        <div class="panel-group" id="accordion">
            <c:forEach var="notice" items="${list}"  varStatus="status">
                <div class="panel panel-default">
                    <div class="panel-heading">
                        <h4 class="panel-title">
                            <a data-toggle="collapse"  data-parent="#accordion"
                               href="#collapse${status.index}">
                                <fmt:formatDate value='${notice.ntime}' pattern='yyyy-MM-dd'/>-${notice.nname}
                            </a>
                        </h4>
                    </div>
                    <div id="collapse${status.index}" class="panel-collapse collapse">
                        <div class="panel-body">
                            ${notice.ncontent}
                        </div>
                    </div>
                </div>
            </c:forEach>
        </div>
	</div>

</body>
  
</html>