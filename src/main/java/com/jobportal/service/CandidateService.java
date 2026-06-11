package com.jobportal.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.jobportal.dto.CandidateReq;
import com.jobportal.dto.RecruiterReq;
import com.jobportal.entity.Candidate;
import com.jobportal.entity.Recruiter;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.CandidateRepo;
import com.jobportal.repository.RecruiterRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CandidateService {
	private final CandidateRepo candidateRepo;
	private final RecruiterRepo recruiterRepo;
	private final PasswordEncoder passwordEncoder;

	public Candidate registerCandidate(CandidateReq r) {
		boolean existEmail = candidateRepo.existsByEmail(r.email());
		if (existEmail) {
			throw new ResourceNotFoundException("Email already exist : " + r.email());
		}
		Candidate c = new Candidate();
		c.setEmail(r.email());
		c.setExperience(r.experience());
		c.setLocation(r.location());
		c.setName(r.name());
		c.setPassword(passwordEncoder.encode(r.password()));
		c.setSkills(r.skills());
		return candidateRepo.save(c);
	}

	public Recruiter registerRecruiter(RecruiterReq r) {
		if (recruiterRepo.existsByEmail(r.email())) {
	        throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Email already exists: " + r.email());
	    }
		Recruiter re = new Recruiter();
		re.setEmail(r.email());
		re.setCompany(r.company());
		re.setName(r.name());
		re.setPassword(passwordEncoder.encode(r.password()));
		return recruiterRepo.save(re);
	}

	public Candidate getCandidate(String candidateId) {
		return candidateRepo.findById(candidateId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found : " + candidateId));
	}

	public Candidate updateCandidate(CandidateReq r, String candidateId) {
		Candidate c = candidateRepo.findById(candidateId)
				.orElseThrow(() -> new ResourceNotFoundException("User not found : " + candidateId));
		c.setEmail(r.email());
		c.setExperience(r.experience());
		c.setLocation(r.location());
		c.setName(r.name());
		c.setPassword(passwordEncoder.encode(r.password()));
		c.setSkills(r.skills());
		return candidateRepo.save(c);
	}

}
