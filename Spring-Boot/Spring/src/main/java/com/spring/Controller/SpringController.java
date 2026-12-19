package com.spring.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;

@Controller

public class SpringController {
    @GetMapping("/get")
    @ResponseBody
    public String getInResponseBody(){
        return "hii";
    }

    @GetMapping("/bye")
    public String getInJSPBye(){
        return "bye";
    }

    @GetMapping("/Hii")
    public String getInJSPHii(){
        return "hii";
    }

    // sending data from controller to view

    @GetMapping("/send")
    public String send(Model model){
        model.addAttribute("name","mirrr");
        return "data";
    }

    @GetMapping("/ModelView")
    public ModelAndView send(){
        ModelAndView mv = new ModelAndView();
        mv.addObject("name","mirrr");
        mv.addObject("id",201);
        mv.setViewName("data");
        return mv;
    }

    // sending data from view to controller

    @GetMapping("/ViewToController")
    public String viewToController(){
        return "data1";
    }

   /* @PostMapping("/request")
    public String request(@RequestParam("name")String name,
                          @RequestParam("email")String email,
                          @RequestParam("pass")String pass, Model model){
        model.addAttribute("name",name);
        model.addAttribute("email",email);
        model.addAttribute("pass",pass);
        return "success";
    }

    */

    @PostMapping("/request")
    public String request(@ModelAttribute User user,Model model){
        model.addAttribute("user",user);
        return "display";
    }
}
