package com.lakshman.securityDemo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class Controller {
private final Logger logger = LoggerFactory.getLogger(Controller.class);
    @GetMapping("/getdata")
    public String getDetails(){
        logger.info("Getting data from Controller {}", Controller.class.hashCode());
        System.out.println("Getting data from Controller. ");
        return "Hello";
    }
}
