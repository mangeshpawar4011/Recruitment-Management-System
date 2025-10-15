package springboot.recruitmentmangesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.recruitmentmangesystem.model.Profile;
import springboot.recruitmentmangesystem.model.User;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<Profile, Long> {
	Optional<Profile> findByApplicant(User applicant);
}




