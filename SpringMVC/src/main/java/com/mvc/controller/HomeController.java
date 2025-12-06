package com.mvc.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HomeController {
 
	@RequestMapping("/")
	public String indexPage()
	{
		return "index.html";
	}
	
	@RequestMapping("/home")
	public String home()
	{
		return "home.html";
	}
	
	@RequestMapping("/about")
	public String aboutMe()
	{
		return "aboutMe.html";
	}
	
	@RequestMapping("/projects")
	public String projects()
	{
		return "projects.html";
	}
	
	@RequestMapping("/contact")
	public String contact()
	{
		return "contact.html";
	}
}
