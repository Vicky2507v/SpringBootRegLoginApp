package in.vicky.main.services;

import in.vicky.main.entities.User;

public interface UserService {
	// user registered or not 
	public boolean register(User user);
	// user logged in or not 
	public User loginser(String email, String password);
}
