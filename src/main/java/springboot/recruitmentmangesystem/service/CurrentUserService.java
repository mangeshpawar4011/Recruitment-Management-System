package springboot.recruitmentmangesystem.service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.repository.UserRepository;

@Service
public class CurrentUserService {
	private final UserRepository userRepository;

	public CurrentUserService(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	public User getCurrentUserOrThrow() {
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		String email = auth.getName();
		return userRepository.findByEmail(email).orElseThrow(() -> new IllegalStateException("User not found"));
	}
}




