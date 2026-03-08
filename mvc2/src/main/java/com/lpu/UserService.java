package com.lpu;



import com.lpu.UserDAO;
import com.lpu.UserDetails;

public class UserService {
	private UserDAO userDao = new UserDAO();
	
	public void save(UserDetails user) {
		
		if(user != null) {
			userDao.saveUser(user);
		}
	}
	
	public String findUser(int userId) {
		UserDetails user = userDao.findUser(userId);
		
		if(user != null) {
			return user.getUserName() +" "+ user.getEmail();
		}
		return "User not found";
	}
}

