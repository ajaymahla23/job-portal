package com.jobportal.entity;

import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Entity
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String title;
    private String description;
    private String requiredSkills;
    private int experienceRequired;
    private String location;
    
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdBy;
    @UpdateTimestamp
    private LocalDateTime updateBy;

    @ManyToOne
    private Recruiter postedBy;
}
