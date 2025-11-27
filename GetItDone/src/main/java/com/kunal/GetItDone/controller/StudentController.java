package com.kunal.GetItDone.controller;

import Entity.Student;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("journal")
public class StudentController {


    @GetMapping
    public List<Student> getall(){
        return null;
    }
    @PostMapping
    public  boolean CreateStudent(@RequestBody Student student){
    return true;
    }
    @GetMapping("id/{myId}")
    public Student getById(@PathVariable long id){
        return null;
    }
}