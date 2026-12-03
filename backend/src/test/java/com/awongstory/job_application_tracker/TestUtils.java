package com.awongstory.job_application_tracker;

import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.NoteDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Application;
import com.awongstory.job_application_tracker.entity.Note;
import com.awongstory.job_application_tracker.entity.Resume;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockMultipartFile;

public class TestUtils {

    public static final int APP_ID = 1;
    public static final int NOTE_ID = 2;
    public static final LocalDate APP_DATE = LocalDate.of(2026, 1, 1);
    public static final String COMPANY_NAME = "companyName";
    public static final String METHOD = "direct";
    public static final String JOB_TITLE = "jobTitle";
    public static final int YEARS_OF_EXPERIENCE = 2;
    public static final int STATUS_ID = 1;
    public static final String POSTING_LINK = "postingLink";
    public static final String LOGIN_LINK = "loginLink";
    public static final String NOTE_TEXT = "noteText";
    public static final String FILE_NAME = "fileName";
    public static final String STORED_PATH = "fileName.pdf";

    private TestUtils() {}

    public static Application getApplication() {
        Application entity = new Application();
        entity.setApplicationId(APP_ID);
        entity.setCompanyName(COMPANY_NAME);
        entity.setDate(APP_DATE);
        entity.setMethod(METHOD);
        entity.setJobTitle(JOB_TITLE);
        entity.setYearsOfExperience(YEARS_OF_EXPERIENCE);
        entity.setStatusId(STATUS_ID);
        entity.setPostingLink(POSTING_LINK);
        entity.setLoginLink(LOGIN_LINK);
        return entity;
    }

    public static ApplicationDto getApplicationDto() {
        ApplicationDto dto = new ApplicationDto();
        dto.setApplicationId(APP_ID);
        dto.setCompanyName(COMPANY_NAME);
        dto.setDate(APP_DATE);
        dto.setMethod(METHOD);
        dto.setJobTitle(JOB_TITLE);
        dto.setYearsOfExperience(YEARS_OF_EXPERIENCE);
        dto.setStatusId(STATUS_ID);
        dto.setPostingLink(POSTING_LINK);
        dto.setLoginLink(LOGIN_LINK);
        return dto;
    }

    public static Note getNote() {
        Note entity = new Note();
        entity.setNoteId(NOTE_ID);
        entity.setNoteText(NOTE_TEXT);
        return entity;
    }

    public static NoteDto getNoteDto() {
        NoteDto dto = new NoteDto();
        dto.setNoteId(NOTE_ID);
        dto.setNoteText(NOTE_TEXT);
        return dto;
    }

    public static Resume getResume() {
        Resume entity = new Resume();
        entity.setLabel(FILE_NAME);
        entity.setFileName(FILE_NAME);
        entity.setStoredPath(STORED_PATH);
        return entity;
    }

    public static ResumeDto getResumeDto() {
        ResumeDto dto = new ResumeDto();
        dto.setLabel(FILE_NAME);
        dto.setFileName(FILE_NAME);
        dto.setStoredPath(STORED_PATH);
        return dto;
    }

    public static MockMultipartFile getPdfFile() {
        byte[] pdf = "%PDF-1.7\nresume".getBytes(StandardCharsets.US_ASCII);
        return new MockMultipartFile(
            FILE_NAME, "resume.pdf", MediaType.APPLICATION_PDF_VALUE,
            pdf);
    }

    public static MockMultipartFile getNonPdfFile() {
        return new MockMultipartFile(
            FILE_NAME, "resume.pdf", "application/pdf",
            "not a PDF".getBytes(StandardCharsets.US_ASCII));
    }
}
