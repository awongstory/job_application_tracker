package com.awongstory.job_application_tracker.service;

import static com.awongstory.job_application_tracker.TestUtils.FILE_NAME;
import static com.awongstory.job_application_tracker.TestUtils.getNonPdfFile;
import static com.awongstory.job_application_tracker.TestUtils.getResume;
import static com.awongstory.job_application_tracker.TestUtils.getResumeDto;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

import com.awongstory.job_application_tracker.config.Config;
import com.awongstory.job_application_tracker.converter.Converter;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Resume;
import com.awongstory.job_application_tracker.repository.ResumeRepository;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.io.TempDir;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.server.ResponseStatusException;

@ExtendWith(MockitoExtension.class)
class ResumeServiceTest {

    @TempDir
    Path storageLocation;

    @Mock
    private Config config;
    @Mock
    private ResumeRepository resumeRepository;
    @Mock
    private Converter converter;
    private ResumeService resumeService;

    @BeforeEach
    void setUp() {
        resumeService = spy(new ResumeService(config, converter, resumeRepository));
    }

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(resumeService);
    }

    @Test
    void resolveRejectsNonPdfUpload() {
        MockMultipartFile upload = getNonPdfFile();

        assertThrows(ResponseStatusException.class, () -> resumeService.resolve(upload));
        verify(resumeService).resolve(upload);
        verifyNoInteractions(resumeRepository);
    }

    @Test
    void getResumeReturnsStoredFile() throws IOException {
        byte[] pdf = "%PDF-1.7\nresume".getBytes(StandardCharsets.US_ASCII);
        Files.write(storageLocation.resolve("fileName.pdf"), pdf);

        Resume resume = getResume();
        resume.setResumeId(3);
        ResumeDto resumeDto = getResumeDto();
        resumeDto.setResumeId(3);
        resumeDto.setStoredPath("fileName.pdf");

        when(resumeRepository.findById(3)).thenReturn(Optional.of(resume));
        when(converter.toDto(any(Resume.class))).thenReturn(resumeDto);
        when(config.getStorageLocation()).thenReturn(String.valueOf(storageLocation));

        try (var input = resumeService.getResume(3).getInputStream()) {
            assertArrayEquals(pdf, input.readAllBytes());
        }
        verify(resumeRepository).findById(3);
        verify(converter).toDto(any(Resume.class));
        verify(config).getStorageLocation();
        verify(resumeService).getById(3);
        verify(resumeService).getResume(3);
    }

    @Test
    void resolveStoresPdfAndPersistsSafeFileName() throws IOException {
        ResumeDto resumeDto = getResumeDto();

        byte[] pdf = "%PDF-1.7\nresume".getBytes(StandardCharsets.US_ASCII);
        MockMultipartFile upload = new MockMultipartFile(
            FILE_NAME, FILE_NAME, "application/pdf", pdf);

        when(resumeRepository.save(any(Resume.class)))
            .thenAnswer(invocation -> invocation.getArgument(0));
        when(converter.toDto(any(Resume.class))).thenAnswer(invocation -> {
            Resume savedResume = invocation.getArgument(0);
            resumeDto.setStoredPath(savedResume.getStoredPath());
            return resumeDto;
        });
        when(config.getStorageLocation()).thenReturn(String.valueOf(storageLocation));

        ResumeDto result = resumeService.resolve(upload);

        assertEquals("fileName", result.getFileName());
        assertArrayEquals(pdf, Files.readAllBytes(storageLocation.resolve(result.getStoredPath())));
        verify(resumeService).resolve(upload);
        verify(resumeRepository).save(any(Resume.class));
        verify(converter).toDto(any(Resume.class));
    }
}