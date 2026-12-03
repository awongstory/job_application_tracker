package com.awongstory.job_application_tracker.dto;

import java.time.LocalDate;
import lombok.Data;

@Data
public class ApplicationDto {

    private int applicationId;
    private LocalDate date;
    private String companyName;
    private String method;
    private String jobTitle;
    private Integer yearsOfExperience;
    private Float minPay;
    private Float maxPay;
    private int statusId;
    private String postingLink;
    private String loginLink;
    private NoteDto note;
    private ResumeDto resume;
}
