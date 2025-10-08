package com.company.researchpaperapi.model.dto;

import com.company.researchpaperapi.model.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.time.LocalDate;
import java.util.UUID;

public record ResearchPaperDTO(UUID id,
                               String name,
                               String description,
                               Status status,
                               @JsonProperty("abstract") String abstrct,
                               @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                               LocalDate date) {
}
