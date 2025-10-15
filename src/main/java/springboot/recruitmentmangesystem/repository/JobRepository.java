package springboot.recruitmentmangesystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import springboot.recruitmentmangesystem.model.Job;

public interface JobRepository extends JpaRepository<Job, Long> {
}




