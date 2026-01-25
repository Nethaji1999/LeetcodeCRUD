package com.example.LeetcodeCRUD.dto;

import jakarta.validation.*;
import jakarta.validation.constraints.*;
import java.time.LocalDate;
import java.util.List;

public class LeetCodeProblemRequestDTO {

    @NotBlank(message = "Titile should not be blank")
    private String title;

    @NotNull(message = "Difficulty is required")
    @Pattern(
            regexp = "EASY|MEDIUM|HARD",
            message = "Difficulty must be EASY, MEDIUM, or HARD"
    )

    private String difficulty;

    @Size(max = 50, message = "Topic tag max 50 characters")
    private String topicTag;

    @PastOrPresent(message = "Solved date cannot be in future")
    private LocalDate solvedDate;

    @Size(max = 1000, message = "Notes max 1000 characters")
    private String notes;

    @Valid //nested objects validated via @valid
    private ProblemDetailDTO problemDetail;

    @Valid // nested objects valid via @valid
    @NotEmpty(message = "At least one hint is required")
    private List<ProblemHintDTO> hints;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getTopicTag() {
        return topicTag;
    }

    public void setTopicTag(String topicTag) {
        this.topicTag = topicTag;
    }

    public LocalDate getSolvedDate() {
        return solvedDate;
    }

    public void setSolvedDate(LocalDate solvedDate) {
        this.solvedDate = solvedDate;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public ProblemDetailDTO getProblemDetail() {
        return problemDetail;
    }

    public void setProblemDetail(ProblemDetailDTO problemDetail) {
        this.problemDetail = problemDetail;
    }

    public List<ProblemHintDTO> getHints() {
        return hints;
    }

    public void setHints(List<ProblemHintDTO> hints) {
        this.hints = hints;
    }
}
