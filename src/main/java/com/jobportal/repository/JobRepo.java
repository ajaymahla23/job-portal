package com.jobportal.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entity.Job;
import com.jobportal.entity.Recruiter;

public interface JobRepo extends JpaRepository<Job, String>{

	 Page<Job> findAllByPostedBy(PageRequest pageRequest, Recruiter postedBy);

	List<Job> findByRequiredSkillsContainingAndLocationContaining(String skill, String location);

}
