package com.jobportal.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jobportal.dto.JobDto;
import com.jobportal.entity.Job;
import com.jobportal.repository.JobRepo;
import com.jobportal.service.JobService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
public class JobController {

	private final JobService jobService;
	private final JobRepo jobRepo;

	@PostMapping
	public ResponseEntity<Job> createJob(@Valid @RequestBody JobDto req, Principal principal) {
		return ResponseEntity.status(HttpStatus.CREATED).body(jobService.createJob(req, principal));
	}

	@GetMapping
	public ResponseEntity<Page<Job>> getAllJobs(@RequestParam(name = "page", defaultValue = "0") int page,
			@RequestParam(name = "size", defaultValue = "10") int size) {
		return ResponseEntity.ok(jobService.getAllJobs(page, size));
	}

	@GetMapping("/search")
	public ResponseEntity<List<Job>> searchJobs(@RequestParam("skill") String skill,
			@RequestParam("location") String location) {
		return ResponseEntity.ok(jobService.searchJobs(skill, location));
	}

	@GetMapping("/mine")
	public List<Job> recruiterJobs(Authentication auth) {
		String email = auth.getName();
		return jobRepo.findAll().stream().filter(j -> j.getPostedBy().getEmail().equals(email)).toList();
	}

	@GetMapping("/{jobId}")
	public Optional<Job> getApplicants(@PathVariable("jobId") String jobId) {
		return jobRepo.findById(jobId);
	}

}
