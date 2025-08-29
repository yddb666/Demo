<%@page import="java.text.SimpleDateFormat" %>
<%@page import="java.util.Date" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>

    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Insert title here</title>
    <script type="text/javascript" src="scripts/jquery-1.7.2.min.js"></script>
    <script type="text/javascript">
        function del(id) {

            var success = confirm("是否删除？");
            if (success == false) {
                return;
            }

            $.ajax({
                url: "Delete",
                type: "get",
                data: "id=" + id,
                success: function (data) {
                    alert(data);
                }
            });


            //刷新方法
            window.location.reload();
        }


    </script>
</head>
<body background="001.jpg">
<a></a>

<h1 align="center">欢迎
    <font color="blue">${loginUser.username }</font>
    登录</h1>
</br>
<p align="center">今天是<%=new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) %>
</p>
<h2 align="center">
    <c:if test="${emp==null}">新增</c:if>
    <c:if test="${emp!=null}">编辑</c:if>
    员工</h2>
<form action="empSaveOrUpdateServlet" method="post">
    <input type="hidden" name="id" value="${emp.id}">
    <table bgcolor="#f0ffff" border="1px" width="70%" align="center" cellspacing="0px">

        <tr>
            <th>姓名:</th>
            <th><input name="lastName" value="${emp.lastName}"></th>
        </tr>
        <tr>
            <th>邮箱:</th>
            <th><input name="email" value="${emp.email}"></th>
        </tr>
        <tr>
            <th>性别:</th>
            <th>男:<input type="radio" name="gender" ${emp.gender==1?"checked":""} value="1"> 女:<input type="radio"
                                                                                                      name="gender" ${emp.gender==0?"checked":""}
                                                                                                      value="0"></th>
        </tr>
        <tr>
            <th>部门:</th>
            <th>
                <select name ="deptId">
                    <c:forEach items="${deptList}" var="dept">
                        <option ${emp.dept.id==dept.id?"selected":""} value="${dept.id}">${dept.deptName}</option>
                    </c:forEach>
                </select>
            </th>
        </tr>
<tr>
    <th colspan="2"><input type="submit" value="保存"></th>
</tr>
    </table>
</form>

</body>
</html>