<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>

<div class="box-footer">
    <div class="pull-left">
        <div class="form-group form-inline">
            第${pageInfo.pageNum}页，总共${pageInfo.pages} 页，共${pageInfo.total} 条数据。 每页
            <select id="selectPage" class="form-control" onchange="selectToPage();">
                <option value="15"
                        <c:if test="${pageInfo.pageSize==15}">selected</c:if>
                >15
                </option>
                <option value="30"
                        <c:if test="${pageInfo.pageSize==30}">selected</c:if>
                >30
                </option>
                <option value="45"
                        <c:if test="${pageInfo.pageSize==45}">selected</c:if>
                >45
                </option>
                <option value="60"
                        <c:if test="${pageInfo.pageSize==60}">selected</c:if>
                >60
                </option>
                <option value="75"
                        <c:if test="${pageInfo.pageSize==75}">selected</c:if>
                >75
                </option>
            </select> 条
        </div>
    </div>

    <div class="box-tools pull-right">
        <ul class="pagination">
            <li><a href="#" onclick="toPage(1);" aria-label="Previous">首页</a></li>
            <li class="${pageInfo.pageNum==1?'disabled':''}"><a href="#" onclick="toPage(${pageInfo.prePage});">上一页</a>
            </li>
            <c:forEach items="${pageInfo.navigatepageNums}" var="seq">
                <li class="${pageInfo.pageNum==seq?'active':''}"><a href="#" onclick="toPage(${seq});">${seq}</a></li>
            </c:forEach>
            <li class="${pageInfo.pageNum==pageInfo.pages?'disabled':''}"><a href="#"
                                                                             onclick="toPage(${pageInfo.nextPage});">下一页</a>
            </li>
            <li><a href="#" onclick="toPage(${pageInfo.pages});" aria-label="Next">尾页</a></li>
        </ul>
    </div>

</div>

<%--
    自定义javascript开始,实现分页
--%>
<script>

    // 获取菜单id
    var menuId = "${menuId}";

    function selectToPage() {
        // 获取选择的值
        var pageSize = $('#selectPage').val();
        // 请求
        window.location.href = "${pageContext.request.contextPath}/" + menuId + "/list/1/" + pageSize;
    }

    function toPage(pageNum) {
        window.location.href = "${pageContext.request.contextPath}/" + menuId + "/list/" + pageNum + "/${pageInfo.pageSize}";
    }
</script>
<%--
    自定义javascript结束，实现分页
--%>