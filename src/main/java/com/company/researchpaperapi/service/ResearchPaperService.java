package com.company.researchpaperapi.service;

import com.company.researchpaperapi.model.dto.ResearchPaperDTO;
import com.company.researchpaperapi.model.entity.ResearchPaper;
import com.company.researchpaperapi.model.enums.Status;
import com.company.researchpaperapi.model.dto.request.CreateResearchPaperRequest;
import com.company.researchpaperapi.repository.ResearchPaperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ResearchPaperService {
    private final ResearchPaperRepository researchPaperRepository;

    public ResearchPaperDTO createResearchPaper(CreateResearchPaperRequest request) {
        ResearchPaper ent = ResearchPaper.builder()
                .name(request.name())
                .description(request.description())
                .abstrct(request.abstrct())
                .date(LocalDate.now())
                .build();
        ent = researchPaperRepository.save(ent);
        return new ResearchPaperDTO(ent.getId(),
                ent.getName(),
                ent.getDescription(),
                ent.getStatus(),
                ent.getAbstrct(),
                ent.getDate());
    }

    public Page<ResearchPaperDTO> findAllByParams(UUID id,
                                                  String name,
                                                  String description,
                                                  String abstrct,
                                                  Status status,
                                                  LocalDate date,
                                                  int page,
                                                  int size,
                                                  String sortBy,
                                                  String sortDir) {
        Sort sort = "ASC".equals(sortDir) ? Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<ResearchPaper> researchPaperPage = researchPaperRepository.findAllByParams(id,
                name,
                description,
                abstrct, status, date,
                pageable);
        List<ResearchPaperDTO> dtos = researchPaperPage.getContent()
                .stream()
                .map(ent -> new ResearchPaperDTO(ent.getId(),
                        ent.getName(), ent.getDescription(),
                        ent.getStatus(), ent.getAbstrct(),
                        ent.getDate()))
                .toList();
        return new PageImpl<>(dtos, pageable, researchPaperPage.getTotalElements());
    }
}
