package com.example.LeetcodeCRUD.dto;

import com.example.LeetcodeCRUD.entity.LeetCodeProblem;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class ProblemHintDTO {


    @JsonProperty("hint")
    @NotBlank(message = "Hint text must not be empty")
    @Size(max = 255, message = "Hint must be under 255 characters")
    private String hintText;

    public String getHintText() {

        return hintText;
    }

    public void setHintText(String hintText) {

        this.hintText = hintText;
    }

}
