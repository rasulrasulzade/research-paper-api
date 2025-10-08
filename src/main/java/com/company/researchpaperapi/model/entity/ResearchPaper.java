package com.company.researchpaperapi.model.entity;

import com.company.researchpaperapi.model.enums.Status;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Entity
@Table
public class ResearchPaper {
    @Id
    @GeneratedValue
    private UUID id;
    private String name;
    private String description;
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
    @Column(updatable = false)
    private LocalDate date;
    @Enumerated(EnumType.STRING)
    @Builder.Default
    private Status status = Status.REVIEW;
    @Column(name = "abstract")
    private String abstrct;
}
