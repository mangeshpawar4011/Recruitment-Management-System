package springboot.recruitmentmangesystem.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import springboot.recruitmentmangesystem.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
	Optional<User> findByEmail(String email);
	boolean existsByEmail(String email);
}
