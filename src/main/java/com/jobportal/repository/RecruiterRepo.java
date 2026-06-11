package com.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entity.Recruiter;

public interface RecruiterRepo extends JpaRepository<Recruiter, String> {

	boolean existsByEmail(String email);

	Optional<Recruiter> findByEmail(String email);

}
