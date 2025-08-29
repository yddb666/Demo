<%@ page import="model.Goods" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>修改商品</title>
    <style>

        body {
            background: url("1.jpg");
            background-size: cover;
        }

        th {
            padding: 20px;
        }

        td {
            padding: 20px;
        }

        table {
            border: 1px solid #ffffff;
            background-color: #ffffff;

        }
    </style>
</head>
<body>
<div><h1 align="center">修改商品</h1></div>
<form method="post" action="UpdateServlet">
    <table align="center" width="400">
        <tr>
            <td>商品号</td>
            <td><input type="text" name="id" datafld="true" value="${goods.id}"></td>
        </tr>
        <tr>
            <td>商品名称</td>
            <td><input type="text" name="name" value="${goods.name}"></td>
        </tr>
        <tr>
            <td>规格</td>
            <td><input type="text" name="specification" value="${goods.specification}"></td>
        </tr>
        <tr>
            <td>价格</td>
            <td><input type="text" name="price" value="${goods.price}"></td>
        </tr>
        <tr>
            <td colspan="2"><input type="submit" value="保存"></td>
        </tr>
    </table>
</form>
</body>
</html>