package com.lpu;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

@Controller 
//TAKE REQ SEND RES TO CLIENT(BROWSER)
public class MyController {
	

	
	@RequestMapping("/hi")
	public String takeReqHi() {
		return "page.jsp";
	}
	
	@RequestMapping("/login")
	public String login() {
		return "login.jsp";
	}
	
	@RequestMapping("/logout")
	public String logout() {
		return "logout.jsp";
	}
	
	@RequestMapping("/data")
	public String sendData(Model model) {
		model.addAttribute("name","Raju");
		model.addAttribute("phone",888);
		return "display.jsp";
	}
	
	@RequestMapping("/mv")
	public ModelAndView sendData2(ModelAndView mv) {
		mv.addObject("name","Ramu");//SETTING DATA FOR JSP PAGE
		mv.addObject("phone",999);
		mv.setViewName("display.jsp");//SETTING PAGE IN MV
		return mv;
		
	}
	@RequestMapping("/form")
	public String form() {
		return "register.jsp";
	}
	
	@RequestMapping("/reg")
	public ModelAndView registeter(@RequestParam(value="n") String name,
								   @RequestParam(value="e") String email,
								   @RequestParam(value="p") String phone) {
		ModelAndView mv=new ModelAndView();
		mv.addObject("name", name);
		mv.addObject("email", email);
		mv.addObject("phone", phone);
		mv.setViewName("display.jsp");
		return mv;
	}
	
//	@RequestMapping("/reg2")
//	public ModelAndView registeter2(@ModelAttribute Student s) {
//		ModelAndView mv=new ModelAndView();
//		mv.addObject("name", s.getName());
//		mv.addObject("email", s.getEmail());
//		mv.addObject("phone", s.getPhone());
//		mv.setViewName("display.jsp");
//		return mv;
//	}
	
	
	
	@RequestMapping("/home")
	public String home() {
		return "home";
	}
	
	

}
