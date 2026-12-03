package com.awongstory.job_application_tracker.service;

import com.awongstory.job_application_tracker.config.Config;
import com.awongstory.job_application_tracker.converter.Converter;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Resume;
import com.awongstory.job_application_tracker.repository.ResumeRepository;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.server.ResponseStatusException;

@Service
@Slf4j
@RequiredArgsConstructor
public class ResumeService {

    private final Config config;
    private final Converter converter;
    private final ResumeRepository resumeRepository;

    public ResumeDto resolve(MultipartFile file) {
        return file == null || file.isEmpty() ? null : store(file);
    }

    public Resource getResume(int resumeId) {
        ResumeDto resumeDto = getById(resumeId);
        Path storageLocation = getStorageLocation();
        Path filePath = storageLocation.resolve(resumeDto.getStoredPath()).normalize();
        if (!filePath.startsWith(storageLocation) || !Files.isRegularFile(filePath)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume file is missing");
        }

        try {
            return new UrlResource(filePath.toUri());
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume file is missing", exception);
        }
    }

    public ResumeDto getById(int id) {
        Resume resume = resumeRepository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Resume not found"));
        return converter.toDto(resume);
    }

    private ResumeDto store(MultipartFile file) {
        String fileName = getSafeFileName(file.getOriginalFilename());
        try (InputStream input = file.getInputStream()) {
            if (!new String(input.readNBytes(5), StandardCharsets.US_ASCII).equals("%PDF-")) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Resume must be a PDF");
            }
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Could not read resume", exception);
        }

        Path destination = getStorageLocation().resolve(UUID.randomUUID() + ".pdf");
        try (InputStream input = file.getInputStream()) {
            Files.copy(input, destination);
            Resume resume = new Resume();
            resume.setFileName(fileName);
            resume.setLabel(fileName);
            resume.setStoredPath(destination.getFileName().toString());

            return saveResume(resume, destination);
        } catch (IOException exception) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Could not store resume", exception);
        }
    }

    private ResumeDto saveResume(Resume resume, Path destination) {
        try {
            Resume savedResume = resumeRepository.save(resume);
            return converter.toDto(savedResume);
        } catch (Exception e) {
            try {
                Files.deleteIfExists(destination);
            } catch (IOException deleteException) {
                e.addSuppressed(deleteException);
            }
            log.debug("Exception: {}", e.getMessage());
            throw e;
        }
    }

    private @NonNull Path getStorageLocation() {
        return Path.of(config.getStorageLocation()).toAbsolutePath().normalize();
    }

    private String getSafeFileName(String originalFileName) {
        String normalizedFileName = originalFileName == null ? "" : originalFileName.replace('\\', '/');
        String fileName = normalizedFileName.substring(normalizedFileName.lastIndexOf('/') + 1).trim();
        return fileName.isEmpty() ? "resume.pdf" : fileName;
    }
}
