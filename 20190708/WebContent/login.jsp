<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录页面</title>
    <link href="style.css" rel="stylesheet" type="text/css" media="all"/>
</head>
<body>


<div class="message warning">
    <div class="inset">
        <div class="login-head">
            <h1>登录供销系统</h1>
            <div class="alert-close"></div>
        </div>
        <form  action="LoginServlet" method="post" style="text-align: left">
            <h1>用户名</h1>
            <li>
                <input type="text" class="text" name="username">
            </li>
            <div class="clear"></div>
            密码:
            <li>
                <input type="password" name="password">
            </li>
            <div class="clear"></div>
            <div class="submit"style="text-align: center">
                <input type="submit" value="登录">
                <h4>${msg}</h4>
                <div class="clear"></div>
            </div>

        </form>
    </div>
</div>

</body>
</html>
