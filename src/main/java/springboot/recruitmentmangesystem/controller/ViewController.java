package springboot.recruitmentmangesystem.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {

	@GetMapping("/")
	public String home() { return "index"; }

	@GetMapping("/login-page")
	public String loginPage() { return "login"; }

	@GetMapping("/signup-page")
	public String signupPage() { return "signup"; }

	@GetMapping("/jobs-page")
	public String jobsPage() { return "jobs"; }

	@GetMapping("/upload-page")
	public String uploadPage() { return "upload"; }

	@GetMapping("/admin-page")
	public String adminPage() { return "admin"; }
}




