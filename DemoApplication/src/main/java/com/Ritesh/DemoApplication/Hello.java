package com.Ritesh.DemoApplication;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Hello {
    
    @RequestMapping("/")
    public String greet()
    {
        return "hello world, Welcome";
    }
    
    @RequestMapping("/int")
    public int find()
    {
        return 9;
    }
}
