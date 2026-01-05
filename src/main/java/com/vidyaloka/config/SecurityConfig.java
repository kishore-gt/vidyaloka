package com.vidyaloka.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

        @Autowired
        private CustomAuthenticationFailureHandler authenticationFailureHandler;

        @Autowired
        private CustomAuthenticationSuccessHandler authenticationSuccessHandler;

        @Bean
        public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
                http
                                .csrf(csrf -> csrf
                                                .ignoringRequestMatchers("/college-predictor", "/college-predictor/**",
                                                                "/compare-colleges", "/compare-colleges/**"))
                                .authorizeHttpRequests(auth -> auth
                                                // Error dispatcher
                                                .dispatcherTypeMatchers(jakarta.servlet.DispatcherType.FORWARD,
                                                                jakarta.servlet.DispatcherType.ERROR)
                                                .permitAll()
                                                // Static resources
                                                .requestMatchers("/js/**", "/css/**", "/images/**", "/webjars/**")
                                                .permitAll()
                                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                                .requestMatchers("/", "/login", "/register")
                                                .permitAll()
                                                // Error pages
                                                .requestMatchers("/error", "/error/**")
                                                .permitAll()
                                                // Home and auth pages
                                                .requestMatchers("/", "/login", "/register")
                                                .permitAll()
                                                // COLLEGE PREDICTOR - PUBLIC ACCESS
                                                .requestMatchers("/college-predictor", "/college-predictor/**",
                                                                "/engineering/college-predictor",
                                                                "/engineering/college-predictor/**",
                                                                "/medicine-and-health-sciences/college-predictor",
                                                                "/medicine-and-health-sciences/college-predictor/**",
                                                                "/mba/college-predictor", "/mba/college-predictor/**",
                                                                "/law/college-predictor", "/law/college-predictor/**",
                                                                "/design/college-predictor",
                                                                "/design/college-predictor/**")
                                                .permitAll()
                                                // Public browsing endpoints
                                                .requestMatchers("/rankings", "/rankings/**",
                                                                "/exams", "/exams/**",
                                                                "/articles", "/articles/**",
                                                                "/scholarships", "/scholarships/**",
                                                                "/qa-forum", "/qa-forum/**",
                                                                "/institutions", "/institutions/**",
                                                                "/courses", "/courses/**",
                                                                "/search", "/search/**",
                                                                "/compare-colleges", "/compare-colleges/**",
                                                                "/study-abroad", "/study-abroad/**",
                                                                "/online-courses", "/online-courses/**",
                                                                "/alumni-salary", "/alumni-salary/**",
                                                                "/live-updates", "/live-updates/**",
                                                                "/reviews", "/reviews/**",
                                                                "/recommendations", "/recommendations/**",
                                                                "/recommendations/api/**",
                                                                "/news", "/news/**", "/news/api/**",
                                                                "/blogs", "/blogs/**", "/blogs/api/**",
                                                                "/future-planning", "/future-planning/**",
                                                                "/future-planning/api/**",
                                                                // Category routes (MBA, Engineering, Medicine, etc.)
                                                                "/mba-masters-of-business-administration-chp",
                                                                "/mba/**", "/engineering-chp", "/engineering/**",
                                                                "/b-tech/**", "/medicine-health-sciences/**",
                                                                "/b-com-chp", "/b-sc-chp", "/bba-bachelor-of-business-administration-chp",
                                                                "/accounting-commerce/**", "/law-chp", "/mbbs-chp",
                                                                "/online-mba-chp", "/careers", "/courses-after-12th",
                                                                "/college-review-rating-form", "/articles-all",
                                                                "/resources/**")
                                                .permitAll()
                                                // Admin endpoints
                                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                                // Institution endpoints
                                                .requestMatchers("/institution/**").hasAnyRole("INSTITUTION", "ADMIN")
                                                // Student interactive features
                                                .requestMatchers("/student/interactive/**")
                                                .hasAnyRole("STUDENT", "PARENT")
                                                // Student endpoints
                                                .requestMatchers("/student/**").hasAnyRole("STUDENT", "PARENT")
                                                // Dashboard requires authentication
                                                .requestMatchers("/dashboard/**").authenticated()
                                                // All other requests require authentication
                                                .anyRequest().authenticated())
                                .formLogin(form -> form
                                                .loginPage("/login")
                                                .successHandler(authenticationSuccessHandler)
                                                .failureHandler(authenticationFailureHandler)
                                                .permitAll())
                                .logout(logout -> logout
                                                .logoutSuccessUrl("/?logout=true")
                                                .permitAll());

                return http.build();
        }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }
}
