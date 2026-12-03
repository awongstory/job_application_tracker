package com.awongstory.job_application_tracker.converter;

import com.awongstory.job_application_tracker.dto.ApplicationDto;
import com.awongstory.job_application_tracker.dto.NoteDto;
import com.awongstory.job_application_tracker.dto.ResumeDto;
import com.awongstory.job_application_tracker.entity.Application;
import com.awongstory.job_application_tracker.entity.Note;
import com.awongstory.job_application_tracker.entity.Resume;
import org.springframework.stereotype.Service;

@Service
public class Converter {

    public ApplicationDto toDto(Application application) {
        ApplicationDto dto = new ApplicationDto();
        dto.setApplicationId(application.getApplicationId());
        dto.setDate(application.getDate());
        dto.setCompanyName(application.getCompanyName());
        dto.setMethod(application.getMethod());
        dto.setJobTitle(application.getJobTitle());
        dto.setYearsOfExperience(application.getYearsOfExperience());
        dto.setMinPay(application.getMinPay());
        dto.setMaxPay(application.getMaxPay());
        dto.setStatusId(application.getStatusId());
        dto.setPostingLink(application.getPostingLink());
        dto.setLoginLink(application.getLoginLink());
        dto.setNote(application.getNote() != null ? toDto(application.getNote()) : null);
        dto.setResume(application.getResume() != null ? toDto(application.getResume()) : null);

        return dto;
    }

    public Application toEntity(ApplicationDto dto) {
        Application application = new Application();
        application.setApplicationId(dto.getApplicationId());
        application.setDate(dto.getDate());
        application.setCompanyName(dto.getCompanyName());
        application.setMethod(dto.getMethod());
        application.setJobTitle(dto.getJobTitle());
        application.setYearsOfExperience(dto.getYearsOfExperience());
        application.setMinPay(dto.getMinPay());
        application.setMaxPay(dto.getMaxPay());
        application.setStatusId(dto.getStatusId());
        application.setPostingLink(dto.getPostingLink());
        application.setLoginLink(dto.getLoginLink());
        application.setNote(dto.getNote() != null ? toEntity(dto.getNote()) : null);
        application.setResume(dto.getResume() != null ? toEntity(dto.getResume()) : null);

        return application;
    }

    public Note toEntity(NoteDto dto) {
        Note note = new Note();
        note.setNoteId(dto.getNoteId());
        note.setNoteText(dto.getNoteText());

        return note;
    }

    public NoteDto toDto(Note note) {
        NoteDto dto = new NoteDto();
        dto.setNoteId(note.getNoteId());
        dto.setNoteText(note.getNoteText());

        return dto;
    }

    public Resume toEntity(ResumeDto dto) {
        Resume resume = new Resume();
        resume.setResumeId(dto.getResumeId());
        resume.setLabel(dto.getLabel());
        resume.setFileName(dto.getFileName());
        resume.setStoredPath(dto.getStoredPath());

        return resume;
    }

    public ResumeDto toDto(Resume resumeFile) {
        ResumeDto dto = new ResumeDto();
        dto.setResumeId(resumeFile.getResumeId());
        dto.setLabel(resumeFile.getLabel());
        dto.setFileName(resumeFile.getFileName());
        dto.setStoredPath(resumeFile.getStoredPath());

        return dto;
    }
}
