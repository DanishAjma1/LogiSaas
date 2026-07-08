package com.logix.saas.company.logistics.auth;

import com.logix.saas.company.logistics.config.CustomUserDetailsService;
import com.logix.saas.company.logistics.exception.BadRequestException;
import com.logix.saas.company.logistics.service.OnboardingService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.security.web.context.SecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/")
public class RegisterationController {
    public final OnboardingService onboardingService;
    public final CustomUserDetailsService customUserDetailsService;
    public final SecurityContextRepository securityContextRepository = new HttpSessionSecurityContextRepository();

    public RegisterationController(OnboardingService onboardingService, CustomUserDetailsService customUserDetailsService) {
        this.onboardingService = onboardingService;
        this.customUserDetailsService = customUserDetailsService;
    }

    @GetMapping("/register")
    public String showRegisterForm(Model model){
        model.addAttribute("registrationDTO", new RegistrationDTO("","","",""));
        return "register";
    }

    @GetMapping("/login")
    public String showLoginForm(Model model){
        model.addAttribute("loginDTO", new LoginDTO("",""));
        return "login";
    }


    @PostMapping("/register")
    public String submitForm(@ModelAttribute("registrationDTO") RegistrationDTO registrationDTO, BindingResult bindingResult, HttpServletRequest request,     // 🟢 Add this
                             HttpServletResponse response){
        if(bindingResult.hasErrors()){
            throw  new BadRequestException("Error while registering company..");
        }
        this.onboardingService.registerCompany(registrationDTO);

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(registrationDTO.adminEmail());

        Authentication authentication = new UsernamePasswordAuthenticationToken(
                userDetails, null, userDetails.getAuthorities()
        );
        SecurityContextHolder.getContext().setAuthentication(authentication);
        securityContextRepository.saveContext(SecurityContextHolder.getContext(), request, response);
        return "redirect:/dashboard";
    }
}
