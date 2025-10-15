package springboot.recruitmentmangesystem.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "jobs")
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class Job {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	@Column(length = 4000)
	private String description;

	@Column(nullable = false)
	private OffsetDateTime postedOn;

	@Column(nullable = false)
	private Integer totalApplications = 0;

	@Column(nullable = false)
	private String companyName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "posted_by")
    @JsonIgnore
    private User postedBy;

    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private Set<JobApplication> applications = new HashSet<>();

	public Job() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }

	public String getDescription() { return description; }
	public void setDescription(String description) { this.description = description; }

	public OffsetDateTime getPostedOn() { return postedOn; }
	public void setPostedOn(OffsetDateTime postedOn) { this.postedOn = postedOn; }

	public Integer getTotalApplications() { return totalApplications; }
	public void setTotalApplications(Integer totalApplications) { this.totalApplications = totalApplications; }

	public String getCompanyName() { return companyName; }
	public void setCompanyName(String companyName) { this.companyName = companyName; }

	public User getPostedBy() { return postedBy; }
	public void setPostedBy(User postedBy) { this.postedBy = postedBy; }

	public Set<JobApplication> getApplications() { return applications; }
	public void setApplications(Set<JobApplication> applications) { this.applications = applications; }
}


