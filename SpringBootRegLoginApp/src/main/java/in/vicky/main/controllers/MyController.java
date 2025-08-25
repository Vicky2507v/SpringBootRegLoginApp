package in.vicky.main.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import in.vicky.main.entities.User;
import in.vicky.main.services.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.ui.Model;

// it is a class which manages the HTTP request and returns the response.
// To create the controller @Controller is needed.

@Controller
public class MyController {
	@Autowired
	private UserService userService;
	/* A Model interface is used to pass data from he controller to the view, allowing attributes to be added
	and access during rendering of the view (e.g. HTML page) */
	
	@GetMapping("/regPage") // same name as index.html <a href="regPage"> has.
	// @GetMapping means it handles GET requests used while data fetching and show a page.
	public String openRegPage(Model model) 
	{	
		model.addAttribute("user", new User()); // model.addAttribute() redirect user to "register.html" page.
		return "register";
	}
	
	
	// @PostMapping means it handles POST request, usually when we submit the data.
	// automatically map form fields to a Java object, basically it is shortcut which we can get all the object of User class
	@PostMapping("/regForm")
	public String submitRegForm(@ModelAttribute("user") User user, Model model) 
	{
		boolean status = userService.register(user);
		if(status) {
			model.addAttribute("sucessMsg", "User Registered Sucessfully");
		} 
		else {
			model.addAttribute("errorMsg", "Not Registered due to some error");
		}
		
		return "register";
	}
	
	@GetMapping("/loginPage")
	public String openLoginPage(Model model) {
		
		model.addAttribute("user", new User());
		
		return "login";
	}
	
	@PostMapping("/LoginForm")
	public String submitLoginForm(@ModelAttribute("user") User user, Model model) {
		
		User validUser = userService.loginser(user.getEmail(), user.getPassword());
		
		if(validUser!=null) {
			model.addAttribute("modelName", validUser.getName());
			return "profile";
		}else {
			model.addAttribute("errorMsg","Email Id or password doesn't matched");
			return "login";
		}
	}
}	
