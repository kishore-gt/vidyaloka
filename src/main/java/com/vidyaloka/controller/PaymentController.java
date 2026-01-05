package com.vidyaloka.controller;

import com.vidyaloka.model.Institution;
import com.vidyaloka.model.PaymentStatus;
import com.vidyaloka.service.InstitutionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private InstitutionService institutionService;

    @GetMapping("/{id}")
    public String showPaymentPage(@PathVariable Long id, Model model) {
        Institution institution = institutionService.getInstitutionById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid institution Id:" + id));

        if (institution.getPaymentStatus() == PaymentStatus.COMPLETED) {
            return "redirect:/login?registered=true";
        }

        model.addAttribute("institution", institution);
        return "payment";
    }

    @PostMapping("/process")
    public String processPayment(@RequestParam("institutionId") Long institutionId,
            @RequestParam("paymentMethod") String paymentMethod,
            RedirectAttributes redirectAttributes) {
        Institution institution = institutionService.getInstitutionById(institutionId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid institution Id:" + institutionId));

        // Mock Payment Processing
        institution.setPaymentStatus(PaymentStatus.COMPLETED);
        institution.setPaymentAmount(10000.00);
        institution.setPaymentDate(LocalDateTime.now());
        institution.setSubscriptionPlan("YEARLY_PREMIUM");

        // Preserve existing verification status, only reset if not already verified
        if (institution.getIsVerified() == null || !institution.getIsVerified()) {
            institution.setIsVerified(false);
        }

        institutionService.saveInstitution(institution);

        redirectAttributes.addFlashAttribute("success",
                "Payment successful! Your account is now pending admin approval.");

        return "redirect:/payment/success";
    }

    @GetMapping("/success")
    public String showSuccessPage() {
        return "payment-success";
    }
}
