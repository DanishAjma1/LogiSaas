package com.logix.saas.company.logistics.repository;

import com.logix.saas.company.logistics.model.Company;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepository extends JpaRepository<Company, Long> {
}
