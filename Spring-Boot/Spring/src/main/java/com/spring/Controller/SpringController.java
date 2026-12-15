package com.spring.Controller;

import org.springframework.stereotype.Controller;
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
    public String getInJSP(){
        return "view";
    }
}
