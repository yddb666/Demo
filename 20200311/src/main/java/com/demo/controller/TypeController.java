package com.demo.controller;

import com.demo.pojo.Information;
import com.demo.pojo.Type;
import com.demo.service.InformationService;
import com.demo.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.List;
import java.util.Objects;


@Controller
@RequestMapping(value = "/type")
public class TypeController {

    @Autowired
    private TypeService typeService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private HttpServletResponse response;
    @Autowired
    private InformationService informationService;


    @RequestMapping(value = "/findById")
    public String findById(Integer id) {
        try {
            Type type = typeService.findById(id);
            request.setAttribute("entity", type);
            return "admin/typeEdit";
        } catch (Exception e) {
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/findAll")
    public String findAll(Model model) {
        try {
            model.addAttribute("list", typeService.findAll());
            return "admin/typeList";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


    @RequestMapping(value = "/delete")
    public String delete(Integer id) {
        try {
            List<Information> list =  informationService.findByType(id);
            if (list!=null&&list.size()>0){
                response.getWriter().println("<html><body><script type='text/javascript'>alert('无权下载文件！');</script></body></html>");
            }
            typeService.delete(id);
            return "redirect:/type/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/update")
    public String update(Type type, Model model) {
        try {
            if (type.getName() == null || "".equals(type.getName().trim())) {
                throw new RuntimeException("分类名不能为空!");
            }
            Type oType = typeService.findByName(type.getName());
            if (oType != null && !oType.getId().equals(oType.getId())) {
                throw new RuntimeException("分类名已存在!");
            }
            typeService.update(type);
            return "redirect:/type/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", type);
            return "admin/typeEdit";
        }

    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(Type type, Model model) {
        try {
            if (type.getName() == null || "".equals(type.getName().trim())) {
                throw new RuntimeException("分类名不能为空!");
            }
            Type oType = typeService.findByName(type.getName());
            if (oType != null) {
                throw new RuntimeException("分类名已存在!");
            }
            typeService.save(type);
            return "redirect:/type/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", type);
            return "admin/typeAdd";
        }
    }

    @RequestMapping(value = "toAdd")
    public String toAdd() {
        return "admin/typeAdd";
    }

}
