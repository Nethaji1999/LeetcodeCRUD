package com.example.LeetcodeCRUD.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class ProblemDetailDTO {

    @NotBlank(message = "Approach must not be empty")
    private String approach;

    @NotBlank(message = "Time complexity is required")

    private String timeComplexity;

    @NotBlank(message = "Space complexity is required")

    private String spaceComplexity;

    public String getApproach() {
        return approach;
    }

    public void setApproach(String approach) {
        this.approach = approach;
    }

    public String getTimeComplexity() {
        return timeComplexity;
    }

    public void setTimeComplexity(String timeComplexity) {
        this.timeComplexity = timeComplexity;
    }

    public String getSpaceComplexity() {
        return spaceComplexity;
    }

    public void setSpaceComplexity(String spaceComplexity) {
        this.spaceComplexity = spaceComplexity;
    }
}
