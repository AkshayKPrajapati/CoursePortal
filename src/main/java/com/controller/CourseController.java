package com.controller;

import java.nio.file.Path;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class CourseController {

    @RequestMapping(path="/")
	public String getIndex(){
		System.out.println("Index page loaded ");
		return "index";
	}
	
	
}
