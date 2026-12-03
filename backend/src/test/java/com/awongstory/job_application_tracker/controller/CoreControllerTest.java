package com.awongstory.job_application_tracker.controller;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.service.ApplicationService;
import com.awongstory.job_application_tracker.service.ResumeService;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.http.ResponseEntity;
import org.springframework.core.io.Resource;

class CoreControllerTest {

    private ApplicationService applicationService;
    private ResumeService resumeService;
    private CoreController controller;

    @Test
    void saveApplicationDelegatesUploadedResumeToApplicationService() {
        ApplicationDto applicationDto = new ApplicationDto();
        ApplicationDto savedApplication = new ApplicationDto();
        MockMultipartFile resumeFile = new MockMultipartFile(
            "resumeFile", "resume.pdf", MediaType.APPLICATION_PDF_VALUE,
            "%PDF-1.7".getBytes(StandardCharsets.US_ASCII));
        when(applicationService.saveApplication(applicationDto, resumeFile)).thenReturn(savedApplication);

        ResponseEntity<ApplicationDto> response = controller.saveApplication(applicationDto, resumeFile);

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertSame(savedApplication, response.getBody());
        verify(applicationService).saveApplication(applicationDto, resumeFile);
        verifyNoInteractions(resumeService);
    }

    @Test
    void getResumeReturnsInlinePdf() throws IOException {
        byte[] pdf = "%PDF-1.7\nresume".getBytes(StandardCharsets.US_ASCII);
        ResumeDto resumeDto = new ResumeDto();
        resumeDto.setResumeId(3);
        resumeDto.setFileName("resume.pdf");
        Resource resource = new ByteArrayResource(pdf);
        when(resumeService.getById(3)).thenReturn(resumeDto);
        when(resumeService.getResume(3)).thenReturn(resource);

        ResponseEntity<Resource> response = controller.getResume(3);

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(MediaType.APPLICATION_PDF, response.getHeaders().getContentType());
        assertEquals("inline", response.getHeaders().getFirst(HttpHeaders.CONTENT_DISPOSITION).split(";")[0]);
        try (var input = response.getBody().getInputStream()) {
            assertArrayEquals(pdf, input.readAllBytes());
        }
    }

    @BeforeEach
    void setUp() {
        applicationService = mock(ApplicationService.class);
        resumeService = mock(ResumeService.class);
        controller = new CoreController(applicationService, resumeService);
    }
}