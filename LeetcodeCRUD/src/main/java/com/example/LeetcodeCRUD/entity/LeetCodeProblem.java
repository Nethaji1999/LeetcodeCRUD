package com.example.LeetcodeCRUD.entity;
import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "leetcode_problem")
public class LeetCodeProblem {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Difficulty difficulty;

    private String topicTag;

    private LocalDate solvedDate;

    @Column(length = 1000)
    private String notes;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "detail_id")
    private ProblemDetail problemDetail;

    @OneToMany(mappedBy = "problem",cascade = CascadeType.ALL,orphanRemoval = true)
    private List<ProblemHint> hints = new ArrayList<>();

    public void addHint(ProblemHint hint) {
        hints.add(hint);
        hint.setProblem(this);
    }

    public List<ProblemHint> getHints(){
        return hints;
    }

    public void removeHint(ProblemHint hint) {
        hints.remove(hint);
        hint.setProblem(null);
    }


    public enum Difficulty {
        EASY, MEDIUM, HARD
    }

    // Getters & Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public ProblemDetail getProblemDetail() {
        return problemDetail;
    }

    public void setProblemDetail(ProblemDetail problemDetail) {
        this.problemDetail = problemDetail;
    }


    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Difficulty getDifficulty() {
        return this.difficulty;
    }

    public void setDifficulty(Difficulty difficulty) {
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

}
