package com.lakshman.securityDemo.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {
private final Logger logger = LoggerFactory.getLogger(Controller.class);
    @GetMapping("/getdata")
    public String getDetails(HttpServletRequest req){
        String sessionId = req.getSession().getId();
        logger.info("Getting data from Controller {}", Controller.class.hashCode());
        logger.info("Session Id {}",sessionId);
        System.out.println("Session Id:- "+sessionId);
        return "Hello Session Id:- " +sessionId;
    }
    @PostMapping("/")
    public String create(){
        //CSRF --> Cross Site Request Forgery
        System.out.println("From postMapping");
        return "PostMapping";
    }
}
