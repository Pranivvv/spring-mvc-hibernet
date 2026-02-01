package com.praniv.spring_mvc_hibernet.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.praniv.spring_mvc_hibernet.dao.UserDao;
import com.praniv.spring_mvc_hibernet.model.User;

@Controller
public class UserController {
	
	@Autowired
	UserDao uDao;
	
	@RequestMapping("/")
	public String home() {
		return "index";
	}
	
	@GetMapping("/getallusers")
	public String getAllUsers(Model m) {
		m.addAttribute("users", uDao.getAll());
		return "ShowUsers";
	}
	
	@GetMapping("/getuser")
	public String getUser(@RequestParam("id") int id, Model m) {
		m.addAttribute("user", uDao.getUser(id));
		return "ShowSingleUser";
	}
	
	@PostMapping("/adduser")
	public String adduser(@ModelAttribute User user) {
		uDao.adduser(user);
		return "ShowSingleUser";
	}
}
