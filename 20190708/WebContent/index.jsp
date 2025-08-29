<%@ page import="model.Goods" %>
<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>列表</title>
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
<div><h1 align="center">XXX商店</h1></div>
<table align="center" width="400">
    <tr>
        <th>商品号</th>
        <th>商品名称</th>
        <th>规格</th>
        <th>价格</th>
    </tr>
    <%
        for (Goods goods : (List<Goods>) request.getAttribute("list")) {
            String str = "<tr><th>" + goods.getId() + "</th>" +
                    "<th>" + goods.getName() + "</th>" +
                    "<th>" + goods.getSpecification() + "</th>" +
                    "<th>" + goods.getPrice() + "</th></tr>";
            out.println(str);
        }
    %>
</table>
<div><h5 align="center"><a href="login.jsp">登录供应商</a></h5></div>
</body>
</html>