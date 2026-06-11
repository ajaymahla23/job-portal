package com.jobportal.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.dto.CandidateReq;
import com.jobportal.entity.Candidate;
import com.jobportal.service.CandidateService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/candidates/profile")
@RequiredArgsConstructor
public class CandidateController {
	private final CandidateService candidateService;

	@GetMapping("/{candidateId}")
	public ResponseEntity<Candidate> getCandidate(@PathVariable("candidateId") String candidateId) {
		return ResponseEntity.ok(candidateService.getCandidate(candidateId));
	}

	@PutMapping("/{candidateId}")
	public ResponseEntity<Candidate> updateCandidate(@Valid @RequestBody CandidateReq r,
			@PathVariable("candidateId") String candidateId) {
		return ResponseEntity.ok(candidateService.updateCandidate(r, candidateId));
	}

}
