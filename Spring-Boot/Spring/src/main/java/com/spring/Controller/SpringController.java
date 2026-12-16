package com.spring.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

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

    @GetMapping("/send")
    public String send(Model model){
        model.addAttribute("name","mirrr");
        return "data";
    }
}
