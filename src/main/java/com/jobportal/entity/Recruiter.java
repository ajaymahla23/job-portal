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
public class Recruiter {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String name;
    private String company;
    @Column(length=20,unique=true,nullable = false)
    private String email;
    private String password;
    
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdBy;
    @UpdateTimestamp
    private LocalDateTime updateBy;

    private String role = "ROLE_RECRUITER";
}
