package com.company.researchpaperapi.controller;

import com.company.researchpaperapi.model.dto.ResearchPaperDTO;
import com.company.researchpaperapi.model.enums.Status;
import com.company.researchpaperapi.model.dto.request.CreateResearchPaperRequest;
import com.company.researchpaperapi.service.ResearchPaperService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(path = "/api")
public class ResearchPaperController {
    private final ResearchPaperService researchPaperService;

    @PostMapping("/research-papers")
    @ResponseStatus(HttpStatus.CREATED)
    public ResearchPaperDTO createResearchPaper(@RequestBody @Valid CreateResearchPaperRequest request) {
        return researchPaperService.createResearchPaper(request);
    }

    @GetMapping("/research-papers")
    public Page<ResearchPaperDTO> getResearchPapers(@RequestParam(required = false) UUID id,
                                                 @RequestParam(required = false) String name,
                                                 @RequestParam(required = false) String description,
                                                 @RequestParam(required = false, name = "abstract") String abstrct,
                                                 @RequestParam(required = false) Status status,
                                                 @RequestParam(required = false) LocalDate date,
                                                 @RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "10") int size,
                                                 @RequestParam(defaultValue = "date") String sortBy,
                                                 @RequestParam(defaultValue = "DESC") String sortDir) {
        return researchPaperService.findAllByParams(id, name, description, abstrct, status, date, page, size, sortBy, sortDir);
    }
}
