package com.mysite.sbb;

//import org.springframework.stereotype.Controller;
//import org.springframework.annotation.ResponseBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    @GetMapping("/hello")
    public String hello(){
        return "안녕하세요 sbb에 오신 것을 환영합니다.";
    }

}
/*@Controller
public class Hello{
    @GetMapping("/sbb")
    @ResponseBody
    public String hello(){
        return "안녕하세요 sbb에 오신 것을 환영합니다. 2 ";    
    }
}*/
