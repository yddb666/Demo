<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<aside class="main-sidebar">
    <!-- sidebar: style can be found in sidebar.less -->
    <section class="sidebar">
        <!-- sidebar menu: : style can be found in sidebar.less -->
        <ul class="sidebar-menu">
            <li id="order-setting">
                <a href="${pageContext.request.contextPath}/order/list/1/15">
                    <i class="fa fa-cube"></i>
                    <span>订单管理</span>
                </a>
            </li>
            <li id="lottery-setting">
                <a href="${pageContext.request.contextPath}/order/toLotterySetting">
                    <i class="fa fa-cogs"></i>
                    <span>抽奖设置</span>
                </a>
            </li>
        </ul>
    </section>
    <!-- /.sidebar -->
</aside>