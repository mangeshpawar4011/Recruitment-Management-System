package springboot.recruitmentmangesystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.service.CurrentUserService;

import java.util.Map;

@RestController
public class UserController {

	private final CurrentUserService currentUserService;

	public UserController(CurrentUserService currentUserService) {
		this.currentUserService = currentUserService;
	}

	@GetMapping("/me")
	public ResponseEntity<?> me(Authentication authentication) {
		User me = currentUserService.getCurrentUserOrThrow();
		return ResponseEntity.ok(Map.of(
				"id", me.getId(),
				"name", me.getName(),
				"email", me.getEmail(),
				"userType", me.getUserType().name()
		));
	}
}




