<%@ page import="java.sql.PreparedStatement" %>
<%@ page import="java.sql.ResultSet" %>
<%@ page import="com.demo.utils.JdbcUtils" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>修改页面</title>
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

        input {
            width: 278px;
            height: 18px;
            margin-bottom: 10px;
            outline: none;
            padding: 10px;
            font-size: 13px;
            color: #fff;
            text-shadow: 1px 1px 1px;
            border-top: 1px solid #312E3D;
            border-left: 1px solid #312E3D;
            border-right: 1px solid #312E3D;
            border-bottom: 1px solid #56536A;
            border-radius: 4px;
            background-color: #2D2D3F;
        }

        .but {
            width: 280px;
            background-color: #4a77d4;
            border: 1px solid #3762bc;
            color: #fff;
            padding: 9px 14px;
            font-size: 15px;
            border-radius: 5px;
            margin: 0;
        }
    </style>
</head>
<body>
<h1>修改商品</h1>
<% 
    String sql = "select * from goods where id = " +request.getParameter("id");
    PreparedStatement ps = JdbcUtils.getConnection().prepareStatement(sql);
    ResultSet rs = ps.executeQuery();
    rs.next();
    request.setAttribute("id",rs.getString("id"));
    request.setAttribute("name",rs.getString("name"));
    request.setAttribute("specification",rs.getString("specification"));
    request.setAttribute("num",rs.getString("num"));
    request.setAttribute("price",rs.getString("price"));
%>
<form action="update" method="post">
    <table width="700" align="center">
        <tr>
            <td>商品id</td>
            <td><input type="text" name="id" value="${id}" readonly="readonly"></td>
        </tr>
        <tr>
            <td>商品名称</td>
            <td><input type="text" name="name" value="${name}"></td>
        </tr>
        <tr>
            <td>商品规格</td>
            <td><input type="text" name="specification" value="${specification}"></td>
        </tr>
        <tr>
            <td>商品数量</td>
            <td><input type="text" name="num" value="${num}"></td>
        </tr>
        <tr>
            <td>商品价格</td>
            <td><input type="text" name="price" value="${price}"></td>
        </tr>
        <tr>
            <td colspan="2">
                <button class="but" type="submit">修改</button>
            </td>
        </tr>
    </table>
</form>
</body>
</html>
