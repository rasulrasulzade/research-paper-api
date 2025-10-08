package com.company.researchpaperapi.repository;

import com.company.researchpaperapi.model.entity.ResearchPaper;
import com.company.researchpaperapi.model.enums.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.UUID;

@Repository
public interface ResearchPaperRepository extends JpaRepository<ResearchPaper, UUID> {
    @Query(value = """
            SELECT rp
            FROM ResearchPaper rp
            WHERE (:id IS NULL OR rp.id =:id)
              AND (:name IS NULL OR LOWER(rp.name) LIKE CONCAT('%',LOWER(:name),'%'))
              AND (:description IS NULL OR LOWER(rp.description) LIKE CONCAT('%',LOWER(:description),'%'))
              AND (:abstrct IS NULL OR LOWER(rp.abstrct) LIKE CONCAT('%',LOWER(:abstrct),'%'))
              AND (:status IS NULL OR rp.status = :status)
              AND (:date IS NULL OR rp.date = :date)
            """)
    Page<ResearchPaper> findAllByParams(UUID id, String name,
                                       String description,
                                       String abstrct,
                                       Status status,
                                       LocalDate date,
                                       Pageable pageable);
}
