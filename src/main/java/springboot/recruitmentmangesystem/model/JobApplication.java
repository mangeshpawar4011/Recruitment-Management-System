package springboot.recruitmentmangesystem.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.OffsetDateTime;

@Entity
@Table(name = "applications", uniqueConstraints = {
		@UniqueConstraint(columnNames = {"job_id", "applicant_id"})
})
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class JobApplication {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "job_id", nullable = false)
	@JsonIgnore
	private Job job;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "applicant_id", nullable = false)
	private User applicant;

	@Column(nullable = false)
	private OffsetDateTime appliedOn;

	public JobApplication() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public Job getJob() { return job; }
	public void setJob(Job job) { this.job = job; }

	public User getApplicant() { return applicant; }
	public void setApplicant(User applicant) { this.applicant = applicant; }

	public OffsetDateTime getAppliedOn() { return appliedOn; }
	public void setAppliedOn(OffsetDateTime appliedOn) { this.appliedOn = appliedOn; }
}


