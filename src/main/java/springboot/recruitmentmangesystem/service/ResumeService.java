package springboot.recruitmentmangesystem.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.client.WebClient;
import springboot.recruitmentmangesystem.model.Profile;
import springboot.recruitmentmangesystem.model.User;
import springboot.recruitmentmangesystem.repository.ProfileRepository;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class ResumeService {

	private final ProfileRepository profileRepository;
	private final WebClient webClient;

	@Value("${app.upload.dir}")
	private String uploadDir;

	@Value("${app.resume.api.url}")
	private String apiUrl;

	@Value("${app.resume.api.key}")
	private String apiKey;

	public ResumeService(ProfileRepository profileRepository) {
		this.profileRepository = profileRepository;
		this.webClient = WebClient.builder().build();
	}

	@Transactional
	public Profile uploadAndParse(User applicant, MultipartFile file) throws IOException {
		validateFile(file);
		Path dir = Paths.get(uploadDir).toAbsolutePath();
		Files.createDirectories(dir);
		String cleaned = StringUtils.cleanPath(file.getOriginalFilename());
		String filename = LocalDateTime.now().toString().replace(":", "-") + "_" + applicant.getId() + "_" + cleaned;
		Path dest = dir.resolve(filename);
		Files.copy(file.getInputStream(), dest);

		// Call external API
		FileSystemResource resource = new FileSystemResource(dest.toFile());
		Map response = webClient.post()
				.uri(apiUrl)
				.header(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_OCTET_STREAM_VALUE)
				.header("apikey", apiKey)
				.body(BodyInserters.fromValue(resource))
				.retrieve()
				.bodyToMono(Map.class)
				.block();

		Profile profile = profileRepository.findByApplicant(applicant)
				.orElseGet(() -> {
					Profile p = new Profile();
					p.setApplicant(applicant);
					return p;
				});
		profile.setResumeFileAddress(dest.toString());

		if (response != null) {
			Object name = response.get("name");
			Object email = response.get("email");
			Object phone = response.get("phone");
			Object education = response.get("education");
			Object experience = response.get("experience");
			Object skills = response.get("skills");

			profile.setName(name != null ? name.toString() : null);
			profile.setEmail(email != null ? email.toString() : null);
			profile.setPhone(phone != null ? phone.toString() : null);
			profile.setEducation(flattenArrayOfObjects(education));
			profile.setExperience(flattenArrayOfObjects(experience));
			profile.setSkills(flattenArrayOfStrings(skills));
		}

		return profileRepository.save(profile);
	}

	private void validateFile(MultipartFile file) {
		if (file == null || file.isEmpty()) {
			throw new IllegalArgumentException("Empty file");
		}
		String name = file.getOriginalFilename();
		if (name == null) {
			throw new IllegalArgumentException("Invalid file name");
		}
		String lower = name.toLowerCase();
		if (!(lower.endsWith(".pdf") || lower.endsWith(".docx"))) {
			throw new IllegalArgumentException("Only PDF or DOCX allowed");
		}
	}

	@SuppressWarnings("unchecked")
	private String flattenArrayOfObjects(Object field) {
		if (field instanceof List<?> list) {
			return list.stream()
					.map(obj -> {
						if (obj instanceof Map<?, ?> m) {
							Object name = m.get("name");
							return name != null ? name.toString() : m.toString();
						}
						return obj.toString();
					})
					.collect(Collectors.joining(", "));
		}
		return field != null ? field.toString() : null;
	}

	@SuppressWarnings("unchecked")
	private String flattenArrayOfStrings(Object field) {
		if (field instanceof List<?> list) {
			return list.stream().map(Object::toString).collect(Collectors.joining(", "));
		}
		return field != null ? field.toString() : null;
	}
}


