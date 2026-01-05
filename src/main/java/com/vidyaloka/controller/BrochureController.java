package com.vidyaloka.controller;

import com.vidyaloka.service.InstitutionService;
import com.vidyaloka.service.BrochureGenerationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class BrochureController {

    @Autowired
    private InstitutionService institutionService;

    @Autowired
    private BrochureGenerationService brochureGenerationService;

    @GetMapping("/download-brochure/{institutionId}")
    public ResponseEntity<?> downloadBrochure(@PathVariable Long institutionId) {
        var institutionOpt = institutionService.getInstitutionById(institutionId);
        if (institutionOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        var institution = institutionOpt.get();

        try {
            byte[] pdfBytes = brochureGenerationService.generateBrochure(institution);

            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_PDF)
                    .header(HttpHeaders.CONTENT_DISPOSITION,
                            "attachment; filename=\"" + institution.getName().replaceAll("\\s+", "_")
                                    + "_Brochure.pdf\"")
                    .body(pdfBytes);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.internalServerError().build();
        }
    }
}
