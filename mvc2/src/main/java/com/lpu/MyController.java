package com.lpu;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.lpu.database.controller.DatabaseController;

@Controller
public class MyControllers {
	
	private String username;
	private String email;
	private DatabaseController dc;
	
	@RequestMapping("/login")
	public ModelAndView giveLogin(@RequestParam(value = "username") String userN,
			@RequestParam(value = "email") String emaill) {
		
		dc = new DatabaseController();
		
		dc.registerUser(userN, emaill);
		
		System.out.println(userN+" "+emaill);
		
		ModelAndView mv = new ModelAndView();
		
		mv.addObject("username", userN);
		mv.addObject("email", emaill);
		mv.setViewName("display.jsp");
		
		return mv;
	}
	
	@RequestMapping("/findUser")
	public ModelAndView findTheUser(@RequestParam(value = "userId") int userId) {
		
		dc = new DatabaseController();
		
//		dc.rUser(userN, emaill);
		String[] userDetails = dc.findU(userId).split(" ");
		
		
		ModelAndView mv = new ModelAndView();
		
		mv.addObject("username", userDetails[0]);
		mv.addObject("email", userDetails[1]);
		mv.setViewName("display.jsp");
		
		return mv;
	}
	
	@RequestMapping("/user")
	public String giveUserDetails(Model model) {
		model.addAttribute("name", "Nityam");
		model.addAttribute("email", "nityamsalgotra900@gmail.com");
		return "user.jsp";
	}
	
//	@RequestMapping("/reg")
//	public String giveReg() {
//		return 
//	}
	
}
