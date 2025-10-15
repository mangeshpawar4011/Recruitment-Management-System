package springboot.recruitmentmangesystem.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import springboot.recruitmentmangesystem.model.UserType;

public class SignupRequest {
	@NotBlank
	private String name;
	@NotBlank
	@Email
	private String email;
	@NotBlank
	private String password;
	@NotNull
	private UserType userType;
	private String profileHeadline;
	private String address;

	public SignupRequest() {}

	public String getName() { return name; }
	public void setName(String name) { this.name = name; }

	public String getEmail() { return email; }
	public void setEmail(String email) { this.email = email; }

	public String getPassword() { return password; }
	public void setPassword(String password) { this.password = password; }

	public UserType getUserType() { return userType; }
	public void setUserType(UserType userType) { this.userType = userType; }

	public String getProfileHeadline() { return profileHeadline; }
	public void setProfileHeadline(String profileHeadline) { this.profileHeadline = profileHeadline; }

	public String getAddress() { return address; }
	public void setAddress(String address) { this.address = address; }
}
