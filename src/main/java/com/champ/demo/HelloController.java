package com.champ.demo;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;
;

@RestController
@RequestMapping("/users")
//@CrossOrigin(origins = "http://http://127.0.0.1:5500")
public class HelloController {

    private  List<Map<String, Object>> users = new  ArrayList<>();
    {
    users.add(Map.of("id", 1, "name", "Champ", "email", "champ@example"));
    users.add(Map.of("id", 2, "name", "Elliot", "email", "elliot@fsocity.com"));

    }

    @GetMapping
    public List<Map<String,Object>> getAllUsers() {
        return users;
    }

    @GetMapping("/{id}")
    public Map<String, Object> getUserById(@PathVariable Integer id) {
        return users.stream()
                .filter(user -> user.get("id").equals(id))
                .findFirst()
                .orElse(Map.of("error", "User not found"));
    }
    @GetMapping("/{id}/name")
    public String getName(@PathVariable Integer id) {
        return users.stream()
                .filter(user -> user.get("id").equals(id))
                .map(user -> (String) user.get("name"))
                .findFirst()
                .orElse("User not found");
    }
    @PostMapping("/add")
    public String addUser(@RequestParam int id,@ RequestParam String name, @RequestParam String email){
        users.add((Map.of("id",id,"name",name,"email",email)));
        System.out.println(users.get(id-1));
        return "User added";
    }




    }
//@Controller
//class Home{
//    @PostMapping("/users/contact")
//    public String  postReq(@ModelAttribute ContactForm form){
//        System.out.println("New message from : "+form.getName());
//        System.out.println("Message : "+form.getMessage());
//        return "redirect:/thank.html";
//    }











