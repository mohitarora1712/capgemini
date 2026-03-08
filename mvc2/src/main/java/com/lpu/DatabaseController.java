package com.lpu;



import com.lpu.UserDetails;
import com.lpu.UserService;

public class DatabaseController {
	
	private UserService us = new UserService();
	
	public void registerUser(String username, String email) {
		UserDetails user = new UserDetails(username,email);
		
		us.save(user);
	}
	
	public String findU(int userId) {
		
		String user = us.findUser(userId);
		
		return user;
	}
}

