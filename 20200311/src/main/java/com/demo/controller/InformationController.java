package com.demo.controller;

import com.demo.pojo.Admin;
import com.demo.pojo.Information;
import com.demo.pojo.Type;
import com.demo.pojo.User;
import com.demo.service.CommentService;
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
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.stream.Collectors;


@Controller
@RequestMapping(value = "/information")
public class InformationController {

    @Autowired
    private InformationService informationService;
    @Autowired
    private TypeService typeService;
    @Autowired
    private CommentService commentService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private HttpServletResponse response;

    @RequestMapping(value = "/findById")
    public String findById(Integer id, Model model) {
        try {
            Information information = informationService.findById(id);
            List<Type> list = typeService.findAll();
            model.addAttribute("typeList", list);
            model.addAttribute("entity", information);
            return "admin/informationEdit";
        } catch (Exception e) {
            return "redirect:/500";
        }
    }
    @RequestMapping(value = "/findByType")
    public String findByType(Integer type, Model model) {
        try {
            List<Information> list = informationService.findByType(type);
            model.addAttribute("list", list);
            model.addAttribute("type", typeService.findById(type));
            return "informationType";
        } catch (Exception e) {
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/show")
    public String informationShow(Integer id, Model model) {
        try {
            Information information = informationService.findById(id);
            List<Type> list = typeService.findAll();
            model.addAttribute("entity", information);
            Map<String, String> map = new HashMap<>();
            for (Type type : typeService.findAll()) {
                map.put("type" + type.getId(),type.getName());
            }
            model.addAttribute("typeMap", map);
            User user = (User) session.getAttribute("user");
            model.addAttribute("comment",commentService.findByInformation(id));
            if (user != null) {
                Map<String, Objects> result = informationService.findFavorite(user.getId(), id);
                model.addAttribute("favorite", result == null ? false : true);
            }
            return "informationShow";
        } catch (Exception e) {
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/findAll")
    public String findAll(Model model) {
        try {
            model.addAttribute("list", informationService.findAll());
            List<Type> list = typeService.findAll();
            Map<String, String> map = new HashMap<>();
            for (Type type : typeService.findAll()) {
                map.put("type" + type.getId(),type.getName());
            }
            model.addAttribute("typeMap", map);
            return "admin/informationList";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


    @RequestMapping(value = "/delete")
    public String delete(Integer id) {
        try {
            informationService.delete(id);
            return "redirect:/information/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/update")
    public String update(Information information, Model model) {
        try {
            if (information.getTitle() == null || "".equals(information.getTitle().trim())) {
                throw new RuntimeException("标题不能为空!");
            }
            Information oInformation = informationService.findByTitle(information.getTitle());
            if (oInformation != null && !oInformation.getId().equals(information.getId())) {
                throw new RuntimeException("标题已存在!");
            }
            if (information.getContent() == null || "".equals(information.getContent().trim())) {
                throw new RuntimeException("内容不能为空!");
            }
            if (information.getType() == null || "".equals(information.getType().trim())) {
                throw new RuntimeException("分类不能为空!");
            }
            Date date = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            information.setUpdateUser(((Admin) session.getAttribute("admin")).getName());
            information.setUpdateDate(sdf.format(date));
            informationService.update(information);
            return "redirect:/information/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", information);
            List<Type> list = typeService.findAll();
            model.addAttribute("typeList", list);
            return "admin/informationEdit";
        }

    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(Information information, Model model) {
        try {
            if (information.getTitle() == null || "".equals(information.getTitle().trim())) {
                throw new RuntimeException("标题不能为空!");
            }
            Information oInformation = informationService.findByTitle(information.getTitle());
            if (oInformation != null) {
                throw new RuntimeException("标题已存在!");
            }
            if (information.getContent() == null || "".equals(information.getContent().trim())) {
                throw new RuntimeException("内容不能为空!");
            }
            if (information.getType() == null || "".equals(information.getType().trim())) {
                throw new RuntimeException("分类不能为空!");
            }
            Date date = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            information.setCreateUser(((Admin) session.getAttribute("admin")).getName());
            information.setCreateDate(sdf.format(date));
            information.setUpdateUser(((Admin) session.getAttribute("admin")).getName());
            information.setUpdateDate(sdf.format(date));
            informationService.save(information);
            return "redirect:/information/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", information);
            List<Type> list = typeService.findAll();
            model.addAttribute("typeList", list);
            return "admin/informationAdd";
        }
    }

    @RequestMapping(value = "toAdd")
    public String toAdd(Model model) {
        List<Type> list = typeService.findAll();
        model.addAttribute("typeList", list);
        return "admin/informationAdd";
    }

    @RequestMapping(value = "favorite")
    public String favorite(Integer id,Boolean status) {
        User user = (User) session.getAttribute("user");
        if (user != null) {
            informationService.favorite(user.getId(), id,status);
        } else {
            return "login";
        }
        return "redirect:/information/show?id="+id;
    }

    @RequestMapping(value = "/findFavorite")
    public String findFavorite( Model model) {
        try {
           List<Map<String,Object>> list = informationService.findFavoriteByUid( ((User) session.getAttribute("user")).getId());
            List<Information> informationList = new ArrayList<>();
            for (Map<String, Object> map : list) {
                informationList.add(informationService.findById((Integer) map.get("iid")));
            }
            model.addAttribute("list",informationList);
            return "favorite";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/search")
    public String search(String title, Model model) {
        try {
            List<Information> informationList= informationService.findByLikeTitle(title);
            model.addAttribute("list",informationList);
            model.addAttribute("title",title);
            return "informationSearch";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }
}
