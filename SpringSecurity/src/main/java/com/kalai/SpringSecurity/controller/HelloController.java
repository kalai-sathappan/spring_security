package com.kalai.SpringSecurity.controller;

import com.kalai.SpringSecurity.model.StudentModel;
import com.kalai.SpringSecurity.model.Users;
import com.kalai.SpringSecurity.service.UserManagement;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class HelloController {

    @Autowired
    public UserManagement userManagement;

    List<StudentModel> l = new ArrayList<>(List.of(new StudentModel(1 , "ABC" , 20),
            new StudentModel(2 , "DEF" , 25)));

    @GetMapping("/")
    public String greet(HttpServletRequest request){
        return "Welcome to SWK" + request.getSession().getId();
    }

    @GetMapping("/hello")
    public  String hello(HttpServletRequest request){
        return "Say hello" + request.getSession().getId();
    }

    @GetMapping("/getStudent")
    public List<StudentModel> getStudent(){
        return l;
    }

    @PostMapping("/register")
    public ResponseEntity<Users> createUser(@RequestBody Users user){
        return new ResponseEntity<>(userManagement.createUser(user) , HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody Users user){
        try {
            String s = userManagement.verify(user);
            return new ResponseEntity<>(s, HttpStatus.OK);

        }
        catch (Exception e){
            return new ResponseEntity<>("No such user exists", HttpStatus.BAD_REQUEST);
        }
    }



    @GetMapping("/getUser")
    public ResponseEntity<List<Users>> getUser(){
        return new ResponseEntity<>(userManagement.getUser() , HttpStatus.OK);
    }



    @GetMapping("/csrf")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/createStudent")
    public StudentModel createStudent(){
        StudentModel s = new StudentModel(3 , "IJK" , 30);
        l.add(s);
        return s;
    }
}
