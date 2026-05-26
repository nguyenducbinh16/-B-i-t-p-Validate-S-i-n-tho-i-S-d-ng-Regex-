package com.recruitpro.repository;

import com.recruitpro.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Integer> {
    boolean existsByEmail(String email);

    // ========== THÊM METHOD MỚI ==========
    boolean existsByPhone(String phone);
    // ====================================
}