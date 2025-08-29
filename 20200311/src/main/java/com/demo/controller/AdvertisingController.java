package com.demo.controller;

import com.demo.pojo.Advertising;
import com.demo.pojo.Information;
import com.demo.service.AdvertisingService;
import com.demo.service.InformationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;


@Controller
@RequestMapping(value = "/advertising")
public class AdvertisingController {

    @Autowired
    private AdvertisingService advertisingService;
    @Autowired
    private InformationService informationService;
    @Autowired
    private HttpSession session;
    @Autowired
    private HttpServletRequest request;
    @Autowired
    private HttpServletResponse response;

    @RequestMapping(value = "/findById")
    public String findById(Integer id) {
        try {
            Advertising advertising = advertisingService.findById(id);
            request.setAttribute("entity", advertising);
            return "admin/advertisingEdit";
        } catch (Exception e) {
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/findAll")
    public String findAll(Model model) {
        try {
            model.addAttribute("list", advertisingService.findAll());
            return "admin/advertisingList";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }


    @RequestMapping(value = "/delete")
    public String delete(Integer id) {
        try {
            advertisingService.delete(id);
            return "redirect:/advertising/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/500";
        }
    }

    @RequestMapping(value = "/update")
    public String update(Advertising advertising,Model model) {
        try {
            if (advertising.getImage() == null || "".equals(advertising.getImage().trim())) {
                throw new RuntimeException("图片不能为空!");
            }
            advertisingService.update(advertising);
            return "redirect:/advertising/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", advertising);
            return "admin/advertisingEdit";
        }

    }

    @RequestMapping(value = "/save", method = RequestMethod.POST)
    public String save(Advertising advertising, Model model) {
        try {
            if (advertising.getImage() == null || "".equals(advertising.getImage().trim())) {
                throw new RuntimeException("图片不能为空!");
            }
            advertisingService.save(advertising);
            return "redirect:/advertising/findAll";
        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("msg", e.getMessage());
            model.addAttribute("entity", advertising);
            List<Information> list = informationService.findAll();
            request.setAttribute("informationList", list);
            return "admin/advertisingAdd";
        }
    }

    @RequestMapping(value = "toAdd")
    public String toAdd() {
        return "admin/advertisingAdd";
    }
}
