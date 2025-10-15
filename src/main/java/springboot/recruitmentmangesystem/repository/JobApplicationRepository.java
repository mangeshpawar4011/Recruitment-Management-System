package springboot.recruitmentmangesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.recruitmentmangesystem.model.Job;
import springboot.recruitmentmangesystem.model.JobApplication;
import springboot.recruitmentmangesystem.model.User;

import java.util.List;
import java.util.Optional;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Long> {
	Optional<JobApplication> findByJobAndApplicant(Job job, User applicant);
	List<JobApplication> findAllByJob(Job job);
}




