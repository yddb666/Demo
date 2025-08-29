package com.demo.controller;

import com.demo.pojo.Advertising;
import com.demo.pojo.Information;
import com.demo.pojo.Type;
import com.demo.service.AdvertisingService;
import com.demo.service.InformationService;
import com.demo.service.TypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mock.web.PassThroughFilterChain;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import javax.security.auth.login.LoginContext;
import javax.servlet.http.HttpSession;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Controller
public class IndexController {
    @Autowired
    private AdvertisingService advertisingService;

    @Autowired
    private TypeService typeService;

    @Autowired
    private HttpSession session;

    @Autowired
    private InformationService informationService;

    @RequestMapping("/{path}")
    public String index(Model model, @PathVariable("path") String path) {
        if ("index".equals(path)) {
            List<Advertising> advertisingList = advertisingService.findAll();
            model.addAttribute("advertisingList", advertisingList);

                List<Map<String, Object>> typeData = new ArrayList<>();
                for (Type type : typeService.findAll()) {
                    Map<String, Object> map = new HashMap<>();
                    map.put("type", type);
                    List<Information> list = informationService.findByType(type.getId());
                    map.put("list", list);
                    typeData.add(map);
                }
                session.setAttribute("typeData", typeData);

        }else if ("logout".equals(path)){
            session.removeAttribute("user");
            session.removeAttribute("admin");
            return "redirect:/index";
        }
        return path;

    }

    @RequestMapping("/admin/index")
    public String adminIndex() {

        return "admin/index";
    }
}
