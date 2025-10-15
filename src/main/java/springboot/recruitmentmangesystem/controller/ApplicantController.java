package springboot.recruitmentmangesystem.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import springboot.recruitmentmangesystem.model.Job;
import springboot.recruitmentmangesystem.model.JobApplication;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.repository.JobApplicationRepository;
import springboot.recruitmentmangesystem.repository.JobRepository;
import springboot.recruitmentmangesystem.service.CurrentUserService;
import springboot.recruitmentmangesystem.service.ResumeService;

import java.io.IOException;
import java.time.OffsetDateTime;
import java.util.List;
import java.util.Map;

@RestController
public class ApplicantController {

	private final ResumeService resumeService;
	private final CurrentUserService currentUserService;
	private final JobRepository jobRepository;
	private final JobApplicationRepository jobApplicationRepository;

	public ApplicantController(ResumeService resumeService, CurrentUserService currentUserService, JobRepository jobRepository, JobApplicationRepository jobApplicationRepository) {
		this.resumeService = resumeService;
		this.currentUserService = currentUserService;
		this.jobRepository = jobRepository;
		this.jobApplicationRepository = jobApplicationRepository;
	}

	@PostMapping("/uploadResume")
	@PreAuthorize("hasRole('APPLICANT')")
	public ResponseEntity<?> uploadResume(@RequestParam("file") MultipartFile file) throws IOException {
		User me = currentUserService.getCurrentUserOrThrow();
		var profile = resumeService.uploadAndParse(me, file);
		return ResponseEntity.ok(Map.of("profileId", profile.getId(), "resumeFileAddress", profile.getResumeFileAddress()));
	}

	@GetMapping("/jobs")
	public ResponseEntity<List<Job>> listJobs() {
		return ResponseEntity.ok(jobRepository.findAll());
	}

	@GetMapping("/jobs/apply")
	@PreAuthorize("hasRole('APPLICANT')")
	public ResponseEntity<?> applyJob(@RequestParam("job_id") Long jobId) {
		User me = currentUserService.getCurrentUserOrThrow();
		Job job = jobRepository.findById(jobId).orElseThrow(() -> new IllegalArgumentException("Job not found"));
		jobApplicationRepository.findByJobAndApplicant(job, me).ifPresent(existing -> { throw new IllegalArgumentException("Already applied"); });
		JobApplication app = new JobApplication();
		app.setJob(job);
		app.setApplicant(me);
		app.setAppliedOn(OffsetDateTime.now());
		jobApplicationRepository.save(app);
		job.setTotalApplications(job.getTotalApplications() + 1);
		jobRepository.save(job);
		return ResponseEntity.ok(Map.of("applicationId", app.getId()));
	}
}


