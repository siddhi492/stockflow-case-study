package com.example.stockflow.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.stockflow.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}