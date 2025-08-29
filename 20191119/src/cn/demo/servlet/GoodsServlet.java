package cn.demo.servlet;

import cn.demo.pojo.Goods;
import cn.demo.pojo.GoodsType;
import cn.demo.service.impl.GoodsService;
import cn.demo.service.IGoodsService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet(urlPatterns = "/goods")
public class GoodsServlet extends HttpServlet {
    private IGoodsService goodsService = new GoodsService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //解决中文乱码
        response.setContentType("text/html;charset=utf-8");
        //请求解决乱码
        request.setCharacterEncoding("utf-8");
        //响应解决乱码
        response.setCharacterEncoding("utf-8");
        //获取要执行的方法
        String action = request.getParameter("action");
        if (action.equals("list")) {
            list(request, response);
        } else if (action.equals("toEdit")) {
            toEdit(request, response);
        } else if (action.equals("delete")) {
            delete(request, response);
        } else if (action.equals("saveOrUpdate")) {
            saveOrUpdate(request, response);
        }
    }

    private void saveOrUpdate(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String id = request.getParameter("id");
        String name = request.getParameter("name");
        String type = request.getParameter("type");
        String price = request.getParameter("price");
        //封装成对象
        Goods goods = new Goods(id, name, GoodsType.valueOf(type), Float.parseFloat(price));
        //判断商品id是否为null&&判断商品id是否为""
        if (id != null && !id.trim().equals("")) {
            //修改
            goodsService.update(goods);
        } else {
            //保存
            goodsService.save(goods);
        }
        //重定向至列表
        response.sendRedirect("goods?action=list");
    }

    private void delete(HttpServletRequest request, HttpServletResponse response) throws IOException {
        //获取商品id
        String id = request.getParameter("id");
        //删除
        goodsService.delete(id);
        //重定向至列表
        response.sendRedirect("goods?action=list");
    }

    private void toEdit(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        //获取商品id
        String id = request.getParameter("id");
        if (id != null && !"".equals(id.trim())) {
            //查询商品
            Goods goods = goodsService.findById(id);
            //将商品对象放至请求域中
            request.setAttribute("goods", goods);
        }
        request.setAttribute("goodsType", GoodsType.values());
        //转发到edit.jsp
        request.getRequestDispatcher("edit.jsp").forward(request, response);
    }

    private void list(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //获取商品id
        String searchId = request.getParameter("searchId");
        String searchName = request.getParameter("searchName");
        //查询数据
        List<Goods> goodsList = goodsService.findAllByIdOrName(searchId, searchName);
        //将数据对象放至请求域中
        request.setAttribute("list", goodsList);
        //转发到list.jsp
        request.getRequestDispatcher("list.jsp").forward(request, response);
    }
}
