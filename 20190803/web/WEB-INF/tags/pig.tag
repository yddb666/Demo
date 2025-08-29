<%@ tag language="java" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<%@ attribute name="ppp" required="true" type="java.lang.String" %>
<!-- 分页的页面代码  -->
		<nav aria-label="Page navigation" style="padding-left:25%;">
			<ul class="pagination pagination-lg">
				<c:if test="${pagebean.first==1 }">
					<li><a href="${pageContext.request.contextPath}/${ppp}&nowpage=1"> <span>首页</span></a></li>
				</c:if>
				<c:if test="${pagebean.previous==1 }">
					<li><a href="${pageContext.request.contextPath}/${ppp}&nowpage=${pagebean.nowpage-1}"> <span>&laquo;</span></a></li>
				</c:if>
				<!-- 页码 -->
				<c:set var="start" value="${pagebean.nowpage-2 }"></c:set>
				<c:set var="ends" value="${pagebean.nowpage+2 }"></c:set>
				<c:if test="${start<1 }">
					<c:set var="start" value="1"></c:set>
				</c:if>
				<c:if test="${ends>pagebean.lastpage }">
					<c:set var="ends" value="${pagebean.lastpage }"></c:set>
				</c:if>
				<!-- var 里的v 记录着 从   begin 到   end 之间每次遍历时的数!!!!-->
				<c:forEach begin="${start }" end="${ends }" step="1" var="v" varStatus="vs">
					<c:if test="${pagebean.nowpage==v }">
						<li class="active"><a href="${pageContext.request.contextPath}/${ppp}&nowpage=${v}">${v }</a></li>
					</c:if>
					<c:if test="${pagebean.nowpage!=v }">
						<li><a href="${pageContext.request.contextPath}/${ppp}&nowpage=${v}">${v }</a></li>
					</c:if>
				</c:forEach>
				<!-- 页码 -->
				<c:if test="${pagebean.next==1 }">
					<li><a href="${pageContext.request.contextPath}/${ppp}&nowpage=${pagebean.nowpage+1}"> <span>&raquo;</span></a></li>
				</c:if>
				<c:if test="${pagebean.last==1 }">
					<li><a href="${pageContext.request.contextPath}/${ppp}&nowpage=${pagebean.lastpage}"> <span>尾页</span></a></li>
				</c:if>
				<li><a> <span> ${pagebean.nowpage } / ${pagebean.lastpage } </span></a></li>
				<li><a> <span> 总记录数:${pagebean.total } </span></a></li>
			</ul>
		</nav>	
		<!-- 分页的页面代码  -->