package com.jobportal.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import com.jobportal.dto.CandidateReq;
import com.jobportal.dto.RecruiterReq;
import com.jobportal.entity.Candidate;
import com.jobportal.entity.Recruiter;
import com.jobportal.repository.CandidateRepo;
import com.jobportal.repository.RecruiterRepo;
import com.jobportal.service.CandidateService;
import com.jobportal.util.JwtUtil;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

	private final CandidateService candidateService;
	private final CandidateRepo candidateRepo;
	private final RecruiterRepo recruiterRepo;
	private final JwtUtil jwtUtil;
	private final PasswordEncoder passwordEncoder;

	@PostMapping("/register/candidate")
	public ResponseEntity<Candidate> registerCandidate(@Valid @RequestBody CandidateReq r) {
		return ResponseEntity.status(HttpStatus.CREATED).body(candidateService.registerCandidate(r));
	}

	@PostMapping("/register/recruiter")
	public ResponseEntity<Recruiter> registerRecruiter(@Valid @RequestBody RecruiterReq r) {
		return ResponseEntity.status(HttpStatus.CREATED).body(candidateService.registerRecruiter(r));
	}

	@PostMapping("/login")
	public String login(@RequestBody Map<String, String> req) {
		String email = req.get("email");
		String password = req.get("password");
		Optional<Candidate> c = candidateRepo.findByEmail(email);
		if (c.isPresent() && passwordEncoder.matches(password, c.get().getPassword())) {
			return jwtUtil.generateToken(email, "ROLE_CANDIDATE");
		}
		Optional<Recruiter> r = recruiterRepo.findByEmail(email);
		if (r.isPresent() && passwordEncoder.matches(password, r.get().getPassword())) {
			return jwtUtil.generateToken(email, "ROLE_RECRUITER");
		}
		throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid Credentials");
	}

}
