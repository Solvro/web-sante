package kn.solvro.papuaadmin.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class IndexController {


    @RequestMapping("/private")
    public String index(){
        return "private";
    }

    @RequestMapping("/")
    public String lol(){
        return "index";
    }
}
