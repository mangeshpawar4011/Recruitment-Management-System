package springboot.recruitmentmangesystem.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "profiles")
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class Profile {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@OneToOne
	@JoinColumn(name = "applicant_id", nullable = false, unique = true)
	private User applicant;

	@Column
	private String resumeFileAddress;

	@Column(length = 4000)
	private String skills;

	@Column(length = 4000)
	private String education;

	@Column(length = 4000)
	private String experience;

	@Column
	private String name;

	@Column
	private String email;

	@Column
	private String phone;

	public Profile() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public User getApplicant() { return applicant; }
	public void setApplicant(User applicant) { this.applicant = applicant; }

	public String getResumeFileAddress() { return resumeFileAddress; }
	public void setResumeFileAddress(String resumeFileAddress) { this.resumeFileAddress = resumeFileAddress; }

	public String getSkills() { return skills; }
	public void setSkills(String skills) { this.skills = skills; }

	public String getEducation() { return education; }
	public void setEducation(String education) { this.education = education; }

	public String getExperience() { return experience; }
	public void setExperience(String experience) { this.experience = experience; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPhone() { return phone; }
	public void setPhone(String phone) { this.phone = phone; }
}


