package com.jobportal.controller;

import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.entity.JobApplication;
import com.jobportal.repository.JobApplicationRepo;
import com.jobportal.service.JobService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class JobApplicationController {

	private final JobApplicationRepo applicationRepo;
	private final JobService jobService;

	@PostMapping("/{jobId}/apply")
	public ResponseEntity<JobApplication> applyJob(@PathVariable("jobId") String jobId, Authentication auth) {
		return ResponseEntity.status(HttpStatus.CREATED).body(jobService.applyJob(jobId, auth));
	}

	@GetMapping("/{jobId}")
	public Optional<JobApplication> getApplicants(@PathVariable("jobId") String jobId) {
		return applicationRepo.findById(jobId);
	}
}
