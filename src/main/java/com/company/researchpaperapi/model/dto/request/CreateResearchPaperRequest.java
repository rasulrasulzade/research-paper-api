package com.company.researchpaperapi.model.dto.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;

public record CreateResearchPaperRequest(@NotBlank String name,
                                         String description,
                                         @JsonProperty("abstract") String abstrct) {
}
