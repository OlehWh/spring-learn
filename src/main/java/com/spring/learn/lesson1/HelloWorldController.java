package com.spring.learn.lesson1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloWorldController {
    /**

     * Method that called after opening /hello endpoint
     */
    @GetMapping
    public String sayHello() {
        return "Hello World";
    }
}
