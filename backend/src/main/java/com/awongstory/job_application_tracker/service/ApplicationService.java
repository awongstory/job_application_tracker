package com.awongstory.job_application_tracker.service;

import com.awongstory.job_application_tracker.converter.Converter;
import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Application;
import com.awongstory.job_application_tracker.repository.ApplicationRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@Slf4j
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final ResumeService resumeService;
    private final Converter converter;

    public List<ApplicationDto> getAllApplications() {
        log.debug("ApplicationService.getAllApplications()");
        return applicationRepository.findAll()
            .stream()
            .map(converter::toDto)
            .toList();
    }

    public ApplicationDto getApplicationById(int id) {
        log.debug("ApplicationService.getApplicationById()");
        Application application = applicationRepository.findApplicationByApplicationId(id);
        return converter.toDto(application);
    }

    public List<ApplicationDto> getApplicationsByStatus(int statusId) {
        log.debug("ApplicationService.getApplicationsByStatus(statusId)");
        return applicationRepository.findApplicationsByStatusId(statusId)
            .stream()
            .map(converter::toDto)
            .toList();
    }

    public ApplicationDto saveApplication(ApplicationDto applicationDto, MultipartFile resumeFile) {
        log.debug("ApplicationService.saveApplication()");
        if (resumeFile != null) {
            ResumeDto resumeDto = resumeService.resolve(resumeFile);
            applicationDto.setResume(resumeDto);
        }
        Application application = applicationRepository.save(converter.toEntity(applicationDto));
        return converter.toDto(application);
    }

    public void deleteApplication(int applicationId) {
        log.debug("ApplicationService.deleteApplication()");
        applicationRepository.deleteById(applicationId);
    }
}
