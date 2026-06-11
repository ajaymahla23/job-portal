package com.jobportal.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.jobportal.entity.Candidate;

public interface CandidateRepo extends JpaRepository<Candidate, String> {

	boolean existsByEmail(String email);

	Optional<Candidate> findByEmail(String email);

}
