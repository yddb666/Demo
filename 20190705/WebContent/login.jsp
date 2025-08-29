<%@ page contentType="text/html;charset=UTF-8" language="java" isELIgnored="false" %>
<!DOCTYPE html>
<html>
<head>
    <title>登录页</title>
    <script type="text/javascript" src="${pageContext.request.contextPath}/jquery/jquery-1.5.1.js"></script>
    <script type="text/javascript" src="${pageContext.request.contextPath}/js/login.js"></script>
    <link href="${pageContext.request.contextPath}/bootstrap/css/bootstrap.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/bootstrap/css/bootstrap-responsive.css" rel="stylesheet">
    <script src="${pageContext.request.contextPath}/bootstrap/js/bootstrap.js"></script>
    <script type="text/javascript">
        function loadImage() {
            document.getElementById("randImage").src = "${pageContext.request.contextPath}/image.jsp?" + Math.random(); //Math.random()方法非常重要，它使每次的请求都不同以便重新发送。如果每次的请求都一样，那么不会重新生成页面
        }
    </script>
    <style type="text/css">
        body {
            background: url(img/001.jpg);
            padding-top: 40px;
            padding-bottom: 40px;
        }

        body, div, dl, dt, dd, ul, ol, li, h1, h2, h3, h4, h5, h6, pre, form, fieldset, input, p, blockquote, th, td {
            margin: 0;
            padding: 0;
        }

        .form-signin {
            max-width: 500px;
            padding: 19px 29px 29px;
            margin: 0 auto 20px;
            background-color: #fff;
            border: 1px solid #e5e5e5;
            -webkit-border-radius: 5px;
            -moz-border-radius: 5px;
            border-radius: 5px;
            -webkit-box-shadow: 0 1px 2px rgba(0, 0, 0, .05);
            -moz-box-shadow: 0 1px 2px rgba(0, 0, 0, .05);
            box-shadow: 0 1px 2px rgba(0, 0, 0, .05);
        }

        .form-signin .form-signin-heading, .form-signin .checkbox {
            margin-bottom: 15px;
        }

        .form-signin input[type="text"], .form-signin input[type="password"] {
            height: auto;
            margin-bottom: 15px;
            padding: 7px 9px;
        }

        h1 {
            color: #fff;
            background: #06b;
            padding: 10px;
            font-size: 200%;
            text-align: center;
        }

        .labelError {
            line-height: 9px;
            font-size: 10pt;
            color: #f40000;
            border: 1px #ffb8b8 solid;
            padding: 8px 8px 8px 35px;
            background: url(/StudentManagerWeb/images/error.png) no-repeat;
            background-color: #fef2f2;
        }
    </style>
</head>
<body>
<div>
    <form class="form-signin" action="${pageContext.request.contextPath}/login" method="post" onSubmit="return check()">
        <h2 class="form-signin-heading">管理员登录</h2>
        <hr>
        <table>
            <tr>
                <td align="right">用户名：${request.username}</td>
                <td><input type="text" name="username" id="username" class="input" value="${username}"></td>
                <td></td>
            </tr>

            <tr>
                <td align="right">密码：</td>
                <td><input type="password" name="password" id="password" class="input" value="${password}"></td>
                <td></td>
            </tr>
            <td align="right">验证码：</td>
            <td><input type="text" name="checkCode" id="imageValue" class="input" value="${checkCode}">
            </td>
            <td></td>
            </tr>
            <tr>
                <td></td>
                <td>
                    <img onclick="changeCheckCode(this)" title="换一张试试" id="randImage"
                         src="${pageContext.request.contextPath}/checkCode" width="100" height="20" border="1"
                         align="absmiddle"></td>
                <script type="text/javascript">
                    //图片点击事件
                    function changeCheckCode(img) {
                        img.src = "checkCode?" + new Date().getTime();
                    }
                </script>
                <td></td>
            </tr>
            <tr>
                <td></td>
                <td><font color="red">${error}</font></td>
                <td></td>
            </tr>
            <tr>
                <td></td>
                <td>
                    <button type="submit" class="btn btn-primary">登录</button>
                    <input type="reset" class="btn btn-primary" value="重写"/></td>
                <td></td>
            </tr>
        </table>
    </form>
</div>
</body>
</html>
