package com.logix.saas.company.logistics.service;

import com.logix.saas.company.logistics.auth.RegistrationDTO;

public interface OnboardingService {
    public Boolean registerCompany(RegistrationDTO registrationDTO);
}
