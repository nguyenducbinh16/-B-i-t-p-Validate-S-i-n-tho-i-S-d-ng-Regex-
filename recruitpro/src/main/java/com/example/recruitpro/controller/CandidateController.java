package com.recruitpro.controller;

import com.recruitpro.dto.ApiResponse;
import com.recruitpro.dto.CandidateCreateDTO;
import com.recruitpro.dto.CandidateUpdateDTO;
import com.recruitpro.entity.Candidate;
import com.recruitpro.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {

    @Autowired
    private CandidateService candidateService;

    @PostMapping
    public ResponseEntity<ApiResponse<Candidate>> createCandidate(
            @Valid @RequestBody CandidateCreateDTO dto) {

        Candidate savedCandidate = candidateService.createCandidate(dto);

        ApiResponse<Candidate> response = new ApiResponse<>(
                "SUCCESS",
                "Tạo ứng viên thành công",
                savedCandidate
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // ========== THÊM METHOD CẬP NHẬT ==========
    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse<Candidate>> updateCandidate(
            @PathVariable Integer id,
            @Valid @ModelAttribute CandidateUpdateDTO dto) {

        Candidate updatedCandidate = candidateService.updateCandidate(id, dto);

        ApiResponse<Candidate> response = new ApiResponse<>(
                "SUCCESS",
                "Cập nhật thông tin thành công",
                updatedCandidate
        );

        return ResponseEntity.ok(response);
    }
    // ===========================================
}