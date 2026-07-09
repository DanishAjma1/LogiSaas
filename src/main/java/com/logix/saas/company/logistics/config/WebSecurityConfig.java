package com.logix.saas.company.logistics.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class WebSecurityConfig {

    private final CustomOAuth2DetailsService customOAuth2DetailsService;

    public WebSecurityConfig(CustomOAuth2DetailsService customOAuth2DetailsService) {
        this.customOAuth2DetailsService = customOAuth2DetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http){
        http.authorizeHttpRequests((requests)-> requests.requestMatchers("/register", "/login/**","/", "/css/**", "/js/**").permitAll()
                .requestMatchers("/vehicles/**","/shipments/**").hasAnyRole("ADMIN","USER")
                .requestMatchers("/admin/**").hasRole("ADMIN").anyRequest().authenticated())
       .formLogin(form -> form
               .loginPage("/login")
               .loginProcessingUrl("/login")
               .usernameParameter("email")             // 🟢 ADD THIS: Tells Spring to read name="email" instead of "username"
               .passwordParameter("password")             // 🟢 ADD THIS: Tells Spring to read name="email" instead of "username"
                .defaultSuccessUrl("/dashboard", true) // Where to go after a successful login
               .failureUrl("/login?error=true")
                .permitAll()
        )
                .oauth2Login(oauth2 -> oauth2.userInfoEndpoint(userInfo->userInfo.userService(customOAuth2DetailsService))
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true")
                )
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout=true")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .permitAll()
                );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

}
