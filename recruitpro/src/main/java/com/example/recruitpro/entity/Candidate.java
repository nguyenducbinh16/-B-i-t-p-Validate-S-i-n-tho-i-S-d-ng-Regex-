package com.recruitpro.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "candidates")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Candidate {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String fullName;

    private String email;

    private Integer age;

    private Integer yearsOfExperience;

    private String address;

    private String bio;

    // ========== THÊM TRƯỜNG MỚI ==========
    @Column(name = "phone", length = 10, unique = true)
    private String phone;
    // ======================================
}