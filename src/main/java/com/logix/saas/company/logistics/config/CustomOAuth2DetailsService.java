package com.logix.saas.company.logistics.config;

import com.logix.saas.company.logistics.model.User;
import com.logix.saas.company.logistics.repository.UserRepository;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2DetailsService extends DefaultOAuth2UserService {
    private final UserRepository userRepository;

    public CustomOAuth2DetailsService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {
        OAuth2User auth2User =  super.loadUser(userRequest);
        String email = auth2User.getAttribute("email");

        User user = this.userRepository.findByEmail(email);
        if(user == null){
         System.exit(0);
        }
        return new CustomPrinciple(user,auth2User.getAttributes());
    }
}
