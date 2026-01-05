package com.vidyaloka.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "institutions")
public class Institution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String location;

    @Column(columnDefinition = "TEXT")
    private String description;

    private Integer establishedYear;

    private String website;

    private Double rating;

    @Enumerated(EnumType.STRING)
    private InstitutionType type;

    @ElementCollection(targetClass = InstitutionType.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "institution_types", joinColumns = @JoinColumn(name = "institution_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "type")
    private Set<InstitutionType> types = new HashSet<>();

    private String accreditation;

    private String approvedBy;

    @Column(columnDefinition = "TEXT")
    private String facilities;

    private Double placementRate;

    private Double highestPackage;

    private Double averagePackage;

    private Integer totalStudents;

    private Integer facultyCount;

    private String imageUrl;

    private String logoUrl;

    private String brochureUrl;

    private Boolean isVerified = false;

    private Boolean isFeatured = false;
    private Boolean showFees;
    private Boolean showPlacements;

    @OneToMany(mappedBy = "institution", cascade = CascadeType.ALL)
    private List<Course> courses;

    @ManyToMany
    @JoinTable(name = "institution_exams", joinColumns = @JoinColumn(name = "institution_id"), inverseJoinColumns = @JoinColumn(name = "exam_id"))
    private Set<Exam> acceptedExams = new HashSet<>();

    @OneToMany(mappedBy = "institution", cascade = CascadeType.ALL)
    private List<Review> reviews = new java.util.ArrayList<>();

    @Column(columnDefinition = "TEXT")
    private String admissionProcess;

    private String country;

    private String contactPerson;

    private String mobileNumber;

    @Column(columnDefinition = "TEXT")
    private String topRecruiters;

    @Column(columnDefinition = "TEXT")
    private String placementsDescription;

    @Column(columnDefinition = "TEXT")
    private String recentToppers;

    @Column(columnDefinition = "TEXT")
    private String topRankers;

    private String board;

    @OneToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Enumerated(EnumType.STRING)
    private PaymentStatus paymentStatus = PaymentStatus.PENDING;

    private Double paymentAmount;

    private java.time.LocalDateTime paymentDate;

    private String subscriptionPlan;

    private String gradeRange;

    public String getGradeRange() {
        return gradeRange;
    }

    public void setGradeRange(String gradeRange) {
        this.gradeRange = gradeRange;
    }

    public PaymentStatus getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(PaymentStatus paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Double getPaymentAmount() {
        return paymentAmount;
    }

    public void setPaymentAmount(Double paymentAmount) {
        this.paymentAmount = paymentAmount;
    }

    public java.time.LocalDateTime getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(java.time.LocalDateTime paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getSubscriptionPlan() {
        return subscriptionPlan;
    }

    public void setSubscriptionPlan(String subscriptionPlan) {
        this.subscriptionPlan = subscriptionPlan;
    }

    public enum InstitutionType {
        NURSERY_SCHOOL, PRE_PRIMARY_SCHOOL, PRIMARY_SCHOOL, MIDDLE_SCHOOL,
        SECONDARY_SCHOOL, HIGHER_SECONDARY_SCHOOL, HIGH_SCHOOL,
        VOCATIONAL_INSTITUTE, ITI, POLYTECHNIC, DIPLOMA_INSTITUTE,
        SCHOOL, COLLEGE, INSTITUTE, UNIVERSITY, DEEMED_UNIVERSITY,
        OPEN_UNIVERSITY, DISTANCE_LEARNING_UNIVERSITY
    }

    public enum InstitutionCategory {
        MBA, ENGINEERING, DESIGN, SCHOOL, NURSERY, ABROAD
    }

    @ElementCollection(targetClass = InstitutionCategory.class, fetch = FetchType.EAGER)
    @CollectionTable(name = "institution_category_mappings", joinColumns = @JoinColumn(name = "institution_id"))
    @Enumerated(EnumType.STRING)
    @Column(name = "category")
    private Set<InstitutionCategory> categories = new HashSet<>();

    public Set<InstitutionCategory> getCategories() {
        return categories;
    }

    public void setCategories(Set<InstitutionCategory> categories) {
        this.categories = categories;
    }

    public Institution() {
    }

    public Institution(Long id, String name, String location, String description, Integer establishedYear,
            String website, Double rating) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.description = description;
        this.establishedYear = establishedYear;
        this.website = website;
        this.rating = rating;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Integer getEstablishedYear() {
        return establishedYear;
    }

    public void setEstablishedYear(Integer establishedYear) {
        this.establishedYear = establishedYear;
    }

    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public Double getRating() {
        return rating;
    }

    public void setRating(Double rating) {
        this.rating = rating;
    }

    public List<Course> getCourses() {
        return courses;
    }

    public void setCourses(List<Course> courses) {
        this.courses = courses;
    }

    public InstitutionType getType() {
        return type;
    }

    public void setType(InstitutionType type) {
        this.type = type;
    }

    public Set<InstitutionType> getTypes() {
        return types;
    }

    public void setTypes(Set<InstitutionType> types) {
        this.types = types;
    }

    public String getAccreditation() {
        return accreditation;
    }

    public void setAccreditation(String accreditation) {
        this.accreditation = accreditation;
    }

    public String getApprovedBy() {
        return approvedBy;
    }

    public void setApprovedBy(String approvedBy) {
        this.approvedBy = approvedBy;
    }

    public String getFacilities() {
        return facilities;
    }

    public void setFacilities(String facilities) {
        this.facilities = facilities;
    }

    public Double getPlacementRate() {
        return placementRate;
    }

    public void setPlacementRate(Double placementRate) {
        this.placementRate = placementRate;
    }

    public Double getHighestPackage() {
        return highestPackage;
    }

    public void setHighestPackage(Double highestPackage) {
        this.highestPackage = highestPackage;
    }

    public Double getAveragePackage() {
        return averagePackage;
    }

    public void setAveragePackage(Double averagePackage) {
        this.averagePackage = averagePackage;
    }

    public Integer getTotalStudents() {
        return totalStudents;
    }

    public void setTotalStudents(Integer totalStudents) {
        this.totalStudents = totalStudents;
    }

    public Integer getFacultyCount() {
        return facultyCount;
    }

    public void setFacultyCount(Integer facultyCount) {
        this.facultyCount = facultyCount;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getLogoUrl() {
        return logoUrl;
    }

    public void setLogoUrl(String logoUrl) {
        this.logoUrl = logoUrl;
    }

    public String getBrochureUrl() {
        return brochureUrl;
    }

    public void setBrochureUrl(String brochureUrl) {
        this.brochureUrl = brochureUrl;
    }

    public Boolean getIsVerified() {
        return isVerified;
    }

    public void setIsVerified(Boolean isVerified) {
        this.isVerified = isVerified;
    }

    public Boolean getIsFeatured() {
        return isFeatured;
    }

    public void setIsFeatured(Boolean isFeatured) {
        this.isFeatured = isFeatured;
    }

    public Set<Exam> getAcceptedExams() {
        return acceptedExams;
    }

    public void setAcceptedExams(Set<Exam> acceptedExams) {
        this.acceptedExams = acceptedExams;
    }

    public String getAdmissionProcess() {
        return admissionProcess;
    }

    public void setAdmissionProcess(String admissionProcess) {
        this.admissionProcess = admissionProcess;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getContactPerson() {
        return contactPerson;
    }

    public void setContactPerson(String contactPerson) {
        this.contactPerson = contactPerson;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getTopRecruiters() {
        return topRecruiters;
    }

    public void setTopRecruiters(String topRecruiters) {
        this.topRecruiters = topRecruiters;
    }

    public String getPlacementsDescription() {
        return placementsDescription;
    }

    public void setPlacementsDescription(String placementsDescription) {
        this.placementsDescription = placementsDescription;
    }

    public String getRecentToppers() {
        return recentToppers;
    }

    public void setRecentToppers(String recentToppers) {
        this.recentToppers = recentToppers;
    }

    public String getTopRankers() {
        return topRankers;
    }

    public void setTopRankers(String topRankers) {
        this.topRankers = topRankers;
    }

    public String getBoard() {
        return board;
    }

    public void setBoard(String board) {
        this.board = board;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public boolean getShowPlacements() {
        if (showPlacements != null) {
            return showPlacements;
        }
        if (type == null)
            return true;

        switch (type) {
            case NURSERY_SCHOOL:
            case PRE_PRIMARY_SCHOOL:
            case PRIMARY_SCHOOL:
            case MIDDLE_SCHOOL:
            case SECONDARY_SCHOOL:
            case HIGHER_SECONDARY_SCHOOL:
            case HIGH_SCHOOL:
            case SCHOOL:
            case COLLEGE:
                return false;
            default:
                return true;
        }
    }

    public boolean getShowFees() {
        if (showFees != null) {
            return showFees;
        }
        if (types != null && !types.isEmpty()) {
            boolean hasCollege = false;
            for (InstitutionType t : types) {
                if (!isSchoolType(t)) {
                    hasCollege = true;
                    break;
                }
            }
            // If it has any college type, show fees. If only school types, hide fees.
            return hasCollege;
        }

        // Fallback to single type if 'types' is empty
        return !isSchoolType(this.type);
    }

    public void setShowFees(Boolean showFees) {
        this.showFees = showFees;
    }

    public void setShowPlacements(Boolean showPlacements) {
        this.showPlacements = showPlacements;
    }

    private boolean isSchoolType(InstitutionType t) {
        if (t == null)
            return false;
        switch (t) {
            case NURSERY_SCHOOL:
            case PRE_PRIMARY_SCHOOL:
            case PRIMARY_SCHOOL:
            case MIDDLE_SCHOOL:
            case SECONDARY_SCHOOL:
            case HIGHER_SECONDARY_SCHOOL:
            case HIGH_SCHOOL:
            case SCHOOL:
                return true;
            default:
                return false;
        }
    }

    @OneToMany(mappedBy = "institution", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Ranking> rankings = new java.util.ArrayList<>();

    @OneToMany(mappedBy = "institution", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Scholarship> scholarships = new java.util.ArrayList<>();

    @OneToOne(mappedBy = "institution", cascade = CascadeType.ALL, orphanRemoval = true)
    private School school;

    @OneToOne(mappedBy = "institution", cascade = CascadeType.ALL, orphanRemoval = true)
    private NurserySchool nurserySchool;

    public List<Ranking> getRankings() {
        return rankings;
    }

    public void setRankings(List<Ranking> rankings) {
        this.rankings = rankings;
    }

    public List<Scholarship> getScholarships() {
        return scholarships;
    }

    public void setScholarships(List<Scholarship> scholarships) {
        this.scholarships = scholarships;
    }

    public School getSchool() {
        return school;
    }

    public void setSchool(School school) {
        this.school = school;
    }

    public NurserySchool getNurserySchool() {
        return nurserySchool;
    }

    public void setNurserySchool(NurserySchool nurserySchool) {
        this.nurserySchool = nurserySchool;
    }
}
