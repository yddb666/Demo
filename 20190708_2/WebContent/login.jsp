<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Insert title here</title>
</head>
<body style="background: url(123.png);background-size:cover">


<form method="post" action="logcheck">

    <table align=center width=250>

        <tr>
            <td>用户名：
            </td>
            <td><input type="text" name="username">
            </td>
        </tr>
        <tr>
            <td>
                密码：
            </td>
            <td><input type="password" name="password">
            </td>
        </tr>
        <tr>
            <td> 验证码：</td>
            <td><input type="text" name="checkcode"></td>
        </tr>
        <tr>
            <td><img border="0" src="Checkcode"></td>
            <td><input type="button" value="换一张" ></td>
        </tr>
        <tr>
            <td>客户<input type="radio" name="role" value="1"></td>
            <td>管理员<input type="radio" name="role" value="0"></td>
        </tr>
        <tr>
            <td><input type="submit" value="登录"></td>
            <td><input type="button" value="重置"></td>
        </tr>
        <tr>
            <td colspan="2"><%=request.getAttribute("info")==null?"":request.getAttribute("info") %></td>
        </tr>

    </table>
</form>
</body>
</html>