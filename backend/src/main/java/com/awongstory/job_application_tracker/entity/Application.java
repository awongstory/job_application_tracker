package com.awongstory.job_application_tracker.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

@Data
@Entity
@Table(name = "Application")
public class Application {

    @Id
    @Column(name = "ApplicationId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int applicationId;

    @Column(name = "Date")
    private LocalDate date;

    @Column(name = "CompanyName")
    private String companyName;

    @Column(name = "Method")
    private String method;

    @Column(name = "JobTitle")
    private String jobTitle;

    @Column(name = "YearsOfExperience")
    private Integer yearsOfExperience;

    @Column(name = "minPay")
    private Float minPay;

    @Column(name = "maxPay")
    private Float maxPay;

    @Column(name = "StatusId")
    private int statusId;

    @Column(name = "PostingLink")
    private String postingLink;

    @Column(name = "LoginLink")
    private String loginLink;

    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "NoteId", nullable = true)
    private Note note;

    @OneToOne(fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "ResumeId", nullable = true)
    private Resume resume;

    @CreationTimestamp
    @Column(name = "DateCreated", nullable = false, updatable = false)
    private LocalDateTime dateCreated;

    @UpdateTimestamp
    @Column(name = "LastUpdated")
    private LocalDateTime lastUpdated;
}
