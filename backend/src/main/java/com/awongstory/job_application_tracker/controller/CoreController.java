package com.awongstory.job_application_tracker.controller;

import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.service.ApplicationService;
import com.awongstory.job_application_tracker.service.ResumeService;
import java.nio.charset.StandardCharsets;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/api/applications")
@CrossOrigin
public class CoreController {

    private final ApplicationService applicationService;
    private final ResumeService resumeService;

    @GetMapping("")
    public ResponseEntity<List<ApplicationDto>> getAllApplications() {
        log.debug("Controller.getAllApplications()");
        return ResponseEntity.ok(applicationService.getAllApplications());
    }

    @GetMapping("/{applicationId}")
    public ResponseEntity<ApplicationDto> getApplicationById(@PathVariable int applicationId) {
        log.debug("Controller.getApplicationById()");
        return ResponseEntity.ok(applicationService.getApplicationById(applicationId));
    }

    @GetMapping("/status/{statusId}")
    public ResponseEntity<List<ApplicationDto>> getApplicationsByStatus(
        @PathVariable("statusId") int statusId) {
        log.debug("Controller.getApplicationsByStatus()");
        return ResponseEntity.ok(applicationService.getApplicationsByStatus(statusId));
    }

    @PostMapping("")
    public ResponseEntity<ApplicationDto> saveApplication(
        @RequestPart("applicationDto") ApplicationDto applicationDto,
        @RequestPart(value = "resumeFile", required = false) MultipartFile resumeFile) {
        log.debug("Controller.saveApplication()");
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(applicationService.saveApplication(applicationDto, resumeFile));
    }

    @DeleteMapping("")
    public ResponseEntity<Void> deleteApplication(@RequestParam int applicationId) {
        log.debug("Controller.deleteApplication()");
        applicationService.deleteApplication(applicationId);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/resumes/{id}/file")
    public ResponseEntity<Resource> getResume(@PathVariable("id") int resumeId) {
        log.debug("Controller.getResume()");
        ResumeDto resumeDto = resumeService.getById(resumeId);
        return ResponseEntity.ok()
            .contentType(MediaType.APPLICATION_PDF)
            .header(HttpHeaders.CONTENT_DISPOSITION,
                ContentDisposition.inline()
                    .filename(resumeDto.getFileName(), StandardCharsets.UTF_8).build().toString())
            .body(resumeService.getResume(resumeId));
    }
}
