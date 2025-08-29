package com.demo.controller;

import com.demo.pojo.Comment;
import com.demo.pojo.User;
import com.demo.service.InformationService;
import com.demo.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.text.SimpleDateFormat;
import java.util.Date;


@Controller
@RequestMapping(value = "/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private HttpServletResponse response;
    @Autowired
    private InformationService informationService;




    @RequestMapping(value = "/findByInformation")
    public String findByInformation(Model model,Integer information) {
        try {
            model.addAttribute("list", commentService.findByInformation(information));
            return "admin/commentList";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


    @RequestMapping(value = "/delete")
    public String delete(Integer id) {
        try {
            commentService.delete(id);
            return "redirect:/comment/findByInformation?information="+id;
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }



    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(Comment comment, Model model) {
        try {
            User user = (User) session.getAttribute("user");
            if (user==null){
                return "redirect:/login";
            }
            Date date = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            comment.setCreateUser(user.getName() );
            comment.setCreateDate(sdf.format(date));
            commentService.save(comment);
            return "redirect:/information/show?id="+comment.getInformation();
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


}
