<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="com.demo.utils.JdbcUtils" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录页面</title>
    <style>
        html {
            width: 100%;
            height: 100%;
            overflow: hidden;
            font-style: sans-serif;
            text-align: center;
        }

        body {
            width: 100%;
            height: 100%;
            font-family: 'Open Sans', sans-serif;
            margin: 0;
            background-color: #ADD8E6;
        }


        h1 {
            color: #312E3D;
            text-shadow: 0 0 10px;
            letter-spacing: 1px;
            font-size: 2em;
            margin: 0.67em 0;
        }

        th, td {
            text-align: center;
            padding: 20px;
        }

    </style>
</head>
<body>
<h1>商品管理</h1>
<table width="700" align="center">
    <tr>
        <th>商品id</th>
        <th>商品名称</th>
        <th>商品规格</th>
        <th>商品数量</th>
        <th>商品价格</th>
        <th><a href="add.jsp">新增</a></th>
    </tr>

    <%
        String sql = "select * from goods";
        PreparedStatement ps = JdbcUtils.getConnection().prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            out.print(
                    "<tr><td>" + rs.getString("id") +
                            "</td><td>" + rs.getString("name") +
                            "</td><td>" + rs.getString("specification") +
                            "</td><td>" + rs.getString("num") +
                            "</td><td>" + rs.getString("price") +
                            "</td><td><a href='delete?id="+rs.getString("id")+"'>删除</a>&nbsp<a href='update.jsp?id="+rs.getString("id")+"'>修改</a>" +
                            "</td></tr>");
        }
    %>
</table>

</body>
</html>
