package com.jobportal.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class Candidate {
	
	@Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

	@Column(length=50,nullable = false)
    private String name;
    @Column(length=20,unique=true,nullable = false)
    private String email;
    private String password;
    private int experience;
    private String skills;
    private String location;
    
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdBy;
    @UpdateTimestamp
    private LocalDateTime updateBy;

    private String role = "ROLE_CANDIDATE";

}
