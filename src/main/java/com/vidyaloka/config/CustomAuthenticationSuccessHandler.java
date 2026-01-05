package com.vidyaloka.config;
// Force recompile

import com.vidyaloka.model.Institution;
import com.vidyaloka.model.PaymentStatus;
import com.vidyaloka.model.User;
import com.vidyaloka.repository.InstitutionRepository;
import com.vidyaloka.repository.UserRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.Optional;

@Component
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Autowired
    private InstitutionRepository institutionRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response,
            Authentication authentication) throws IOException, ServletException {
        String username = authentication.getName();
        Optional<User> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            User user = userOpt.get();

            // Check if user is an Institution
            if (user.getRole() == User.Role.INSTITUTION) {
                Optional<Institution> institutionOpt = institutionRepository.findByUserId(user.getId());

                if (institutionOpt.isPresent()) {
                    Institution institution = institutionOpt.get();
                    // If payment is pending or failed (or null for legacy data), redirect to
                    // payment page
                    if (institution.getPaymentStatus() == null
                            || institution.getPaymentStatus() != PaymentStatus.COMPLETED) {
                        response.sendRedirect("/payment/" + institution.getId());
                        return;
                    }
                }
            }
        }

        // Check if user is superadmin
        if ("superadmin".equals(username)) {
            response.sendRedirect("/superadmin/dashboard");
            return;
        }

        // Default behavior for others or paid institutions
        response.sendRedirect("/dashboard");
    }
}
