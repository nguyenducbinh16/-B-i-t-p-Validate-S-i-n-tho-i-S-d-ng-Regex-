@Override
public Candidate createCandidate(CandidateCreateDTO dto) {
    // Kiểm tra email đã tồn tại
    if (candidateRepository.existsByEmail(dto.getEmail())) {
        throw new RuntimeException("Email đã được đăng ký!");
    }

    // ========== THÊM KIỂM TRA SỐ ĐIỆN THOẠI TRÙNG ==========
    if (candidateRepository.existsByPhone(dto.getPhone())) {
        throw new RuntimeException("Số điện thoại đã được đăng ký!");
    }
    // ======================================================

    Candidate candidate = new Candidate();
    candidate.setFullName(dto.getFullName());
    candidate.setEmail(dto.getEmail());
    candidate.setAge(dto.getAge());
    candidate.setYearsOfExperience(dto.getYearsOfExperience());

    // ========== THÊM GÁN PHONE ==========
    candidate.setPhone(dto.getPhone());
    // ====================================

    return candidateRepository.save(candidate);
}