package springboot.recruitmentmangesystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import springboot.recruitmentmangesystem.model.Job;
import springboot.recruitmentmangesystem.model.JobApplication;
import springboot.recruitmentmangesystem.model.Profile;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.repository.JobApplicationRepository;
import springboot.recruitmentmangesystem.repository.JobRepository;
import springboot.recruitmentmangesystem.repository.ProfileRepository;
import springboot.recruitmentmangesystem.repository.UserRepository;
import springboot.recruitmentmangesystem.service.CurrentUserService;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

	private final JobRepository jobRepository;
	private final UserRepository userRepository;
	private final ProfileRepository profileRepository;
	private final JobApplicationRepository jobApplicationRepository;
	private final CurrentUserService currentUserService;

	public AdminController(JobRepository jobRepository, UserRepository userRepository, ProfileRepository profileRepository, JobApplicationRepository jobApplicationRepository, CurrentUserService currentUserService) {
		this.jobRepository = jobRepository;
		this.userRepository = userRepository;
		this.profileRepository = profileRepository;
		this.jobApplicationRepository = jobApplicationRepository;
		this.currentUserService = currentUserService;
	}

	@PostMapping("/job")
	public ResponseEntity<?> createJob(@RequestBody Job job) {
		User admin = currentUserService.getCurrentUserOrThrow();
		job.setPostedBy(admin);
		job.setPostedOn(OffsetDateTime.now());
		job.setTotalApplications(0);
		job = jobRepository.save(job);
		return ResponseEntity.ok(Map.of("job_id", job.getId()));
	}

	@GetMapping("/job/{job_id}")
	public ResponseEntity<?> getJob(@PathVariable("job_id") Long jobId) {
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new IllegalArgumentException("Job not found"));
		List<JobApplication> apps = jobApplicationRepository.findAllByJob(job);
		return ResponseEntity.ok(Map.of("job", job, "applicants", apps));
	}

	@GetMapping("/applicants")
	public ResponseEntity<List<User>> getAllUsers() {
		return ResponseEntity.ok(userRepository.findAll());
	}

	@GetMapping("/applicant/{applicant_id}")
	public ResponseEntity<Profile> getApplicantProfile(@PathVariable("applicant_id") Long applicantId) {
		User user = userRepository.findById(applicantId).orElseThrow(() -> new IllegalArgumentException("User not found"));
		Profile profile = profileRepository.findByApplicant(user).orElse(null);
		return ResponseEntity.ok(profile);
	}
}




