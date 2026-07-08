package com.logix.saas.company.logistics.service.Impl;

import com.logix.saas.company.logistics.auth.RegistrationDTO;
import com.logix.saas.company.logistics.model.Company;
import com.logix.saas.company.logistics.model.User;
import com.logix.saas.company.logistics.repository.CompanyRepository;
import com.logix.saas.company.logistics.repository.UserRepository;
import com.logix.saas.company.logistics.service.OnboardingService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class OnboardingServiceImpl implements OnboardingService {
    public final CompanyRepository companyRepository;
    public final PasswordEncoder passwordEncoder;
    public final UserRepository userRepository;

    public OnboardingServiceImpl(CompanyRepository companyRepository, PasswordEncoder passwordEncoder, UserRepository userRepository) {
        this.companyRepository = companyRepository;
        this.passwordEncoder = passwordEncoder;
        this.userRepository = userRepository;
    }
    @Transactional
    public Boolean registerCompany(RegistrationDTO registrationDTO) {
        Company company = new Company(registrationDTO.tenantId(),registrationDTO.companyName());
        companyRepository.save(company);

        User user = new User();
        user.setEmail(registrationDTO.adminEmail());
        user.setPassword(this.passwordEncoder.encode(registrationDTO.adminPassword()));
        user.setRole("ROLE_ADMIN");
        user.setTenantId(company);
        this.userRepository.save(user);
        return true;
    }
}
