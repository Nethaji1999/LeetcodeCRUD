package com.example.LeetcodeCRUD.entity;

import com.example.LeetcodeCRUD.dto.LeetCodeProblemRequestDTO;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "problem_hint")
public class ProblemHint {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String hintText;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "problem_id", nullable = false)
    @JsonIgnore
    private LeetCodeProblem problem;


    public String getHintText() {

        return hintText;
    }

    public void setHintText(String hintText) {

        this.hintText = hintText;
    }

    public LeetCodeProblem getProblem() {

        return problem;
    }

    public void setProblem(LeetCodeProblem problem) {

        this.problem = problem;
    }
}
