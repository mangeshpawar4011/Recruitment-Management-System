package springboot.recruitmentmangesystem.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import springboot.recruitmentmangesystem.dto.SignupRequest;
import springboot.recruitmentmangesystem.model.Profile;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.repository.ProfileRepository;
import springboot.recruitmentmangesystem.repository.UserRepository;

@Service
public class AuthService {
	private final UserRepository userRepository;
	private final ProfileRepository profileRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthService(UserRepository userRepository, ProfileRepository profileRepository, PasswordEncoder passwordEncoder) {
		this.userRepository = userRepository;
		this.profileRepository = profileRepository;
		this.passwordEncoder = passwordEncoder;
	}

	@Transactional
	public User register(SignupRequest req) {
		if (userRepository.existsByEmail(req.getEmail())) {
			throw new IllegalArgumentException("Email already registered");
		}
		User user = new User();
		user.setName(req.getName());
		user.setEmail(req.getEmail());
		user.setPasswordHash(passwordEncoder.encode(req.getPassword()));
		user.setProfileHeadline(req.getProfileHeadline());
		user.setUserType(req.getUserType());
		user = userRepository.save(user);
		// Create empty profile for applicant; admin may not need it, but safe to create
		Profile profile = new Profile();
		profile.setApplicant(user);
		profileRepository.save(profile);
		return user;
	}
}


