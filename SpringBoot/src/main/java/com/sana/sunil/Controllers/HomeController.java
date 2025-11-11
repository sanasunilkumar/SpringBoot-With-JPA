package com.sana.sunil.Controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.sana.sunil.EntryService.EntryInterface;
import com.sana.sunil.UserService.UserServiceClass;
import com.sana.sunil.entites.data;
import com.sana.sunil.entites.user;

import jakarta.servlet.http.HttpSession;

@Controller
public class HomeController {

	@Autowired
	private EntryInterface er;
	public EntryInterface getEr() {
		return er;
	}

	public void setEr(EntryInterface er) {
		this.er = er;
	}

	@Autowired
	private HttpSession session;
	public HttpSession getSession() {
		return session;
	}

	public void setSession(HttpSession session) {
		this.session = session;
	}

	@Autowired
	private UserServiceClass us;
	public UserServiceClass getUs() {
		return us;
	}

	public void setUs(UserServiceClass us) {
		this.us = us;
	}

	@GetMapping("/")
	public String homePage(Model model)
	{
		return "home";
	}
	
	@GetMapping("/register")
	public String RegisterForm(Model model)
	{
		return "register";
	}
	
	@GetMapping("/registerUser")
	public String saveRegisteruser(@ModelAttribute("u") user u)
	{
		us.insertUser(u);
		return "home";
	}
	
	@GetMapping("/authenticate")
	public String AuthenticateUser(@ModelAttribute("u") user u, Model model)
	{
		user use=us.findByUsername(u.getUsername());
		String view="home";
		if(use!=null && use.getPassword().equalsIgnoreCase(u.getPassword()))
		{
			session.setAttribute("username", use);
			model.addAttribute("userdata",use);
			view="amma";
			List<data> da=er.findByUserid(use.getId());
			model.addAttribute("data",da);
		}
		return view;
	}
	
	@GetMapping("/view")
	public String ViewData(@RequestParam("id") int id, Model model)
	{
		data d=er.findbyid(id);
		user use=(user)session.getAttribute("username");
		model.addAttribute("data",d);
		return "view";
	}
	
	
	@GetMapping("/backhome")
	public String Backhome(Model model)
	{
		user use=(user)session.getAttribute("username");
			model.addAttribute("userdata",use);
			List<data> da=er.findByUserid(use.getId());
			model.addAttribute("data",da);
		return "amma";
	}
	
	@GetMapping("/update")
	public String UpdateData(@RequestParam("id") int id, Model model)
	{
		data d=er.findbyid(id);
		user use=(user)session.getAttribute("username");
		model.addAttribute("data",d);
		model.addAttribute("user",use);
		return "update";
	}
	
	
	@GetMapping("/updatedata")
	public String updatebackhome(@ModelAttribute("da") data da, Model model)
	{
		
		user use=(user)session.getAttribute("username");
			model.addAttribute("userdata",use);
			er.updatedata(da);
			List<data> dat=er.findByUserid(use.getId());
			model.addAttribute("data",dat);
		return "amma";

	}
	
	
	@GetMapping("/delete")
	public String deleteeData(@RequestParam("id") int id, Model model)
	{
		data d=er.findbyid(id);
		er.deletedata(d);
		user use=(user)session.getAttribute("username");
		List<data> dat=er.findByUserid(use.getId());
		model.addAttribute("data",dat);
	return "amma";
	}
	
	@GetMapping("/signout")
	public String signoutform()
	{
		session.invalidate();
		return "home";
	}
	
	@GetMapping("/addentry")
	public String addEntry(Model model)
	{
		user use=(user)session.getAttribute("username");
		model.addAttribute("user",use);
		return "entry";
	}
	
	@GetMapping("/entrysave")
	public String saveentry(@ModelAttribute("da") data da, Model model)
	{
		user use=(user)session.getAttribute("username");
		model.addAttribute("userdata",use);
		er.insertdata(da);
		List<data> dat=er.findByUserid(use.getId());
		model.addAttribute("data",dat);
	return "amma";
	}
	
}
