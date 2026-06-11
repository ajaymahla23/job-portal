package com.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entity.JobApplication;

public interface JobApplicationRepo extends JpaRepository<JobApplication, String> {

}
