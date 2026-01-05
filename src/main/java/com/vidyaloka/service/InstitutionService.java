package com.vidyaloka.service;

import com.vidyaloka.model.Institution;
import com.vidyaloka.repository.InstitutionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import com.vidyaloka.dto.BulkUploadResult;

@Service
public class InstitutionService {

    private static final Logger logger = LoggerFactory.getLogger(InstitutionService.class);

    @Autowired
    private InstitutionRepository institutionRepository;

    public List<Institution> getAllInstitutions() {
        logger.debug("Fetching all institutions with courses and rankings");
        try {
            List<Institution> institutions = institutionRepository.findAllWithCoursesAndRankings();
            if (institutions == null) {
                return new java.util.ArrayList<>();
            }
            // Remove duplicates that can occur with JOIN FETCH
            return institutions.stream()
                    .distinct()
                    .collect(java.util.stream.Collectors.toList());
        } catch (Exception e) {
            logger.error("Error fetching institutions with JOIN FETCH, falling back to regular findAll: {}", e.getMessage(), e);
            try {
                return institutionRepository.findAll();
            } catch (Exception ex) {
                logger.error("Error in fallback findAll: {}", ex.getMessage(), ex);
                return new java.util.ArrayList<>();
            }
        }
    }

    public List<Institution> getAllActiveInstitutions() {
        logger.debug("Fetching all active institutions");
        try {
            List<Institution> institutions = institutionRepository.findAllActiveInstitutions();
            if (institutions == null) {
                return new java.util.ArrayList<>();
            }
            // Remove duplicates that can occur with JOIN FETCH
            return institutions.stream()
                    .distinct()
                    .collect(java.util.stream.Collectors.toList());
        } catch (Exception e) {
            logger.error("Error fetching active institutions with JOIN FETCH, falling back to regular query: {}", e.getMessage(), e);
            // Fallback to regular query without JOIN FETCH
            try {
                return institutionRepository.findAll().stream()
                        .filter(inst -> {
                            if (inst == null) return false;
                            if (inst.getPaymentStatus() == null || inst.getIsVerified() == null) {
                                return false;
                            }
                            return inst.getPaymentStatus() == com.vidyaloka.model.PaymentStatus.COMPLETED && inst.getIsVerified();
                        })
                        .collect(java.util.stream.Collectors.toList());
            } catch (Exception ex) {
                logger.error("Error in fallback query: {}", ex.getMessage(), ex);
                return new java.util.ArrayList<>();
            }
        }
    }

    public Optional<Institution> getInstitutionById(Long id) {
        logger.debug("Fetching institution by id: {}", id);
        try {
            return institutionRepository.findByIdWithCoursesAndRankings(id);
        } catch (Exception e) {
            logger.warn("Error fetching institution with JOIN FETCH, falling back to regular findById: {}", e.getMessage());
            return institutionRepository.findById(id);
        }
    }

    public Optional<Institution> getInstitutionByUserId(Long userId) {
        return institutionRepository.findByUserId(userId);
    }

    public List<Institution> getPendingInstitutions() {
        return institutionRepository.findByIsVerifiedFalse();
    }

    public List<Institution> searchInstitutions(String keyword) {
        return institutionRepository.findByNameContainingIgnoreCase(keyword);
    }

    public Institution saveInstitution(Institution institution) {
        logger.info("Saving institution: {}", institution.getName());
        return institutionRepository.save(institution);
    }

    public void deleteInstitution(Long id) {
        logger.warn("Deleting institution with id: {}", id);
        institutionRepository.deleteById(id);
    }

    private String extractDomain(String urlString) {
        try {
            if (!urlString.startsWith("http")) {
                urlString = "https://" + urlString;
            }
            java.net.URI uri = java.net.URI.create(urlString);
            String host = uri.getHost();
            if (host != null && host.startsWith("www.")) {
                host = host.substring(4);
            }
            return host != null ? host : urlString;
        } catch (Exception e) {
            return urlString;
        }
    }

    public BulkUploadResult processBulkUrls(List<String> urls) {
        BulkUploadResult result = new BulkUploadResult();
        for (String urlString : urls) {
            if (urlString == null || urlString.trim().isEmpty()) {
                continue;
            }
            urlString = urlString.trim();
            if (!urlString.startsWith("http")) {
                urlString = "https://" + urlString;
            }

            try {
                if (institutionRepository.findByWebsite(urlString).isEmpty()) {
                    Institution institution = new Institution();
                    institution.setWebsite(urlString);
                    institution.setName(extractDomain(urlString)); // Set temporary name from domain
                    institution.setIsVerified(false);
                    institution.setType(com.vidyaloka.model.Institution.InstitutionType.COLLEGE); // Default
                    institution.setIsFeatured(false);
                    institution.setDescription("Automatically imported from bulk upload.");
                    institution.setLocation("Unknown"); // Placeholder

                    institutionRepository.save(institution);
                    result.incrementSuccess();
                    result.addMessage("Added: " + urlString);
                } else {
                    result.incrementSkipped();
                    result.addMessage("Skipped (Already exists): " + urlString);
                }
            } catch (Exception e) {
                logger.error("Failed to process URL: {}", urlString, e);
                result.incrementFailed();
                result.addMessage("Failed: " + urlString + " - " + e.getMessage());
            }
        }
        return result;
    }
}
