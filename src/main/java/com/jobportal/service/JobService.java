package com.jobportal.service;

import java.security.Principal;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.jobportal.dto.JobDto;
import com.jobportal.entity.Candidate;
import com.jobportal.entity.Job;
import com.jobportal.entity.JobApplication;
import com.jobportal.entity.Recruiter;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.CandidateRepo;
import com.jobportal.repository.JobApplicationRepo;
import com.jobportal.repository.JobRepo;
import com.jobportal.repository.RecruiterRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobService {
	private final JobRepo jobRepo;
	private final RecruiterRepo recruiterRepo;
	 private final CandidateRepo candidateRepo;
	    private final JobApplicationRepo applicationRepo;

	public Job createJob(JobDto req, Principal principal) {
		Recruiter r = recruiterRepo.findByEmail(principal.getName())
				.orElseThrow(() -> new ResourceNotFoundException("Recruiter not found : " + principal.getName()));
		Job j = new Job();
		j.setExperienceRequired(req.experienceRequired());
		j.setDescription(req.description());
		j.setLocation(req.location());
		j.setRequiredSkills(req.requiredSkills());
		j.setTitle(req.title());
		j.setPostedBy(r);
		return jobRepo.save(j);
	}

	public Page<Job> getAllJobs(int page, int size) {
		return jobRepo.findAll(PageRequest.of(page, size));
	}

	public List<Job> searchJobs(String skill, String location) {
		return jobRepo.findByRequiredSkillsContainingAndLocationContaining(skill, location);
	}

	public JobApplication applyJob(String jobId, Authentication auth) {
		Job job = jobRepo.findById(jobId).orElseThrow();
        Candidate candidate = candidateRepo.findByEmail(auth.getName())
                .orElseThrow();
        JobApplication app = new JobApplication();
        app.setJob(job);
        app.setCandidate(candidate);
		return applicationRepo.save(app);
	}

}
