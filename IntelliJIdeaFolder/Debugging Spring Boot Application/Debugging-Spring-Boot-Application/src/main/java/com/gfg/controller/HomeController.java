package com.gfg.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HomeController
{
    @GetMapping("/home") // http://localhost:8080/api/home
    public ResponseEntity<?> homePage()
    {
        System.out.println("in homePage()...1");
        System.out.println("in homePage()...2");
        System.out.println("in homePage()...3");
        System.out.println("in homePage()...4");
        System.out.println("in homePage()...5");

        String str="This is home controller...!!!!";
        str=str.toUpperCase();
        str=str.toLowerCase();
        return new ResponseEntity<>("this is home controller...!!!", HttpStatus.OK);
    }
}
