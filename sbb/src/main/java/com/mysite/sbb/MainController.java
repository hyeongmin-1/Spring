package com.mysite.sbb;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;



/*@Controller
public class MainController {
    @GetMapping("/sbb")
    public void index(){
        System.out.println("index");
    }
    터미널에 문자 출력은 되나 웹에는 500오류 
    즉 메서드 오류가 나서 표시가 안된다.    
}*/
@Controller
public class MainController {
    
    @GetMapping("/sbb")
    @ResponseBody
    public String index() {
        return "안녕하세요. 조금 있으면 크리스마스네요";
    }
    @GetMapping("/")
    public String root() {
        return "redirect:/question/list";
    }
        
    
}

