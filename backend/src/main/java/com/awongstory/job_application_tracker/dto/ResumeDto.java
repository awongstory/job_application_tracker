package com.awongstory.job_application_tracker.dto;

import lombok.Data;

@Data
public class ResumeDto {

    private int resumeId;
    private String label;
    private String fileName;
    private String storedPath;

}