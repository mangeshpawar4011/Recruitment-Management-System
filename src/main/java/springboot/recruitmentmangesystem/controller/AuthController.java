package springboot.recruitmentmangesystem.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;
import springboot.recruitmentmangesystem.dto.AuthResponse;
import springboot.recruitmentmangesystem.dto.LoginRequest;
import springboot.recruitmentmangesystem.dto.SignupRequest;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.security.JwtUtil;
import springboot.recruitmentmangesystem.service.AuthService;

import java.util.Map;

@RestController
public class AuthController {

	private final AuthService authService;
	private final AuthenticationManager authenticationManager;
	private final JwtUtil jwtUtil;

	public AuthController(AuthService authService, AuthenticationManager authenticationManager, JwtUtil jwtUtil) {
		this.authService = authService;
		this.authenticationManager = authenticationManager;
		this.jwtUtil = jwtUtil;
	}

	@PostMapping("/signup")
	public ResponseEntity<?> signup(@Valid @RequestBody SignupRequest request) {
		User user = authService.register(request);
		return ResponseEntity.ok(Map.of("id", user.getId(), "email", user.getEmail()));
	}

	@PostMapping("/login")
	public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
		Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));
		UserDetails userDetails = (UserDetails) auth.getPrincipal();
		String token = jwtUtil.generateToken(userDetails.getUsername(), Map.of("roles", userDetails.getAuthorities()));
		return ResponseEntity.ok(new AuthResponse(token));
	}
}



