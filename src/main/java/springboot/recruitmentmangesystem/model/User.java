package springboot.recruitmentmangesystem.model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "users")
@JsonIgnoreProperties({"hibernateLazyInitializer","handler"})
public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String name;

	@Column(nullable = false, unique = true)
	private String email;

	@Column(nullable = false)
	private String passwordHash;

	@Column
	private String profileHeadline;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserType userType;

    @OneToOne(mappedBy = "applicant", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    @JsonIgnore
    private Profile profile;

    @OneToMany(mappedBy = "postedBy", cascade = CascadeType.ALL, orphanRemoval = false)
    @JsonIgnore
    private Set<Job> postedJobs = new HashSet<>();

	public User() {}

	public Long getId() { return id; }
	public void setId(Long id) { this.id = id; }

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPasswordHash() { return passwordHash; }
	public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

	public String getProfileHeadline() { return profileHeadline; }
	public void setProfileHeadline(String profileHeadline) { this.profileHeadline = profileHeadline; }

	public UserType getUserType() { return userType; }
	public void setUserType(UserType userType) { this.userType = userType; }

	public Profile getProfile() { return profile; }
	public void setProfile(Profile profile) { this.profile = profile; }

	public Set<Job> getPostedJobs() { return postedJobs; }
	public void setPostedJobs(Set<Job> postedJobs) { this.postedJobs = postedJobs; }
}


