package com.awongstory.job_application_tracker.converter;

import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.NoteDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Application;
import com.awongstory.job_application_tracker.entity.Note;
import com.awongstory.job_application_tracker.entity.Resume;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static com.awongstory.job_application_tracker.TestUtils.getApplication;
import static com.awongstory.job_application_tracker.TestUtils.getApplicationDto;
import static com.awongstory.job_application_tracker.TestUtils.getNote;
import static com.awongstory.job_application_tracker.TestUtils.getNoteDto;
import static com.awongstory.job_application_tracker.TestUtils.getResume;
import static com.awongstory.job_application_tracker.TestUtils.getResumeDto;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.spy;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;

class ConverterTest {

    private Converter converter;

    @BeforeEach
    void setUp() {
        converter = spy(new Converter());
    }

    @AfterEach
    void tearDown() {
        verifyNoMoreInteractions(converter);
    }

    @Test
    void testApplicationToDto_Success() {
        ApplicationDto expected = getApplicationDto();

        ApplicationDto applicationDto = converter.toDto(getApplication());

        assertAll(
            () -> assertEquals(expected.getApplicationId(), applicationDto.getApplicationId()),
            () -> assertEquals(expected.getDate(), applicationDto.getDate()),
            () -> assertEquals(expected.getCompanyName(), applicationDto.getCompanyName()),
            () -> assertEquals(expected.getMethod(), applicationDto.getMethod()),
            () -> assertEquals(expected.getJobTitle(), applicationDto.getJobTitle()),
            () -> assertEquals(expected.getYearsOfExperience(), applicationDto.getYearsOfExperience()),
            () -> assertEquals(expected.getStatusId(), applicationDto.getStatusId()),
            () -> assertEquals(expected.getPostingLink(), applicationDto.getPostingLink()),
            () -> assertEquals(expected.getLoginLink(), applicationDto.getLoginLink()),
            () -> assertEquals(expected.getNote(), applicationDto.getNote()),
            () -> assertEquals(expected.getResume(), applicationDto.getResume())
        );
        verify(converter).toDto(any(Application.class));
    }

    @Test
    void testDtoToApplication_Success() {
        Application expected = getApplication();

        Application application = converter.toEntity(getApplicationDto());

        assertAll(
            () -> assertEquals(expected.getApplicationId(), application.getApplicationId()),
            () -> assertEquals(expected.getDate(), application.getDate()),
            () -> assertEquals(expected.getCompanyName(), application.getCompanyName()),
            () -> assertEquals(expected.getMethod(), application.getMethod()),
            () -> assertEquals(expected.getJobTitle(), application.getJobTitle()),
            () -> assertEquals(expected.getYearsOfExperience(), application.getYearsOfExperience()),
            () -> assertEquals(expected.getStatusId(), application.getStatusId()),
            () -> assertEquals(expected.getPostingLink(), application.getPostingLink()),
            () -> assertEquals(expected.getLoginLink(), application.getLoginLink()),
            () -> assertEquals(expected.getNote(), application.getNote()),
            () -> assertEquals(expected.getResume(), application.getResume())
        );
        verify(converter).toEntity(getApplicationDto());
    }

    @Test
    void testNoteToDto_Success() {
        NoteDto expected = getNoteDto();

        NoteDto noteDto = converter.toDto(getNote());

        assertAll(
            () -> assertEquals(expected.getNoteId(), noteDto.getNoteId()),
            () -> assertEquals(expected.getNoteText(), noteDto.getNoteText())
        );
        verify(converter).toDto(getNote());
    }

    @Test
    void testDtoToNote_Success() {
        Note expected = getNote();

        Note note = converter.toEntity(getNoteDto());

        assertAll(
            () -> assertEquals(expected.getNoteId(), note.getNoteId()),
            () -> assertEquals(expected.getNoteText(), note.getNoteText())
        );
        verify(converter).toEntity(getNoteDto());
    }

    @Test
    void testResumeFileToDto_Success() {
        ResumeDto expected = getResumeDto();

        ResumeDto resumeDto = converter.toDto(getResume());

        assertAll(
            () -> assertEquals(expected.getResumeId(), resumeDto.getResumeId()),
            () -> assertEquals(expected.getLabel(), resumeDto.getLabel()),
            () -> assertEquals(expected.getFileName(), resumeDto.getFileName()),
            () -> assertEquals(expected.getStoredPath(), resumeDto.getStoredPath())
        );
        verify(converter).toDto(getResume());
    }

    @Test
    void testDtoToResume_Success() {
        Resume expected = getResume();

        Resume resumeFile = converter.toEntity(getResumeDto());

        assertAll(
            () -> assertEquals(expected.getResumeId(), resumeFile.getResumeId()),
            () -> assertEquals(expected.getLabel(), resumeFile.getLabel()),
            () -> assertEquals(expected.getFileName(), resumeFile.getFileName()),
            () -> assertEquals(expected.getStoredPath(), resumeFile.getStoredPath())
        );
        verify(converter).toEntity(getResumeDto());
    }
}