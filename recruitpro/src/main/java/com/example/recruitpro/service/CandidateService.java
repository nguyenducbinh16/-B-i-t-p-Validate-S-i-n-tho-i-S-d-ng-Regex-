package com.recruitpro.service;

import com.recruitpro.dto.CandidateCreateDTO;
import com.recruitpro.dto.CandidateUpdateDTO;
import com.recruitpro.entity.Candidate;

public interface CandidateService {
    Candidate createCandidate(CandidateCreateDTO dto);

    // ========== THÊM METHOD MỚI ==========
    Candidate updateCandidate(Integer id, CandidateUpdateDTO dto);
    // ======================================
}