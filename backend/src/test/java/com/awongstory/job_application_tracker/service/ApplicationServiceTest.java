package com.awongstory.job_application_tracker.service;

import static com.awongstory.job_application_tracker.TestUtils.FILE_NAME;
import static com.awongstory.job_application_tracker.TestUtils.getApplication;
import static com.awongstory.job_application_tracker.TestUtils.getApplicationDto;
import static com.awongstory.job_application_tracker.TestUtils.getResume;
import static com.awongstory.job_application_tracker.TestUtils.getResumeDto;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import com.awongstory.job_application_tracker.converter.Converter;
import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Application;
import com.awongstory.job_application_tracker.entity.Resume;
import com.awongstory.job_application_tracker.repository.ApplicationRepository;
import java.nio.charset.StandardCharsets;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

@ExtendWith(MockitoExtension.class)
class ApplicationServiceTest {

    @Mock
    private ApplicationRepository applicationRepository;
    @Mock
    private ResumeService resumeService;
    @Mock
    private Converter converter;
    private ApplicationService applicationService;

    @BeforeEach
    void setUp() {
        applicationService = spy(new ApplicationService(applicationRepository, resumeService, converter));
    }

    @Test
    void getAllApplicationsConvertsEveryApplication() {
        Application firstApplication = getApplication();
        firstApplication.setApplicationId(1);
        Application secondApplication = getApplication();
        secondApplication.setApplicationId(2);
        ApplicationDto firstDto = getApplicationDto();
        firstDto.setApplicationId(1);
        ApplicationDto secondDto = getApplicationDto();
        secondDto.setApplicationId(2);
        when(applicationRepository.findAll()).thenReturn(List.of(firstApplication, secondApplication));
        when(converter.toDto(firstApplication)).thenReturn(firstDto);
        when(converter.toDto(secondApplication)).thenReturn(secondDto);

        List<ApplicationDto> result = applicationService.getAllApplications();

        assertEquals(List.of(firstDto, secondDto), result);
        verify(applicationRepository).findAll();
        verify(converter).toDto(firstApplication);
        verify(converter).toDto(secondApplication);
    }

    @Test
    void getApplicationByIdConvertsTheMatchingApplication() {
        int applicationId = 12;
        Application application = getApplication();
        ApplicationDto expectedDto = getApplicationDto();
        when(applicationRepository.findApplicationByApplicationId(applicationId)).thenReturn(application);
        when(converter.toDto(application)).thenReturn(expectedDto);

        ApplicationDto result = applicationService.getApplicationById(applicationId);

        assertSame(expectedDto, result);
        verify(applicationRepository).findApplicationByApplicationId(applicationId);
        verify(converter).toDto(application);
    }

    @Test
    void getApplicationsByStatusReturnsConvertedApplications() {
        int statusId = 3;
        Application application = getApplication();
        ApplicationDto expectedDto = getApplicationDto();
        when(applicationRepository.findApplicationsByStatusId(statusId)).thenReturn(List.of(application));
        when(converter.toDto(application)).thenReturn(expectedDto);

        List<ApplicationDto> result = applicationService.getApplicationsByStatus(statusId);

        assertEquals(List.of(expectedDto), result);
        verify(applicationRepository).findApplicationsByStatusId(statusId);
        verify(converter).toDto(application);
    }

    @Test
    void saveApplicationAttachesUploadedResumeAndReturnsSavedApplicationDto() {
        ResumeDto uploadedResume = getResumeDto();
        Application application = getApplication();
        ApplicationDto applicationDto = getApplicationDto();
        ApplicationDto savedDto = getApplicationDto();
        savedDto.setResume(uploadedResume);
        byte[] pdf = "%PDF-1.7\nresume".getBytes(StandardCharsets.US_ASCII);
        MockMultipartFile upload = new MockMultipartFile(
            FILE_NAME, FILE_NAME, "application/pdf", pdf);

        when(resumeService.resolve(upload)).thenReturn(uploadedResume);
        when(converter.toEntity(applicationDto)).thenReturn(application);
        when(applicationRepository.save(application)).thenReturn(application);
        when(converter.toDto(application)).thenReturn(savedDto);

        ApplicationDto result = applicationService.saveApplication(applicationDto, upload);

        assertSame(uploadedResume, applicationDto.getResume());
        assertSame(uploadedResume, result.getResume());
        assertSame(savedDto, result);
        verify(resumeService).resolve(upload);
        verify(converter).toEntity(applicationDto);
        verify(applicationRepository).save(application);
        verify(converter).toDto(application);
    }

    @Test
    void saveApplicationWithoutUploadedResumePreservesConvertedResume() {
        ApplicationDto applicationDto = getApplicationDto();
        Application application = getApplication();
        Resume convertedResume = getResume();
        application.setResume(convertedResume);
        when(converter.toEntity(applicationDto)).thenReturn(application);
        when(applicationRepository.save(application)).thenReturn(application);
        when(converter.toDto(application)).thenReturn(new ApplicationDto());

        applicationService.saveApplication(applicationDto, null);

        assertSame(convertedResume, application.getResume());
        verifyNoInteractions(resumeService);
        verify(applicationRepository).save(application);
    }

    @Test
    void deleteApplicationDeletesById() {
        int applicationId = 12;

        applicationService.deleteApplication(applicationId);

        verify(applicationRepository).deleteById(applicationId);
    }
}