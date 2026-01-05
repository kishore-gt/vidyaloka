package com.vidyaloka.config;

import com.vidyaloka.model.*;
import com.vidyaloka.model.Course.CourseCategory;
import com.vidyaloka.model.Course.CourseMode;
import com.vidyaloka.model.Course.DegreeLevel;
import com.vidyaloka.model.Exam.ExamCategory;
import com.vidyaloka.model.Exam.ExamLevel;
import com.vidyaloka.model.Institution.InstitutionType;
import com.vidyaloka.model.Institution.InstitutionCategory;
import com.vidyaloka.model.Ranking.RankingCategory;
import com.vidyaloka.model.Article.ArticleCategory;
import com.vidyaloka.model.Blog.BlogCategory;
import com.vidyaloka.model.Blog.BlogType;
import com.vidyaloka.model.Quiz.QuizCategory;
import com.vidyaloka.model.Quiz.QuizLevel;
import com.vidyaloka.model.DailyChallenge.ChallengeType;
import com.vidyaloka.model.Achievement.AchievementCategory;
import com.vidyaloka.model.Achievement.AchievementRarity;
import com.vidyaloka.model.User.Role;
import com.vidyaloka.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Primary;
import org.springframework.core.annotation.Order;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Component
@Primary
@Order(1)
public class ComprehensiveDataInitializer implements CommandLineRunner {

        @Autowired
        private InstitutionRepository institutionRepository;
        @Autowired
        private CourseRepository courseRepository;
        @Autowired
        private ExamRepository examRepository;
        @Autowired
        private RankingRepository rankingRepository;
        @Autowired
        private ArticleRepository articleRepository;
        @Autowired
        private BlogRepository blogRepository;
        @Autowired
        private QuizRepository quizRepository;
        @Autowired
        private QuizQuestionRepository quizQuestionRepository;
        @Autowired
        private DailyChallengeRepository dailyChallengeRepository;
        @Autowired
        private AchievementRepository achievementRepository;
        @Autowired
        private NurserySchoolRepository nurserySchoolRepository;
        @Autowired
        private UserRepository userRepository;
        @Autowired
        private ScholarshipRepository scholarshipRepository;
        @Autowired
        private PasswordEncoder passwordEncoder;
        @Autowired
        private SchoolRepository schoolRepository;

        @Override
        public void run(String... args) throws Exception {
                // ALWAYS DELETE ALL DEPENDENT DATA FIRST (CLEAR DATA)
                // System.out.println("Clearing all dependent data (profiles, enrollments,
                // reviews, user content)...");
                // studentProfileRepository.deleteAll();
                // enrollmentRepository.deleteAll();
                // reviewRepository.deleteAll();
                // Clear other user-related entities
                // answerRepository.deleteAll(); // Answers depend on Questions and Users
                // questionRepository.deleteAll(); // Questions depend on Users
                // bookmarkRepository.deleteAll();
                // challengeCompletionRepository.deleteAll();
                // flashcardRepository.deleteAll();
                // progressTrackerRepository.deleteAll();
                // quizAttemptRepository.deleteAll();
                // studyNoteRepository.deleteAll();
                // studyPlannerRepository.deleteAll();
                // userAchievementRepository.deleteAll();

                // ALWAYS DELETE ALL INSTITUTIONS FIRST (CLEAR DATA)
                // System.out.println("Clearing all institutions data as requested...");
                // institutionRepository.deleteAll();

                // DELETE ALL USERS
                // System.out.println("Clearing all users data as requested...");
                // userRepository.deleteAll();

                // System.out.println("All data cleared. Stopping initialization.");
                // return; // REMOVED to allow admin creation

                // DATA EXISTENCE CHECK - Disabled since we're not creating any data
                // if (userRepository.count() > 0 && institutionRepository.count() > 0) {
                //         System.out.println(
                //                         "Data already exists. Skipping comprehensive initialization to preserve user data.");
                //         return;
                // }
                
                // Optionally delete all existing users (uncomment to enable)
                // System.out.println("Deleting all existing users...");
                // userRepository.deleteAll();
                // System.out.println("All users deleted.");

                /*
                 * // DELETE ALL USERS EXCEPT SPECIFIC ONES
                 * ...
                 */

                // ============================================
                // ALL USER ACCOUNT CREATION DISABLED
                // User will create their own accounts
                // ============================================
                // Create default admin user (if it doesn't exist)
                // createDefaultAdmin();

                // Create default institution users
                // createDefaultInstitutionUsers();

                // Create requested super admin user
                // createSuperAdminUser();

                // ============================================
                // INSTITUTION SEEDING DISABLED - User will add their own
                // ============================================
                // Seed Firstcry Intellitots
                // seedFirstcryIntellitots();

                // Seed Little Elly Preschool
                // seedLittleElly();

                // Seed Bangalore Schools
                // seedBangaloreSchools();

                // Seed Bangalore Colleges
                // seedBangaloreColleges();

                // Seed Medical Colleges
                // addTopMedicalColleges();

                // Seed Engineering Colleges
                // addTopEngineeringColleges();

                // Seed MBA Colleges
                // addTopMBAColleges();

                // Seed Design Colleges
                // addTopDesignColleges();

                // Seed Rankings
                // addTopRankings();

                // Create default student user
                // createDefaultStudentUser();

                // Create requested user
                // createRequestedUser();

                System.out.println("All user account creation has been disabled.");
                System.out.println("All institution seeding has been disabled.");
                System.out.println("You can now create your own user accounts and add your own schools, colleges, and institutions.");
                return; // STOP HERE

                // Create default Pending institutions users (for demo)
                // createPendingInstitutions();

                /*
                 * 
                 * 
                 * // CLEAR ALL COURSES AS REQUESTED
                 * // System.out.println("Clearing all existing courses...");
                 * // courseRepository.deleteAll();
                 * 
                 * // ADD 5 SPECIFIC COURSES AS REQUESTED
                 * // addUserRequestedCourses();
                 * 
                 * // Create default student user
                 * createDefaultStudentUser();
                 * 
                 * // Create requested user
                 * // createRequestedUser();
                 * 
                 * // Add Top 20 MBA Colleges (Idempotent)
                 * // addTopMBAColleges();
                 * 
                 * // Add Exams (Idempotent)
                 * createExams();
                 * 
                 * // Add Only Specific Colleges
                 * seedSpecificInstitutions();
                 * 
                 * // Add Top Engineering, Medical, Design Colleges (Idempotent)
                 * // addTopEngineeringColleges();
                 * // addTopMedicalColleges();
                 * // addTopDesignColleges();
                 * 
                 * // Add News, Rankings, Scholarships (Idempotent)
                 * removeDuplicateArticles();
                 * addNewsArticles();
                 * // addTopRankings();
                 * addScholarships();
                 * 
                 * // Add Nursery Schools (Idempotent)
                 * // createNurserySchools();
                 * 
                 * // Seed School Stats for Verification (Idempotent)
                 * // seedSchoolStats();
                 * 
                 * if (institutionRepository.count() > 0) {
                 * System.out.println("Data already exists. Skipping data initialization.");
                 * return;
                 * }
                 * 
                 * System.out.
                 * println("Initializing comprehensive Shiksha-like data with Nursery support..."
                 * );
                 * 
                 * // Create Institutions (including Nursery Schools)
                 * // createInstitutions();
                 * 
                 * // Create Exams
                 * createExams();
                 * 
                 * // Create Rankings
                 * createRankings();
                 * 
                 * // Create Articles
                 * createArticles();
                 * 
                 * // Create Educational Video Blogs
                 * createEducationalBlogs();
                 * 
                 * // Create Interactive Features Data
                 * createQuizzes();
                 * createDailyChallenges();
                 * createAchievements();
                 * 
                 * // Create Interactive Features Data
                 * createQuizzes();
                 * createDailyChallenges();
                 * createAchievements();
                 * 
                 * // Add 15 more institutions as requested
                 * // seedAdditionalInstitutions();
                 * 
                 * // Make sure all existing institutions are marked as PAID (for demo
                 * smoothness)
                 * // updateExistingInstitutionsPaymentStatus();
                 * 
                 * System.out.println("✓ Comprehensive data initialization completed!");
                 */
        }

        private void addUserRequestedCourses() {
        }

        private void createRequestedCourse(Institution inst, String name, String duration, Double fees,
                        String eligibility, CourseCategory category, DegreeLevel degree, CourseMode mode,
                        Integer seats, String admission) {

                if (courseRepository.findByNameAndInstitution(name, inst).isPresent()) {
                        return;
                }
                Course course = new Course();
                course.setName(name);
                course.setDuration(duration);
                course.setFees(fees);
                course.setEligibility(eligibility);
                course.setInstitution(inst);
                course.setCategory(category);
                course.setDegree(degree);
                course.setMode(mode);
                course.setSeats(seats);
                course.setAdmissionProcess(admission);
                course.setDescription("Master " + name
                                + " with our comprehensive curriculum designed by industry experts. Build real-world projects and get job-ready.");
                courseRepository.save(course);
        }

        private void updateExistingInstitutionsPaymentStatus() {
                try {
                        System.out.println("Updating existing institutions payment status to COMPLETED...");
                        java.util.List<Institution> institutions = institutionRepository.findAll();
                        for (Institution inst : institutions) {
                                if (inst.getPaymentStatus() == null
                                                || inst.getPaymentStatus() != PaymentStatus.COMPLETED) {
                                        inst.setPaymentStatus(PaymentStatus.COMPLETED);
                                        inst.setPaymentAmount(10000.0);
                                        inst.setPaymentDate(LocalDateTime.now());
                                        inst.setSubscriptionPlan("YEARLY_PREMIUM_AUTO");
                                        institutionRepository.save(inst);
                                        System.out.println("  ✓ Auto-paid for: " + inst.getName());
                                }
                        }
                } catch (Exception e) {
                        System.err.println("Error updating payment status: " + e.getMessage());
                }
        }

        private void createDefaultStudentUser() {
                try {
                        String username = "student";
                        String password = "student123";
                        String email = "student@vidyaloka.com";

                        userRepository.findByUsername(username).ifPresentOrElse(user -> {
                                System.out.println("Student user " + username + " already exists. updating password.");
                                user.setPassword(passwordEncoder.encode(password));
                                user.setRole(Role.STUDENT);
                                userRepository.save(user);
                        }, () -> {
                                User user = new User();
                                user.setUsername(username);
                                user.setEmail(email);
                                user.setPassword(passwordEncoder.encode(password));
                                user.setRole(Role.STUDENT);
                                user.setId(null); // Ensure ID is generated
                                userRepository.save(user); // Save new user
                                System.out.println("✓ Created default student user: " + username);
                        });
                } catch (Exception e) {
                        System.err.println("ERROR: Failed to create student user: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        private void createRequestedUser() {
                try {
                        String username = "sathyabam@eduu";
                        String password = "123456";
                        String email = "ravindra4897@gmail.com";

                        // 1. Create or Update User
                        User user = userRepository.findByUsername(username).orElseGet(() -> {
                                User newUser = new User();
                                newUser.setUsername(username);
                                newUser.setId(null);
                                return newUser;
                        });

                        user.setPassword(passwordEncoder.encode(password));
                        user.setEmail(email);
                        user.setRole(Role.INSTITUTION);
                        User savedUser = userRepository.save(user); // Persist user first
                        System.out.println("✓ Created/Updated requested user: " + username);

                        // 2. Create or Update Institution linked to this User
                        String instituteName = "Sathyabama Institute of Science and Technology";
                        Institution institution = institutionRepository.findByName(instituteName)
                                        .orElse(new Institution());

                        institution.setName(instituteName);
                        institution.setLocation("Chennai, Tamil Nadu");
                        institution.setDescription(
                                        "Sathyabama Institute of Science and Technology is a premier institute for engineering and management.");
                        institution.setEstablishedYear(1987);
                        institution.setWebsite("https://www.sathyabama.ac.in/");
                        institution.setType(InstitutionType.UNIVERSITY);
                        institution.setIsVerified(true); // Auto-verify this test account
                        institution.setUser(savedUser); // Link to the user

                        // Set other required fields to avoid nulls if strict
                        institution.setRating(4.5);
                        institution.setPlacementRate(90.0);

                        institutionRepository.save(institution);
                        System.out.println("✓ Linked user " + username + " to institution " + instituteName);

                } catch (Exception e) {
                        System.err.println("ERROR: Failed to create requested user/institution: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        private void createDefaultAdmin() {
                try {
                        // Verify password encoder is available
                        if (passwordEncoder == null) {
                                System.err.println("ERROR: PasswordEncoder is null! Cannot create admin user.");
                                return;
                        }

                        String adminUsername = "admin";
                        String adminPassword = "admin123";
                        String adminEmail = "admin@vidyaloka.com";

                        // Delete existing admin user if it exists (to recreate fresh)
                        userRepository.findByUsername(adminUsername).ifPresent(u -> {
                                System.out.println("Deleting existing admin user...");
                                userRepository.deleteById(u.getId());
                                System.out.println("✓ Deleted existing admin user");
                        });

                        // Also check by email and delete if found
                        userRepository.findByEmail(adminEmail).ifPresent(u -> {
                                if (!adminUsername.equals(u.getUsername())) {
                                        System.out.println("Deleting user with admin email but different username...");
                                        userRepository.deleteById(u.getId());
                                }
                        });

                        // Create fresh admin user
                        System.out.println("Creating new admin account...");
                        User admin = new User();
                        admin.setUsername(adminUsername);
                        admin.setEmail(adminEmail);
                        String encodedPassword = passwordEncoder.encode(adminPassword);
                        admin.setPassword(encodedPassword);
                        admin.setRole(Role.ADMIN);
                        admin.setEnabled(true);

                        User savedAdmin = userRepository.save(admin);
                        System.out.println("ADMIN USER RESET: admin / admin123");
                        System.out.println("✓ Successfully created admin account:");
                        System.out.println("    Username: " + adminUsername);
                        System.out.println("    Password: " + adminPassword);
                        System.out.println("    Email: " + adminEmail);
                        System.out.println("    Role: " + savedAdmin.getRole());
                        System.out.println("    ID: " + savedAdmin.getId());

                        // Super Admin User (Read-only + Delete)
                        if (userRepository.findByUsername("superadmin").isEmpty()) {
                                User superAdmin = new User();
                                superAdmin.setUsername("superadmin");
                                superAdmin.setPassword(passwordEncoder.encode("admin123"));
                                superAdmin.setRole(User.Role.ADMIN);
                                superAdmin.setEmail("superadmin@vidyaloka.com");
                                superAdmin.setEnabled(true);
                                userRepository.save(superAdmin);
                                System.out.println("Super Admin user created: superadmin / admin123");
                        }

                        // Verify the user was saved and password is correct
                        userRepository.findByUsername(adminUsername).ifPresent(u -> {
                                boolean matches = passwordEncoder.matches(adminPassword, u.getPassword());
                                if (matches) {
                                        System.out.println(
                                                        "✓ Password verification successful - Admin account is ready!");
                                } else {
                                        System.err.println(
                                                        "  ERROR: Password verification failed! This indicates an encoding issue.");
                                }
                        });
                } catch (Exception e) {
                        System.err.println("ERROR: Failed to create admin user: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        private void createSuperAdminUser() {
                try {
                        String username = "kishore@eduu";
                        String password = "123456";
                        String email = "kishore@eduu"; // Using username as email since it looks like an email

                        userRepository.findByUsername(username).ifPresentOrElse(user -> {
                                System.out.println(
                                                "Super admin user " + username + " already exists. updating password.");
                                user.setPassword(passwordEncoder.encode(password));
                                user.setRole(Role.ADMIN);
                                userRepository.save(user);
                        }, () -> {
                                User user = new User();
                                user.setUsername(username);
                                user.setEmail(email);
                                user.setPassword(passwordEncoder.encode(password));
                                user.setRole(Role.ADMIN);
                                userRepository.save(user);
                                System.out.println("✓ Created super admin user: " + username);
                        });
                } catch (Exception e) {
                        System.err.println("ERROR: Failed to create super admin user: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        private void createDefaultInstitutionUsers() {
                try {
                        if (passwordEncoder == null) {
                                System.err.println("ERROR: PasswordEncoder is null! Cannot create institution users.");
                                return;
                        }

                        // Create IIT Delhi institution user
                        String iitDelhiUsername = "iitdelhi";
                        if (userRepository.findByUsername(iitDelhiUsername).isEmpty()) {
                                User iitDelhiUser = new User();
                                iitDelhiUser.setUsername(iitDelhiUsername);
                                iitDelhiUser.setEmail("admin@iitd.ac.in");
                                String iitDelhiPassword = "iitdelhi123";
                                iitDelhiUser.setPassword(passwordEncoder.encode(iitDelhiPassword));
                                iitDelhiUser.setRole(Role.INSTITUTION);
                                userRepository.save(iitDelhiUser);
                                System.out.println("✓ Created IIT Delhi institution user");
                                System.out.println("  Username: " + iitDelhiUsername);
                                System.out.println("  Password: " + iitDelhiPassword);
                                System.out.println("  Email: admin@iitd.ac.in");
                        } else {
                                System.out.println("IIT Delhi institution user already exists.");
                                // Ensure password is correct
                                userRepository.findByUsername(iitDelhiUsername).ifPresent(u -> {
                                        boolean passwordMatches = passwordEncoder.matches("iitdelhi123",
                                                        u.getPassword());
                                        if (!passwordMatches) {
                                                System.out.println("Updating IIT Delhi password to iitdelhi123...");
                                                u.setPassword(passwordEncoder.encode("iitdelhi123"));
                                                userRepository.save(u);
                                                System.out.println("✓ Updated IIT Delhi password");
                                        }
                                });
                        }

                        // Create IIT Bombay institution user
                        String iitBombayUsername = "iitbombay";
                        if (userRepository.findByUsername(iitBombayUsername).isEmpty()) {
                                User iitBombayUser = new User();
                                iitBombayUser.setUsername(iitBombayUsername);
                                iitBombayUser.setEmail("admin@iitb.ac.in");
                                String iitBombayPassword = "iitbombay123";
                                iitBombayUser.setPassword(passwordEncoder.encode(iitBombayPassword));
                                iitBombayUser.setRole(Role.INSTITUTION);
                                userRepository.save(iitBombayUser);
                                System.out.println("✓ Created IIT Bombay institution user");
                                System.out.println("  Username: " + iitBombayUsername);
                                System.out.println("  Password: " + iitBombayPassword);
                        } else {
                                // Ensure password is correct
                                userRepository.findByUsername(iitBombayUsername).ifPresent(u -> {
                                        boolean passwordMatches = passwordEncoder.matches("iitbombay123",
                                                        u.getPassword());
                                        if (!passwordMatches) {
                                                u.setPassword(passwordEncoder.encode("iitbombay123"));
                                                userRepository.save(u);
                                        }
                                });
                        }

                } catch (Exception e) {
                        System.err.println("ERROR: Failed to create institution users: " + e.getMessage());
                        e.printStackTrace();
                }
        }

        private void createPendingInstitutions() {
                try {
                        // 1. Pending School
                        String schoolUser = "dps_admin";
                        String schoolPass = "vidyaloka123";
                        if (userRepository.findByUsername(schoolUser).isEmpty()) {
                                User user = new User();
                                user.setUsername(schoolUser);
                                user.setEmail("admin@dpsdelhi.edu");
                                user.setPassword(passwordEncoder.encode(schoolPass));
                                user.setRole(Role.INSTITUTION);
                                user.setEnabled(false); // PENDING APPROVAL
                                User savedUser = userRepository.save(user);

                                Institution inst = new Institution();
                                inst.setName("Delhi Public School, R.K. Puram");
                                inst.setLocation("New Delhi");
                                inst.setDescription("One of the most prestigious schools in India.");
                                inst.setEstablishedYear(1972);
                                inst.setType(InstitutionType.SCHOOL);
                                inst.setGradeRange("1-12");
                                inst.setUser(savedUser);
                                inst.setIsVerified(false); // Unverified
                                inst.setMobileNumber("9876543210");
                                inst.setContactPerson("Principal DPS");
                                institutionRepository.save(inst);

                                System.out.println("✓ Created PENDING School: " + schoolUser + " / " + schoolPass);
                        }

                        // 2. Pending College
                        String collegeUser = "loyola_admin";
                        String collegePass = "vidyaloka123";
                        if (userRepository.findByUsername(collegeUser).isEmpty()) {
                                User user = new User();
                                user.setUsername(collegeUser);
                                user.setEmail("admin@loyolachennai.edu");
                                user.setPassword(passwordEncoder.encode(collegePass));
                                user.setRole(Role.INSTITUTION);
                                user.setEnabled(false); // PENDING APPROVAL
                                User savedUser = userRepository.save(user);

                                Institution inst = new Institution();
                                inst.setName("Loyola College");
                                inst.setLocation("Chennai, Tamil Nadu");
                                inst.setDescription("A premier Jesuit institution of higher education.");
                                inst.setEstablishedYear(1925);
                                inst.setType(InstitutionType.COLLEGE);
                                inst.setUser(savedUser);
                                inst.setIsVerified(false); // Unverified
                                inst.setMobileNumber("9123456780");
                                inst.setContactPerson("Rev. Fr. Principal");
                                institutionRepository.save(inst);

                                System.out.println("✓ Created PENDING College: " + collegeUser + " / " + collegePass);
                        }

                } catch (Exception e) {
                        System.err.println("Error creating pending institutions: " + e.getMessage());
                }
        }

        private void seedAdditionalInstitutions() {
                System.out.println("Seeding 15 additional institutions (5 Schools, 5 Colleges, 5 Institutes)...");

                // --- 5 SCHOOLS ---
                // 1. The Doon School (Board: ICSE)
                Institution doon = createDetailedInstitution(
                                "The Doon School", "Dehradun, Uttarakhand",
                                "A boys-only independent boarding school in Dehradun, Uttarakhand, India.",
                                1935, "https://www.doonschool.com", 4.9, InstitutionType.SCHOOL,
                                "ISA", "ICSE", "Boarding, Sports, Arts", null, null, null, 1500000, 500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=D+S&background=3F51B5&color=fff",
                                true, true, "Entrance Exam + Interview");
                doon.setBoard("ICSE");
                institutionRepository.save(doon);

                // 2. La Martiniere For Girls (Board: ICSE)
                Institution laMart = createDetailedInstitution(
                                "La Martiniere For Girls", "Kolkata, West Bengal",
                                "One of the most prestigious schools for girls in Kolkata.",
                                1836, "http://lamartiniere.co.in", 4.8, InstitutionType.SCHOOL,
                                "CISCE", "ICSE", "Library, Labs, Auditorium", null, null, null, 120000, 1500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=L+M&background=E91E63&color=fff",
                                true, false, "Admission Test");
                laMart.setBoard("ICSE");
                institutionRepository.save(laMart);

                // 3. Delhi Public School, R.K. Puram (Board: CBSE)
                Institution dps = createDetailedInstitution(
                                "Delhi Public School, R.K. Puram", "New Delhi",
                                "A co-educational day-cum-boarding school in New Delhi, India.",
                                1972, "https://dpsrkp.net", 4.7, InstitutionType.SCHOOL,
                                "CBSE", "CBSE", "Pool, Hostel, Smart Classes", null, null, null, 250000, 4000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=D+P&background=4CAF50&color=fff",
                                true, true, "Merit criteria");
                dps.setBoard("CBSE");
                institutionRepository.save(dps);

                // 4. St. Xavier's Collegiate School (Board: State Board)
                Institution stXaviers = createDetailedInstitution(
                                "St. Xavier's Collegiate School", "Kolkata, West Bengal",
                                "A private boys' school in Kolkata, West Bengal, India.",
                                1860, "http://www.sxcs.edu.in", 4.6, InstitutionType.SCHOOL,
                                "West Bengal Board", "State Board", "Sports, Labs", null, null, null, 80000, 2000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=S+X&background=607D8B&color=fff",
                                true, false, "Interview");
                stXaviers.setBoard("State Board");
                institutionRepository.save(stXaviers);

                // 5. Dhirubhai Ambani International School (Board: IB)
                Institution dais = createDetailedInstitution(
                                "Dhirubhai Ambani International School", "Mumbai, Maharashtra",
                                "A private co-educational LKG-12 dayschool in Mumbai, Maharashtra, India.",
                                2003, "https://www.dais.edu.in", 4.9, InstitutionType.SCHOOL,
                                "IB/IGCSE", "IB", "World Class Facilities", null, null, null, 800000, 1000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=D+A&background=9C27B0&color=fff",
                                true, true, "Application + Interview");
                dais.setBoard("IB");
                institutionRepository.save(dais);

                // --- 5 COLLEGES ---
                // 1. Loyola College (Arts/Science)
                createDetailedInstitution(
                                "Loyola College", "Chennai, Tamil Nadu",
                                "A Catholic Minority Institution. Loyola College is an autonomous college for men and women.",
                                1925, "https://www.loyolacollege.edu", 4.5, InstitutionType.COLLEGE,
                                "NAAC A++", "UGC", "Library, Church, Sports", 85.0, 10.0, 6.0, 25000, 3000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=L+C&background=FF5722&color=fff",
                                true, true, "Merit Based");

                // 2. St. Stephen's College
                createDetailedInstitution(
                                "St. Stephen's College", "Delhi",
                                "A constituent college of the University of Delhi. Known for arts and sciences.",
                                1881, "https://www.ststephens.edu", 4.7, InstitutionType.COLLEGE,
                                "NAAC A", "UGC", "Historical Campus, Library", 90.0, 12.0, 8.0, 40000, 1200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=S+S&background=795548&color=fff",
                                true, true, "CUET + Interview");

                // 3. Fergusson College
                createDetailedInstitution(
                                "Fergusson College", "Pune, Maharashtra",
                                "An autonomous public college offering courses in the streams of Arts and Science.",
                                1885, "https://www.fergusson.edu", 4.4, InstitutionType.COLLEGE,
                                "NAAC A", "UGC", "Amphitheatre, Labs", 75.0, 8.0, 5.0, 15000, 4000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=F+C&background=FB8C00&color=fff",
                                true, false, "Merit Based");

                // 4. Christ University (College level courses)
                createDetailedInstitution(
                                "Christ University (Bannerghatta)", "Bangalore, Karnataka",
                                "A deemed to be university known for its management and law programs.",
                                1969, "https://christuniversity.in", 4.6, InstitutionType.COLLEGE,
                                "NAAC A", "UGC", "Modern Campus, Hostels", 92.0, 15.0, 9.0, 300000, 5000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=C+U&background=0288D1&color=fff",
                                true, true, "Entrance Test + Interview");

                // 5. Presidency College
                createDetailedInstitution(
                                "Presidency College", "Chennai, Tamil Nadu",
                                "One of the oldest government arts colleges in India.",
                                1840, "https://www.presidencycollegechennai.ac.in", 4.2, InstitutionType.COLLEGE,
                                "NAAC B++", "UGC", "Heritage Building, Library", 60.0, 5.0, 3.0, 5000, 2000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=P+C&background=009688&color=fff",
                                true, false, "Merit Based");

                // --- 5 INSTITUTES (Vocational/Tech/Other) ---
                // 1. National Institute of Design (NID)
                createDetailedInstitution(
                                "National Institute of Design", "Ahmedabad, Gujarat",
                                "Internationally acclaimed as one of the finest educational and research institutions for Industrial, Communication, Textile and IT Integrated (Experiential) Design.",
                                1961, "http://www.nid.edu", 4.9, InstitutionType.INSTITUTE,
                                "INI", "Ministry of Commerce", "Studios, Workshops", 98.0, 20.0, 12.0, 400000, 400,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=N+I&background=333&color=fff",
                                true, true, "NID DAT");

                // 2. National Institute of Fashion Technology (NIFT)
                createDetailedInstitution(
                                "National Institute of Fashion Technology", "New Delhi",
                                "A pioneer in fashion education in India.",
                                1986, "https://nift.ac.in", 4.7, InstitutionType.INSTITUTE,
                                "Statutory Body", "Ministry of Textiles", "Labs, Ramp", 95.0, 12.0, 6.0, 250000, 800,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=N+F&background=E91E63&color=fff",
                                true, true, "NIFT Entrance");

                // 3. Indian Statistical Institute (ISI)
                createDetailedInstitution(
                                "Indian Statistical Institute", "Kolkata, West Bengal",
                                "An institution of national importance devoted to the research, teaching and application of statistics, natural sciences and social sciences.",
                                1931, "https://www.isical.ac.in", 4.8, InstitutionType.INSTITUTE,
                                "INI", "MOSPI", "Library, Guest House", 100.0, 25.0, 18.0, 0, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=I+S&background=FF9800&color=fff",
                                true, false, "ISI Admission Test");

                // 4. Tata Institute of Social Sciences (TISS)
                createDetailedInstitution(
                                "Tata Institute of Social Sciences", "Mumbai, Maharashtra",
                                "A multi-campus public research university in Mumbai, India.",
                                1936, "https://tiss.edu", 4.6, InstitutionType.INSTITUTE,
                                "NAAC A", "UGC", "Field Action Projects", 92.0, 20.0, 8.0, 100000, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=T+I&background=8BC34A&color=fff",
                                true, false, "TISSNET");

                // 5. Film and Television Institute of India (FTII)
                createDetailedInstitution(
                                "Film and Television Institute of India", "Pune, Maharashtra",
                                "An autonomous institute under the Ministry of Information and Broadcasting of the Government of India.",
                                1960, "http://www.ftii.ac.in", 4.7, InstitutionType.INSTITUTE,
                                "Society", "Ministry of I&B", "Studios, Theatres", 80.0, 10.0, 5.0, 150000, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=F+T&background=607D8B&color=fff",
                                true, true, "JET");
        }

        private void seedSpecificInstitutions() {
                System.out.println("Seeding specific institutions (Don Bosco School, Noble College)...");

                // 1. Don Bosco School (School)
                // 1. Don Bosco School (School)
                Institution donBosco = createDetailedInstitution(
                                "Don Bosco School", "New Delhi",
                                "A premier educational institution known for academic excellence.",
                                1970, "https://donbosco.in", 4.8, InstitutionType.SCHOOL,
                                "CBSE", "CBSE", "Labs, Library, Sports", null, null, null, 2000, 100,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=D+B&background=3F51B5&color=fff",
                                true, true, "Merit criteria");
                donBosco.setBoard("CBSE");
                institutionRepository.save(donBosco);

                // 2. Noble College (College)
                Institution noble = createDetailedInstitution(
                                "Noble College", "Mumbai",
                                "A leading college for higher education.",
                                1990, "https://noblecollege.edu", 4.5, InstitutionType.COLLEGE,
                                "NAAC A", "University of Mumbai", "Library, Labs, Auditorium", 85.0, 10.0, 6.0,
                                1500, 80,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://ui-avatars.com/api/?name=N+C&background=E91E63&color=fff",
                                true, true, "Entrance Test");
                institutionRepository.save(noble);

                System.out.println("✓ Seeded Don Bosco School and Noble College");
        }

        private void createInstitutions() {
                // IIT Bombay
                // IIT Bombay
                Institution iitb = createDetailedInstitution(
                                "Indian Institute of Technology Bombay",
                                "Mumbai, Maharashtra",
                                "IIT Bombay is one of the premier engineering institutes in India, known for its excellence in education and research. Established in 1958, it has consistently ranked among the top engineering colleges.",
                                1958,
                                "https://www.iitb.ac.in",
                                4.8,
                                InstitutionType.INSTITUTE,
                                "NAAC A++",
                                "AICTE, UGC",
                                "Library, Hostel, Sports Complex, Labs, Wi-Fi Campus",
                                95.0,
                                43.0,
                                18.5,
                                8500,
                                650,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true,
                                "Admission to B.Tech programs is based on JEE Advanced ranks. Candidates must first qualify JEE Main. For M.Tech, GATE score is required. Design programs accept CEED/UCEED scores. The counseling process is conducted by JoSAA (for UG) and COAP (for PG).");

                createCourse(iitb, "B.Tech Computer Science", "4 Years", 800000.0, "JEE Advanced Rank under 500",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "JEE Advanced");
                createCourse(iitb, "B.Tech Electrical Engineering", "4 Years", 800000.0, "JEE Advanced Rank under 2000",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "JEE Advanced");
                createCourse(iitb, "B.Tech Mechanical Engineering", "4 Years", 800000.0, "JEE Advanced Rank under 4000",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 150, "JEE Advanced");
                createCourse(iitb, "B.Tech Civil Engineering", "4 Years", 800000.0, "JEE Advanced Rank under 6000",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "JEE Advanced");
                createCourse(iitb, "M.Tech Artificial Intelligence", "2 Years", 300000.0, "GATE Score + Interview",
                                CourseCategory.ENGINEERING, DegreeLevel.PG, CourseMode.FULL_TIME, 50, "GATE");
                createCourse(iitb, "M.Tech Data Science", "2 Years", 300000.0, "GATE Score + Interview",
                                CourseCategory.ENGINEERING, DegreeLevel.PG, CourseMode.FULL_TIME, 40, "GATE");
                createCourse(iitb, "M.Des Interaction Design", "2 Years", 400000.0, "CEED Score + Portfolio",
                                CourseCategory.DESIGN, DegreeLevel.PG, CourseMode.FULL_TIME, 30, "CEED");
                createCourse(iitb, "MBA", "2 Years", 1200000.0, "CAT Score + GD/PI",
                                CourseCategory.MBA, DegreeLevel.PG, CourseMode.FULL_TIME, 60, "CAT");

                // IIT Delhi
                Institution iitd = createInstitution(
                                "Indian Institute of Technology Delhi",
                                "New Delhi",
                                "IIT Delhi is a premier engineering and technology institute offering undergraduate, postgraduate and doctoral programs. Known for cutting-edge research and innovation.",
                                1961,
                                "https://www.iitd.ac.in",
                                4.7,
                                InstitutionType.INSTITUTE,
                                "NAAC A++",
                                "AICTE, UGC",
                                "Central Library, Hostels, Sports Facilities, Research Labs",
                                94.0,
                                45.0,
                                19.0,
                                9000,
                                700,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);

                createCourse(iitd, "B.Tech Computer Science", "4 Years", 850000.0, "JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "JEE Advanced");
                createCourse(iitd, "B.Tech Electrical Engineering", "4 Years", 850000.0, "JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "JEE Advanced");
                createCourse(iitd, "B.Tech Chemical Engineering", "4 Years", 850000.0, "JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 80, "JEE Advanced");
                createCourse(iitd, "M.Tech Cyber Security", "2 Years", 350000.0, "GATE Score",
                                CourseCategory.ENGINEERING, DegreeLevel.PG, CourseMode.FULL_TIME, 40, "GATE");
                createCourse(iitd, "M.Sc Mathematics", "2 Years", 200000.0, "JAM Score",
                                CourseCategory.SCIENCE, DegreeLevel.PG, CourseMode.FULL_TIME, 50, "JAM");
                createCourse(iitd, "PhD Computer Science", "5 Years", 0.0, "NET/GATE + Interview",
                                CourseCategory.ENGINEERING, DegreeLevel.DOCTORATE, CourseMode.FULL_TIME, 20,
                                "NET/GATE");

                // Delhi University
                Institution du = createInstitution(
                                "Delhi University",
                                "New Delhi",
                                "A premier central university offering diverse undergraduate and postgraduate courses across arts, science, and commerce streams.",
                                1922,
                                "http://du.ac.in",
                                4.5,
                                InstitutionType.UNIVERSITY,
                                "NAAC A+",
                                "UGC",
                                "Multiple Colleges, Libraries, Sports Complexes",
                                85.0,
                                12.0,
                                6.5,
                                132000,
                                9000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                false);

                createCourse(du, "B.Com (Hons)", "3 Years", 50000.0, "Class 12th with 90%+",
                                CourseCategory.COMMERCE, DegreeLevel.UG, CourseMode.FULL_TIME, 500, "CUET");
                createCourse(du, "B.A. Economics", "3 Years", 45000.0, "Class 12th with 85%+",
                                CourseCategory.ARTS, DegreeLevel.UG, CourseMode.FULL_TIME, 300, "CUET");
                createCourse(du, "B.Sc Physics (Hons)", "3 Years", 55000.0, "Class 12th Science Stream",
                                CourseCategory.SCIENCE, DegreeLevel.UG, CourseMode.FULL_TIME, 200, "CUET");
                createCourse(du, "B.Sc Computer Science", "3 Years", 60000.0, "Class 12th + Math",
                                CourseCategory.COMPUTER_SCIENCE, DegreeLevel.UG, CourseMode.FULL_TIME, 150, "CUET");
                createCourse(du, "M.A. English", "2 Years", 30000.0, "B.A. Degree",
                                CourseCategory.ARTS, DegreeLevel.PG, CourseMode.FULL_TIME, 100, "DUET");
                createCourse(du, "LL.B", "3 Years", 40000.0, "Graduation",
                                CourseCategory.LAW, DegreeLevel.UG, CourseMode.FULL_TIME, 300, "DU LLB Entrance");

                // AIIMS Delhi
                Institution aiims = createInstitution(
                                "All India Institute of Medical Sciences Delhi",
                                "New Delhi",
                                "AIIMS Delhi is India's premier medical institute, offering world-class medical education and healthcare services.",
                                1956,
                                "https://www.aiims.edu",
                                4.9,
                                InstitutionType.INSTITUTE,
                                "NAAC A++",
                                "Medical Council of India",
                                "Hospital, Research Centers, Hostels, Library",
                                98.0,
                                25.0,
                                15.0,
                                3000,
                                2500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);

                createCourse(aiims, "MBBS", "5.5 Years", 5000.0, "NEET UG Top Ranks",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "NEET UG");
                createCourse(aiims, "B.Sc Nursing", "4 Years", 4000.0, "AIIMS Nursing Entrance",
                                CourseCategory.NURSING, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "AIIMS Entrance");
                createCourse(aiims, "MD General Medicine", "3 Years", 3000.0, "NEET PG / INI-CET",
                                CourseCategory.MEDICAL, DegreeLevel.PG, CourseMode.FULL_TIME, 50, "INI-CET");
                createCourse(aiims, "MS General Surgery", "3 Years", 3000.0, "NEET PG / INI-CET",
                                CourseCategory.MEDICAL, DegreeLevel.PG, CourseMode.FULL_TIME, 40, "INI-CET");

                // IIM Ahmedabad
                Institution iima = createInstitution(
                                "Indian Institute of Management Ahmedabad",
                                "Ahmedabad, Gujarat",
                                "IIM Ahmedabad is India's top business school, known for its rigorous MBA program and exceptional placement records.",
                                1961,
                                "https://www.iima.ac.in",
                                4.8,
                                InstitutionType.INSTITUTE,
                                "NAAC A++",
                                "AICTE",
                                "Library, Hostels, Sports Complex, Auditorium",
                                100.0,
                                70.0,
                                33.0,
                                1200,
                                180,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);

                createCourse(iima, "MBA (PGPM)", "2 Years", 2500000.0, "CAT 99+ Percentile",
                                CourseCategory.MBA, DegreeLevel.PG, CourseMode.FULL_TIME, 395, "CAT");
                createCourse(iima, "MBA-Px (Executive)", "1 Year", 3000000.0, "GMAT + Work Ex",
                                CourseCategory.MBA, DegreeLevel.PG, CourseMode.FULL_TIME, 140, "GMAT");
                createCourse(iima, "PhD (FPM)", "4 Years", 0.0, "CAT/GMAT/GRE/GATE",
                                CourseCategory.MBA, DegreeLevel.DOCTORATE, CourseMode.FULL_TIME, 20, "CAT/GMAT");
                createCourse(iima, "ePGD in Advanced Business Analytics", "16 Months", 1200000.0,
                                "Aptitude Test + Interview",
                                CourseCategory.DATA_SCIENCE, DegreeLevel.PG_DIPLOMA, CourseMode.ONLINE, 60,
                                "Aptitude Test");

                // Additional Colleges
                createMoreInstitutions();

                // Create Nursery Schools
                createNurserySchools();

                // Create ALL education level institutions
                createPrimarySchools();
                createMiddleSchools();
                createSecondarySchools();
                createHigherSecondarySchools();
                createVocationalInstitutes();
                createITIs();
                createPolytechnics();
                createAdditionalUniversities();

                // Add ALL comprehensive courses for study and business
                addAllEngineeringCourses();
                addAllBusinessCourses();
                addAllMedicalCourses();
                addAllArtsCourses();
                addAllScienceCourses();
                addAllCommerceCourses();
                addAllProfessionalCourses();
                addAllSkillDevelopmentCourses();
                addAllCertificationCourses();
                addAllOnlineAndDistanceCourses();

                System.out.println("✓ Created institutions and courses");
        }

        private void seedSchoolStats() {
                try {
                        String schoolName = "Kendriya Vidyalaya, IIT Bombay";
                        Institution kvBy = institutionRepository.findByName(schoolName).orElseGet(() -> {
                                return createInstitution(
                                                schoolName,
                                                "Powai, Mumbai",
                                                "Premier central government school located within IIT Bombay campus.",
                                                1964,
                                                "https://kviitpowai.edu.in",
                                                4.6,
                                                InstitutionType.HIGHER_SECONDARY_SCHOOL,
                                                "CBSE",
                                                "KVS",
                                                "Labs, Library, Playground, Auditorium",
                                                null, null, null, // No placements
                                                1200,
                                                60,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true,
                                                true);
                        });

                        if (schoolRepository.findByInstitutionId(kvBy.getId()).isEmpty()) {
                                School school = new School();
                                school.setInstitution(kvBy);
                                school.setClass10PerfectScorers(25);
                                school.setClass10TopScore("498/500");
                                school.setStudentsSelectedInJeeMains(45);
                                school.setStudentsSelectedInEamcet(12); // Less relevant for Mumbai but just for demo
                                school.setStudentsSelectedInNeet(30);
                                schoolRepository.save(school);
                                System.out.println("✓ Seeded School Stats for: " + schoolName);
                        }
                } catch (Exception e) {
                        System.err.println("Error seeding school stats: " + e.getMessage());
                }
        }

        private void createMoreInstitutions() {
                // New Horizon College
                Institution nhce = createInstitution(
                                "New Horizon College of Engineering",
                                "Bangalore, Karnataka",
                                "Top Engineering College in Bangalore with excellent placement records and industry partnerships.",
                                2005,
                                "https://www.newhorizonindia.edu",
                                4.3,
                                InstitutionType.COLLEGE,
                                "NAAC A",
                                "AICTE, VTU",
                                "Library, Labs, Hostel, Sports, Wi-Fi",
                                88.0,
                                43.0,
                                12.5,
                                5000,
                                350,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);
                createCourse(nhce, "B.Tech Computer Science", "4 Years", 650000.0, "JEE Main / KCET",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 180, "JEE Main/KCET");

                // Christ University
                Institution christ = createInstitution(
                                "Christ University",
                                "Bangalore, Karnataka",
                                "Premier deemed university offering diverse programs in arts, science, commerce, management, and law.",
                                1969,
                                "https://christuniversity.in",
                                4.4,
                                InstitutionType.DEEMED_UNIVERSITY,
                                "NAAC A+",
                                "UGC",
                                "Multiple Campuses, Libraries, Sports, Cultural Centers",
                                90.0,
                                18.0,
                                9.5,
                                20000,
                                1200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                false);
                createCourse(christ, "BBA", "3 Years", 350000.0, "Class 12th + Entrance Test",
                                CourseCategory.COMMERCE, DegreeLevel.UG, CourseMode.FULL_TIME, 240, "Christ Entrance");

                // VIT Vellore
                Institution vit = createInstitution(
                                "Vellore Institute of Technology",
                                "Vellore, Tamil Nadu",
                                "Leading private engineering university with strong industry connections and research focus.",
                                1984,
                                "https://vit.ac.in",
                                4.5,
                                InstitutionType.DEEMED_UNIVERSITY,
                                "NAAC A++",
                                "AICTE, UGC",
                                "Modern Campus, Labs, Hostels, Sports Complex",
                                92.0,
                                40.0,
                                15.0,
                                35000,
                                2000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);
                createCourse(vit, "B.Tech CSE with Specialization", "4 Years", 780000.0, "VITEEE Entrance",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 600, "VITEEE");

                // More institutions...
                createInstitution("Amity University", "Noida, Uttar Pradesh",
                                "Large private university offering 300+ programs across various disciplines.",
                                2005, "https://www.amity.edu", 4.2, InstitutionType.UNIVERSITY, "NAAC A+", "UGC, AICTE",
                                "Multiple Campuses, Modern Infrastructure", 85.0, 25.0, 10.0, 30000, 2500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                false);

                createInstitution("Lovely Professional University", "Jalandhar, Punjab",
                                "India's largest private university with diverse programs and strong placement support.",
                                2005, "https://www.lpu.in", 4.1, InstitutionType.UNIVERSITY, "NAAC A+", "UGC, AICTE",
                                "600+ Acre Campus, Modern Facilities", 87.0, 42.0, 12.0, 30000, 3000,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                false);
        }

        private void createExams() {
                // JEE Main
                createExam(
                                "JEE Main",
                                "Joint Entrance Examination Main is a national level entrance exam for admission to engineering colleges in India.",
                                LocalDate.of(2026, 4, 15),
                                LocalDate.of(2026, 2, 1),
                                LocalDate.of(2026, 3, 15),
                                "Class 12th with Physics, Chemistry, Mathematics",
                                "Physics, Chemistry, Mathematics",
                                "Computer-based test with MCQs and numerical questions",
                                "https://jeemain.nta.nic.in",
                                "National Testing Agency (NTA)",
                                ExamLevel.NATIONAL,
                                ExamCategory.ENGINEERING);

                // NEET UG
                createExam(
                                "NEET UG",
                                "National Eligibility cum Entrance Test for admission to MBBS, BDS and other medical courses.",
                                LocalDate.of(2026, 5, 5),
                                LocalDate.of(2026, 2, 15),
                                LocalDate.of(2026, 4, 10),
                                "Class 12th with Physics, Chemistry, Biology",
                                "Physics, Chemistry, Biology (Botany & Zoology)",
                                "Pen and paper based test with 180 MCQs",
                                "https://neet.nta.nic.in",
                                "National Testing Agency (NTA)",
                                ExamLevel.NATIONAL,
                                ExamCategory.MEDICAL);

                // CAT
                createExam(
                                "CAT",
                                "Common Admission Test for admission to MBA programs at IIMs and other top B-schools.",
                                LocalDate.of(2025, 11, 24),
                                LocalDate.of(2025, 8, 1),
                                LocalDate.of(2025, 9, 20),
                                "Bachelor's degree with 50% marks",
                                "Verbal Ability, Data Interpretation, Quantitative Aptitude",
                                "Computer-based test with 66 questions in 120 minutes",
                                "https://iimcat.ac.in",
                                "IIMs",
                                ExamLevel.NATIONAL,
                                ExamCategory.MBA);

                // CLAT
                createExam(
                                "CLAT",
                                "Common Law Admission Test for admission to undergraduate and postgraduate law programs.",
                                LocalDate.of(2025, 12, 1),
                                LocalDate.of(2025, 7, 15),
                                LocalDate.of(2025, 10, 31),
                                "Class 12th for UG, LLB for PG",
                                "English, Current Affairs, Legal Reasoning, Logical Reasoning, Quantitative Techniques",
                                "Computer-based test with 120 MCQs",
                                "https://consortiumofnlus.ac.in",
                                "Consortium of National Law Universities",
                                ExamLevel.NATIONAL,
                                ExamCategory.LAW);

                // GATE
                createExam(
                                "GATE",
                                "Graduate Aptitude Test in Engineering for admission to M.Tech and PSU recruitment.",
                                LocalDate.of(2026, 2, 1),
                                LocalDate.of(2025, 9, 1),
                                LocalDate.of(2025, 10, 15),
                                "Bachelor's degree in Engineering/Technology",
                                "General Aptitude + Subject Specific",
                                "Computer-based test",
                                "https://gate.iitk.ac.in",
                                "IITs",
                                ExamLevel.NATIONAL,
                                ExamCategory.ENGINEERING);

                // BITSAT
                createExam(
                                "BITSAT",
                                "Birla Institute of Technology and Science Admission Test for pilani, goa and hyderabad campuses.",
                                LocalDate.of(2026, 5, 20),
                                LocalDate.of(2026, 1, 15),
                                LocalDate.of(2026, 4, 10),
                                "Class 12th with PCM",
                                "Physics, Chemistry, English, Logical Reasoning, Maths",
                                "Computer-based test",
                                "https://bitsadmission.com",
                                "BITS Pilani",
                                ExamLevel.UNIVERSITY,
                                ExamCategory.ENGINEERING);

                // VITEEE
                createExam(
                                "VITEEE",
                                "VIT Engineering Entrance Examination for admission to VIT campuses.",
                                LocalDate.of(2026, 4, 19),
                                LocalDate.of(2025, 11, 1),
                                LocalDate.of(2026, 3, 30),
                                "Class 12th with PCM/PCB",
                                "Physics, Chemistry, Maths/Biology, English, Aptitude",
                                "Computer-based test",
                                "https://vit.ac.in",
                                "VIT University",
                                ExamLevel.UNIVERSITY,
                                ExamCategory.ENGINEERING);

                // UPSC CSE (Civil Services)
                createExam(
                                "UPSC CSE",
                                "Civil Services Examination for recruitment to IAS, IPS, IFS and other central services.",
                                LocalDate.of(2026, 5, 26),
                                LocalDate.of(2026, 2, 1),
                                LocalDate.of(2026, 3, 5),
                                "Bachelor's degree in any discipline",
                                "General Studies, CSAT",
                                "Pen and paper based test",
                                "https://upsc.gov.in",
                                "Union Public Service Commission",
                                ExamLevel.NATIONAL,
                                ExamCategory.COMPETITIVE);

                // SSC CGL
                createExam(
                                "SSC CGL",
                                "Staff Selection Commission - Combined Graduate Level Examination.",
                                LocalDate.of(2026, 6, 15),
                                LocalDate.of(2026, 3, 1),
                                LocalDate.of(2026, 4, 1),
                                "Bachelor's degree",
                                "General Intelligence, Awareness, Quantitative Aptitude, English",
                                "Computer-based test",
                                "https://ssc.nic.in",
                                "Staff Selection Commission",
                                ExamLevel.NATIONAL,
                                ExamCategory.COMPETITIVE);

                // IBPS PO
                createExam(
                                "IBPS PO",
                                "Institute of Banking Personnel Selection Probationary Officer Exam.",
                                LocalDate.of(2026, 9, 23),
                                LocalDate.of(2026, 8, 1),
                                LocalDate.of(2026, 8, 22),
                                "Bachelor's degree",
                                "English, Quantitative Aptitude, Reasoning Ability",
                                "Computer-based test",
                                "https://ibps.in",
                                "IBPS",
                                ExamLevel.NATIONAL,
                                ExamCategory.COMPETITIVE);

                // XAT
                createExam(
                                "XAT",
                                "Xavier Aptitude Test for admission to XLRI and other top B-schools.",
                                LocalDate.of(2026, 1, 4),
                                LocalDate.of(2025, 7, 15),
                                LocalDate.of(2025, 11, 30),
                                "Bachelor's degree",
                                "Verbal & Logical Ability, Decision Making, QA & DI, GK",
                                "Computer-based test",
                                "https://xatonline.in",
                                "XLRI Jamshedpur",
                                ExamLevel.NATIONAL,
                                ExamCategory.MBA);

                // NMAT
                createExam(
                                "NMAT",
                                "NMIMS Management Aptitude Test for admission to NMIMS and other B-schools.",
                                LocalDate.of(2025, 10, 10),
                                LocalDate.of(2025, 8, 1),
                                LocalDate.of(2025, 10, 15),
                                "Bachelor's degree",
                                "Language Skills, Quantitative Skills, Logical Reasoning",
                                "Computer-based test",
                                "https://nmat.org",
                                "GMAC",
                                ExamLevel.NATIONAL,
                                ExamCategory.MBA);

                // SNAP
                createExam(
                                "SNAP",
                                "Symbiosis National Aptitude Test for admission to Symbiosis institutes.",
                                LocalDate.of(2025, 12, 10),
                                LocalDate.of(2025, 8, 23),
                                LocalDate.of(2025, 11, 23),
                                "Bachelor's degree",
                                "General English, QA, DI & DS, Analytical & Logical Reasoning",
                                "Computer-based test",
                                "https://snaptest.org",
                                "Symbiosis International University",
                                ExamLevel.NATIONAL,
                                ExamCategory.MBA);

                // CUET
                createExam(
                                "CUET",
                                "Common University Entrance Test for admission to central universities.",
                                LocalDate.of(2026, 5, 15),
                                LocalDate.of(2026, 2, 15),
                                LocalDate.of(2026, 4, 15),
                                "Class 12th",
                                "Domain-specific subjects, General Test",
                                "Computer-based test",
                                "https://cuet.nta.nic.in",
                                "National Testing Agency",
                                ExamLevel.NATIONAL,
                                ExamCategory.GENERAL);

                // Nursery Admission Tests (for some premium schools)
                createExam(
                                "Nursery Admission Test",
                                "Entrance test for admission to nursery classes in premium schools. Tests basic cognitive and motor skills.",
                                LocalDate.of(2026, 1, 15),
                                LocalDate.of(2025, 11, 1),
                                LocalDate.of(2025, 12, 31),
                                "Age 2.5 - 3.5 years",
                                "Basic cognitive skills, motor skills, interaction",
                                "Interactive session with child and parents",
                                "https://www.schooladmissions.com",
                                "Individual Schools",
                                ExamLevel.STATE,
                                ExamCategory.NURSERY);

                // Primary School Exams
                createExam("Primary School Admission Test",
                                "Entrance test for admission to primary classes (1-5).",
                                LocalDate.of(2026, 3, 1), LocalDate.of(2026, 1, 1), LocalDate.of(2026, 2, 15),
                                "Age 5-6 years, Completion of pre-primary",
                                "Basic numeracy, language skills, cognitive ability",
                                "Written and oral test",
                                "https://www.schooladmissions.com",
                                "Individual Schools/Boards",
                                ExamLevel.SCHOOL, ExamCategory.PRIMARY);

                // Board Exams
                createExam("CBSE Class 10 Board Exam",
                                "Central Board of Secondary Education Class 10 board examination.",
                                LocalDate.of(2026, 3, 1), LocalDate.of(2025, 9, 1), LocalDate.of(2025, 11, 30),
                                "Class 10 students registered with CBSE",
                                "Mathematics, Science, Social Science, English, Hindi",
                                "Theory and Practical examinations",
                                "https://www.cbse.gov.in",
                                "CBSE",
                                ExamLevel.NATIONAL, ExamCategory.BOARD);

                createExam("CBSE Class 12 Board Exam",
                                "Central Board of Secondary Education Class 12 board examination.",
                                LocalDate.of(2026, 3, 1), LocalDate.of(2025, 9, 1), LocalDate.of(2025, 11, 30),
                                "Class 12 students registered with CBSE",
                                "Subject-specific based on stream",
                                "Theory and Practical examinations",
                                "https://www.cbse.gov.in",
                                "CBSE",
                                ExamLevel.NATIONAL, ExamCategory.BOARD);

                createExam("ICSE Class 10 Board Exam",
                                "Indian Certificate of Secondary Education Class 10 examination.",
                                LocalDate.of(2026, 2, 20), LocalDate.of(2025, 8, 1), LocalDate.of(2025, 11, 15),
                                "Class 10 students registered with CISCE",
                                "English, Second Language, Mathematics, Science, Social Studies",
                                "Theory and Internal Assessment",
                                "https://www.cisce.org",
                                "CISCE",
                                ExamLevel.NATIONAL, ExamCategory.BOARD);

                createExam("ICSE Class 12 Board Exam",
                                "Indian Certificate of Secondary Education Class 12 examination.",
                                LocalDate.of(2026, 2, 20), LocalDate.of(2025, 8, 1), LocalDate.of(2025, 11, 15),
                                "Class 12 students registered with CISCE",
                                "Subject-specific based on stream",
                                "Theory and Internal Assessment",
                                "https://www.cisce.org",
                                "CISCE",
                                ExamLevel.NATIONAL, ExamCategory.BOARD);

                // Vocational Exams
                createExam("NCVT ITI Entrance",
                                "National Council for Vocational Training ITI entrance examination.",
                                LocalDate.of(2026, 6, 15), LocalDate.of(2026, 3, 1), LocalDate.of(2026, 5, 15),
                                "Class 8/10/12 pass depending on trade",
                                "General knowledge, Mathematics, Science",
                                "Objective type questions",
                                "https://www.ncvtmis.gov.in",
                                "NCVT",
                                ExamLevel.NATIONAL, ExamCategory.VOCATIONAL);

                // Additional Entrance Exams
                createExam("NATA",
                                "National Aptitude Test in Architecture for admission to architecture programs.",
                                LocalDate.of(2026, 4, 1), LocalDate.of(2026, 1, 1), LocalDate.of(2026, 3, 15),
                                "Class 12th with Mathematics",
                                "Mathematics, General Aptitude, Drawing",
                                "Drawing test and MCQ",
                                "https://www.nata.in",
                                "Council of Architecture",
                                ExamLevel.NATIONAL, ExamCategory.ARCHITECTURE);

                createExam("NID Entrance",
                                "National Institute of Design entrance examination.",
                                LocalDate.of(2026, 1, 15), LocalDate.of(2025, 10, 1), LocalDate.of(2025, 11, 30),
                                "Class 12th pass",
                                "Design aptitude, Drawing, Creativity",
                                "Written test and Studio test",
                                "https://www.nid.edu",
                                "NID",
                                ExamLevel.NATIONAL, ExamCategory.DESIGN);

                createExam("NEET PG",
                                "National Eligibility cum Entrance Test for Postgraduate medical courses.",
                                LocalDate.of(2026, 3, 5), LocalDate.of(2025, 11, 1), LocalDate.of(2026, 1, 15),
                                "MBBS degree recognized by NMC",
                                "Medical subjects from MBBS curriculum",
                                "Computer-based test with MCQs",
                                "https://www.nbe.edu.in",
                                "National Board of Examinations",
                                ExamLevel.NATIONAL, ExamCategory.MEDICAL);

                createExam("XAT",
                                "Xavier Aptitude Test for admission to management programs.",
                                LocalDate.of(2026, 1, 5), LocalDate.of(2025, 8, 15), LocalDate.of(2025, 11, 30),
                                "Bachelor's degree with 50% marks",
                                "Verbal Ability, Decision Making, Quantitative Ability, General Awareness",
                                "Computer-based test",
                                "https://www.xlri.ac.in",
                                "XLRI Jamshedpur",
                                ExamLevel.NATIONAL, ExamCategory.MBA);

                createExam("AILET",
                                "All India Law Entrance Test for admission to National Law Universities.",
                                LocalDate.of(2026, 5, 5), LocalDate.of(2026, 1, 1), LocalDate.of(2026, 4, 15),
                                "Class 12th for UG, LLB for PG",
                                "English, Current Affairs, Reasoning, Legal Aptitude",
                                "Computer-based test",
                                "https://nludelhi.ac.in",
                                "NLU Delhi",
                                ExamLevel.NATIONAL, ExamCategory.LAW);

                System.out.println("✓ Created exams");
        }

        private void createRankings() {
                var institutions = institutionRepository.findAll();
                int year = 2025;

                if (!institutions.isEmpty()) {
                        int rank = 1;
                        for (Institution inst : institutions) {
                                if (rank <= 10) {
                                        createRanking(inst, rank, year, RankingCategory.OVERALL, "NIRF", 85.0 - rank);

                                        if (inst.getName().contains("IIT") || inst.getName().contains("Engineering")) {
                                                createRanking(inst, rank, year, RankingCategory.ENGINEERING, "NIRF",
                                                                90.0 - rank);
                                        }
                                        if (inst.getName().contains("IIM") || inst.getName().contains("Management")) {
                                                createRanking(inst, rank, year, RankingCategory.MBA, "NIRF",
                                                                88.0 - rank);
                                        }
                                        if (inst.getName().contains("AIIMS") || inst.getName().contains("Medical")) {
                                                createRanking(inst, rank, year, RankingCategory.MEDICAL, "NIRF",
                                                                95.0 - rank);
                                        }
                                }
                                rank++;
                        }
                }

                System.out.println("✓ Created rankings");
        }

        private void createArticles() {
                // Exam News
                createArticle(
                                "JEE Main 2026 Registration Starts - Apply Now",
                                "The National Testing Agency (NTA) has announced the registration dates for JEE Main 2026. Students can apply online from February 1 to March 15, 2026. The exam will be conducted in April 2026. Important changes include updated syllabus and new exam centers across India.",
                                "JEE Main 2026 registration has begun. Check important dates, eligibility, and application process.",
                                "NTA Team",
                                LocalDateTime.now().minusDays(2),
                                ArticleCategory.EXAM_NEWS,
                                "JEE Main, Engineering, Admissions",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "NEET UG 2026: Important Dates and Exam Pattern",
                                "Complete guide to NEET UG 2026 including exam dates, pattern, syllabus, and preparation tips. The exam is scheduled for May 5, 2026. The pattern remains the same with 180 MCQs from Physics, Chemistry, and Biology.",
                                "Everything you need to know about NEET UG 2026 exam.",
                                "Medical Desk",
                                LocalDateTime.now().minusDays(5),
                                ArticleCategory.EXAM_NEWS,
                                "NEET, Medical, MBBS",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "CAT 2025 Result Declared - Check Percentile and Scorecard",
                                "IIMs have released CAT 2025 results. Candidates can download their scorecards from the official website. This year saw increased competition with over 2.5 lakh candidates appearing for the exam.",
                                "CAT 2025 results are out. Check how to download scorecard.",
                                "MBA Desk",
                                LocalDateTime.now().minusDays(1),
                                ArticleCategory.EXAM_NEWS,
                                "CAT, MBA, Results",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // Current Affairs - National
                createArticle(
                                "India's New Education Policy 2025: Major Changes and Impact on Students",
                                "The National Education Policy (NEP) 2025 brings significant changes including flexible degree programs, multiple entry-exit points, and emphasis on vocational training. Students can now pursue a 4-year degree with multiple exit options and credit transfer facilities.",
                                "Understanding NEP 2025 and how it affects your education journey.",
                                "Education Reporter",
                                LocalDateTime.now().minusDays(3),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "NEP, Education Policy, India",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Government Announces 10,000 New Scholarships for Meritorious Students",
                                "The Ministry of Education has announced 10,000 new scholarships worth ₹50,000 each for meritorious students from economically weaker sections. Applications open from next month.",
                                "New scholarship opportunities for deserving students across India.",
                                "Scholarship Desk",
                                LocalDateTime.now().minusDays(4),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Scholarship, Government, Students",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Digital India Initiative: Free Laptops for 1 Lakh Students",
                                "Under the Digital India initiative, the government will provide free laptops to 1 lakh meritorious students from rural areas. This initiative aims to bridge the digital divide.",
                                "Digital empowerment for students through free laptop distribution.",
                                "Tech Reporter",
                                LocalDateTime.now().minusDays(6),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Digital India, Technology, Government",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "India Launches First AI-Based Learning Platform for Students",
                                "The government has launched an AI-powered learning platform that provides personalized study materials and adaptive learning paths for students preparing for competitive exams.",
                                "Revolutionary AI platform to enhance student learning experience.",
                                "Education Tech",
                                LocalDateTime.now().minusDays(7),
                                ArticleCategory.TECHNOLOGY_NEWS,
                                "AI, Education Technology, Learning",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // Education News
                createArticle(
                                "Top 10 Engineering Colleges in India 2025 - NIRF Rankings Released",
                                "The Ministry of Education has released NIRF rankings 2025. IIT Madras retains top position, followed by IIT Delhi and IIT Bombay. Check complete rankings and admission cutoffs.",
                                "Discover the top engineering colleges in India for 2025 based on NIRF rankings.",
                                "Rankings Team",
                                LocalDateTime.now().minusDays(10),
                                ArticleCategory.EDUCATION_NEWS,
                                "Engineering, Rankings, Colleges, NIRF",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Delhi University Announces 5 New Courses for 2026 Admissions",
                                "Delhi University has announced 5 new innovative courses including Data Science, Artificial Intelligence, Cyber Security, Digital Marketing, and Environmental Science starting from academic year 2026-27.",
                                "New course offerings at Delhi University for 2026 admissions.",
                                "DU Admissions",
                                LocalDateTime.now().minusDays(8),
                                ArticleCategory.EDUCATION_NEWS,
                                "Delhi University, New Courses, Admissions",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "IITs to Increase Seats by 20% from 2026 Academic Year",
                                "All IITs will increase their undergraduate seats by 20% starting from 2026. This will create additional 5,000+ seats across all IITs, giving more opportunities to engineering aspirants.",
                                "More seats available at IITs from next academic year.",
                                "IIT Council",
                                LocalDateTime.now().minusDays(9),
                                ArticleCategory.EDUCATION_NEWS,
                                "IIT, Admissions, Seats",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Online Learning Platform Crosses 1 Crore Student Registrations",
                                "India's largest online learning platform has crossed 1 crore student registrations, highlighting the growing trend of digital education in the country.",
                                "Milestone achievement in online education sector.",
                                "EdTech Reporter",
                                LocalDateTime.now().minusDays(11),
                                ArticleCategory.TECHNOLOGY_NEWS,
                                "Online Learning, EdTech, Digital Education",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // Current Affairs - International
                createArticle(
                                "Indian Students Abroad: USA Remains Top Destination for Higher Education",
                                "Latest data shows USA continues to be the preferred destination for Indian students, with over 2.5 lakh students enrolled in 2024. Followed by UK, Canada, and Australia.",
                                "Understanding trends in Indian students studying abroad.",
                                "International Desk",
                                LocalDateTime.now().minusDays(12),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Study Abroad, USA, International Education",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Global Education Summit 2025: Focus on Skill Development",
                                "The Global Education Summit 2025 emphasized the importance of skill-based education and industry-academia collaboration. India participated actively in discussions on future-ready education.",
                                "Key takeaways from Global Education Summit 2025.",
                                "Global News",
                                LocalDateTime.now().minusDays(13),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Education Summit, Skills, Global",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // Success Stories & Tips
                createArticle(
                                "Success Story: How a Rural Student Cracked JEE Advanced with Rank 47",
                                "Inspiring story of Rajesh Kumar from a small village in Bihar who secured rank 47 in JEE Advanced 2025 despite limited resources. His journey and preparation strategy.",
                                "Motivational success story of a JEE Advanced topper.",
                                "Success Stories",
                                LocalDateTime.now().minusDays(14),
                                ArticleCategory.CAREER_GUIDANCE,
                                "Success Story, JEE Advanced, Motivation",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Time Management Tips for Competitive Exam Preparation",
                                "Expert tips on managing time effectively during competitive exam preparation. Learn how to balance study schedule, revision, and breaks for maximum productivity.",
                                "Essential time management strategies for exam success.",
                                "Study Tips",
                                LocalDateTime.now().minusDays(15),
                                ArticleCategory.CAREER_GUIDANCE,
                                "Study Tips, Time Management, Exam Preparation",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Career Options After 12th Science - Complete Guide 2025",
                                "Comprehensive guide covering all career options after 12th Science including Engineering, Medical, Research, Defense, and emerging fields. Detailed information on courses, exams, and career prospects.",
                                "Complete guide to career options for 12th science students.",
                                "Career Counselor",
                                LocalDateTime.now().minusDays(16),
                                ArticleCategory.CAREER_GUIDANCE,
                                "Career, Science, 12th, Guidance",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "How to Prepare for JEE Advanced 2026: Complete Strategy",
                                "Expert tips and strategies for JEE Advanced preparation including study plan, important topics, time management, and common mistakes to avoid. Preparation timeline from now until exam.",
                                "Complete preparation guide for JEE Advanced 2026.",
                                "Expert Panel",
                                LocalDateTime.now().minusDays(17),
                                ArticleCategory.EXAM_NEWS,
                                "JEE Advanced, Preparation, Tips, Strategy",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // Technology News
                createArticle(
                                "AI and Machine Learning Courses Now Mandatory in Top Engineering Colleges",
                                "Leading engineering colleges have made AI and Machine Learning courses mandatory in their curriculum. This reflects the industry demand for AI-skilled professionals.",
                                "AI education becomes integral part of engineering curriculum.",
                                "Tech Education",
                                LocalDateTime.now().minusDays(18),
                                ArticleCategory.TECHNOLOGY_NEWS,
                                "AI, Machine Learning, Engineering Education",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Blockchain Technology: New Career Opportunity for Tech Students",
                                "Blockchain technology is creating new career opportunities. Many universities are starting specialized courses in blockchain, cryptocurrency, and Web3 technologies.",
                                "Exploring blockchain as a career option for tech students.",
                                "Technology Desk",
                                LocalDateTime.now().minusDays(19),
                                ArticleCategory.TECHNOLOGY_NEWS,
                                "Blockchain, Technology, Career",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // More Current Affairs
                createArticle(
                                "UPSC Announces New Exam Pattern: Changes for 2026",
                                "UPSC has announced significant changes in Civil Services exam pattern from 2026. New optional subjects added and marking scheme revised.",
                                "Important updates in UPSC exam pattern for 2026.",
                                "UPSC Updates",
                                LocalDateTime.now().minusDays(20),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "UPSC, Civil Services, Exam Pattern",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Government Launches Skill Development Program for 10 Lakh Youth",
                                "The government has launched a massive skill development program targeting 10 lakh youth across the country. Focus areas include IT, healthcare, manufacturing, and services sectors.",
                                "Large-scale skill development initiative for youth.",
                                "Skill Development",
                                LocalDateTime.now().minusDays(21),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Skill Development, Government, Youth",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Indian Students Win 5 Medals at International Science Olympiad 2025",
                                "Indian students have won 5 medals including 2 gold at the International Science Olympiad 2025. This is India's best performance in the competition.",
                                "Proud moment as Indian students excel at International Science Olympiad.",
                                "Achievement Desk",
                                LocalDateTime.now().minusDays(22),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Olympiad, Achievement, Science",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Women in STEM: Government Initiative to Encourage More Girls in Science",
                                "New government initiative aims to increase female participation in STEM fields. Scholarships, mentorship programs, and career counseling specifically for girls in science.",
                                "Empowering girls in science and technology fields.",
                                "Women in STEM",
                                LocalDateTime.now().minusDays(23),
                                ArticleCategory.CURRENT_AFFAIRS,
                                "Women, STEM, Science, Gender Equality",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // More Education News
                createArticle(
                                "CBSE Announces New Assessment Pattern for Classes 9-12",
                                "CBSE has introduced a new continuous assessment pattern focusing on practical knowledge and critical thinking. Changes will be implemented from next academic session.",
                                "Understanding new CBSE assessment pattern for senior classes.",
                                "CBSE Updates",
                                LocalDateTime.now().minusDays(24),
                                ArticleCategory.EDUCATION_NEWS,
                                "CBSE, Assessment, Education",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                createArticle(
                                "Study Abroad: UK Universities Offer More Scholarships for Indian Students",
                                "Top UK universities have increased scholarship opportunities for Indian students by 30%. This includes merit-based and need-based scholarships.",
                                "Increased scholarship opportunities for Indian students in UK.",
                                "Study Abroad Desk",
                                LocalDateTime.now().minusDays(25),
                                ArticleCategory.EDUCATION_NEWS,
                                "Study Abroad, UK, Scholarships",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                System.out.println("✓ Created comprehensive news and current affairs articles");
        }

        // ==================== EDUCATIONAL VIDEO BLOGS ====================

        private void createEducationalBlogs() {
                // Exam Preparation Video Blogs
                createBlog(
                                "Complete JEE Main 2026 Preparation Strategy - Roadmap to Success",
                                "Comprehensive video guide covering complete JEE Main preparation strategy. Learn about syllabus, important topics, study schedule, book recommendations, and time management tips from top rankers.",
                                "This video blog provides a complete roadmap for JEE Main 2026 preparation. Expert faculty discusses important topics, time management strategies, and common mistakes to avoid.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ", // Placeholder YouTube URL
                                "https://picsum.photos/seed/jeepreparation/800/450",
                                "Dr. Ravi Kumar, IIT Delhi",
                                null,
                                BlogCategory.EXAM_PREPARATION,
                                BlogType.VIDEO,
                                "JEE Main, Preparation, Strategy, Tips",
                                LocalDateTime.now().minusDays(1),
                                true,
                                true,
                                45,
                                "INTERMEDIATE",
                                "English");

                createBlog(
                                "NEET UG 2026: Biology Complete Revision in 30 Days",
                                "Watch this comprehensive video series covering complete NEET Biology syllabus revision. Topics include Botany, Zoology, NCERT important points, and previous year question analysis.",
                                "Complete NEET Biology revision guide covering all important topics with easy tricks and mnemonics.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/neetbiology/800/450",
                                "Dr. Shalini Singh, AIIMS",
                                null,
                                BlogCategory.EXAM_PREPARATION,
                                BlogType.VIDEO,
                                "NEET, Biology, Revision, Medical",
                                LocalDateTime.now().minusDays(2),
                                true,
                                true,
                                120,
                                "ADVANCED",
                                "English");

                createBlog(
                                "CAT 2025: How to Score 99+ Percentile - Complete Guide",
                                "Expert MBA faculty shares strategies to score 99+ percentile in CAT. Learn about section-wise preparation, time management, mock test strategy, and common pitfalls.",
                                "Complete guide to achieve 99+ percentile in CAT exam with proven strategies.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/catpreparation/800/450",
                                "Prof. Anil Sharma, IIM Alumni",
                                null,
                                BlogCategory.EXAM_PREPARATION,
                                BlogType.VIDEO,
                                "CAT, MBA, Preparation, Percentile",
                                LocalDateTime.now().minusDays(3),
                                true,
                                true,
                                60,
                                "ADVANCED",
                                "English");

                // Career Guidance Video Blogs
                createBlog(
                                "Career Options After 12th: Complete Guide 2025",
                                "Comprehensive video guide covering all career options after 12th Science, Commerce, and Arts. Expert counselors discuss courses, career prospects, salary ranges, and future scope.",
                                "Explore all career options available after 12th standard across different streams.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/careeroptions/800/450",
                                "Career Counselor Team",
                                null,
                                BlogCategory.CAREER_GUIDANCE,
                                BlogType.VIDEO,
                                "Career Guidance, 12th, Stream Selection",
                                LocalDateTime.now().minusDays(4),
                                true,
                                true,
                                50,
                                "BEGINNER",
                                "English");

                createBlog(
                                "Engineering vs Medical: Which Career Path is Better?",
                                "In-depth comparison between Engineering and Medical careers. Discussion includes course duration, difficulty level, career opportunities, salary prospects, and work-life balance.",
                                "Helpful comparison to choose between Engineering and Medical career paths.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/engvsmed/800/450",
                                "Career Experts",
                                null,
                                BlogCategory.CAREER_GUIDANCE,
                                BlogType.VIDEO,
                                "Engineering, Medical, Career Choice",
                                LocalDateTime.now().minusDays(5),
                                true,
                                false,
                                40,
                                "INTERMEDIATE",
                                "English");

                createBlog(
                                "How to Choose the Right College: Factors to Consider",
                                "Expert guidance on choosing the right college for your higher education. Factors discussed include ranking, placements, faculty, infrastructure, location, and fees.",
                                "Essential factors to consider while selecting a college for higher studies.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/choosecollege/800/450",
                                "Admission Counselor",
                                null,
                                BlogCategory.ADMISSION_GUIDE,
                                BlogType.VIDEO,
                                "College Selection, Admission, Guidance",
                                LocalDateTime.now().minusDays(6),
                                true,
                                false,
                                35,
                                "BEGINNER",
                                "English");

                // Study Tips Video Blogs
                createBlog(
                                "Time Management for Students: Master Your Schedule",
                                "Learn effective time management techniques specifically designed for students. Includes daily schedule templates, study-break ratios, and productivity tips.",
                                "Master time management skills to maximize your study productivity and achieve better results.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/timemanagement/800/450",
                                "Productivity Expert",
                                null,
                                BlogCategory.STUDY_TIPS,
                                BlogType.VIDEO,
                                "Time Management, Productivity, Study Tips",
                                LocalDateTime.now().minusDays(7),
                                true,
                                true,
                                25,
                                "BEGINNER",
                                "English");

                createBlog(
                                "Memory Techniques: Remember Everything You Study",
                                "Discover powerful memory techniques and mnemonics to remember study material effectively. Includes visualization, association, and repetition strategies.",
                                "Learn scientifically-proven memory techniques to enhance your learning and retention.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/memorytechniques/800/450",
                                "Learning Expert",
                                null,
                                BlogCategory.STUDY_TIPS,
                                BlogType.VIDEO,
                                "Memory Techniques, Study Methods, Learning",
                                LocalDateTime.now().minusDays(8),
                                true,
                                false,
                                30,
                                "INTERMEDIATE",
                                "English");

                createBlog(
                                "How to Overcome Exam Anxiety: Stress Management Tips",
                                "Comprehensive guide on managing exam stress and anxiety. Includes breathing exercises, meditation techniques, and mental preparation strategies.",
                                "Effective strategies to overcome exam anxiety and perform your best.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/examanxiety/800/450",
                                "Counseling Expert",
                                null,
                                BlogCategory.STUDY_TIPS,
                                BlogType.VIDEO,
                                "Exam Anxiety, Stress Management, Mental Health",
                                LocalDateTime.now().minusDays(9),
                                true,
                                false,
                                20,
                                "BEGINNER",
                                "English");

                // Motivation Video Blogs
                createBlog(
                                "Success Story: From Village to IIT - Inspiring Journey",
                                "Motivational video featuring the inspiring journey of a student from a small village who cracked IIT with rank 47. Learn about challenges, dedication, and success strategies.",
                                "Inspiring success story that motivates students to achieve their dreams.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/successstory/800/450",
                                "Success Stories",
                                null,
                                BlogCategory.MOTIVATION,
                                BlogType.VIDEO,
                                "Success Story, Motivation, IIT, Inspiration",
                                LocalDateTime.now().minusDays(10),
                                true,
                                true,
                                15,
                                "BEGINNER",
                                "English");

                createBlog(
                                "Don't Give Up: Motivational Talk for Students",
                                "Powerful motivational video to inspire students during challenging times. Includes stories of famous personalities and practical advice for staying motivated.",
                                "Stay motivated and never give up on your dreams with this inspiring video.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/motivation/800/450",
                                "Motivational Speaker",
                                null,
                                BlogCategory.MOTIVATION,
                                BlogType.VIDEO,
                                "Motivation, Inspiration, Students",
                                LocalDateTime.now().minusDays(11),
                                true,
                                false,
                                18,
                                "BEGINNER",
                                "English");

                // Subject Tutorials
                createBlog(
                                "Mathematics for JEE: Calculus Complete Course",
                                "Complete video course on Calculus for JEE Main and Advanced. Covers all important topics, solved examples, and previous year questions.",
                                "Master Calculus with this comprehensive video tutorial series for JEE preparation.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/calculus/800/450",
                                "Prof. Rajesh Verma",
                                null,
                                BlogCategory.SUBJECT_TUTORIAL,
                                BlogType.VIDEO,
                                "Mathematics, Calculus, JEE, Tutorial",
                                LocalDateTime.now().minusDays(12),
                                true,
                                true,
                                180,
                                "ADVANCED",
                                "English");

                createBlog(
                                "Physics Concepts: Mechanics Simplified",
                                "Simplified explanation of Physics Mechanics concepts with real-world examples and animations. Perfect for Class 11-12 and JEE preparation.",
                                "Learn Physics Mechanics concepts easily with visual explanations and examples.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/physics/800/450",
                                "Dr. Sunil Kumar",
                                null,
                                BlogCategory.SUBJECT_TUTORIAL,
                                BlogType.VIDEO,
                                "Physics, Mechanics, JEE, NEET",
                                LocalDateTime.now().minusDays(13),
                                true,
                                false,
                                90,
                                "INTERMEDIATE",
                                "English");

                createBlog(
                                "Organic Chemistry: Reaction Mechanisms Explained",
                                "Complete guide to Organic Chemistry reaction mechanisms with detailed explanations. Essential for NEET, JEE, and Class 12 Chemistry.",
                                "Master Organic Chemistry reaction mechanisms with step-by-step explanations.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/chemistry/800/450",
                                "Prof. Meera Sharma",
                                null,
                                BlogCategory.SUBJECT_TUTORIAL,
                                BlogType.VIDEO,
                                "Chemistry, Organic Chemistry, NEET, JEE",
                                LocalDateTime.now().minusDays(14),
                                true,
                                false,
                                120,
                                "ADVANCED",
                                "English");

                // Technology & Skill Development
                createBlog(
                                "Python Programming for Beginners: Complete Course",
                                "Learn Python programming from scratch. This comprehensive video course covers basics, data structures, algorithms, and practical projects.",
                                "Start your programming journey with this complete Python course for beginners.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/python/800/450",
                                "Tech Educator",
                                null,
                                BlogCategory.SKILL_DEVELOPMENT,
                                BlogType.VIDEO,
                                "Python, Programming, Coding, Technology",
                                LocalDateTime.now().minusDays(15),
                                true,
                                true,
                                240,
                                "BEGINNER",
                                "English");

                createBlog(
                                "Data Science Career: Complete Roadmap",
                                "Complete roadmap to start a career in Data Science. Learn about required skills, courses, certifications, and career opportunities in this growing field.",
                                "Navigate your path to a successful Data Science career with this comprehensive guide.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/datascience/800/450",
                                "Data Science Expert",
                                null,
                                BlogCategory.TECHNOLOGY,
                                BlogType.VIDEO,
                                "Data Science, Career, Technology, AI",
                                LocalDateTime.now().minusDays(16),
                                true,
                                false,
                                50,
                                "INTERMEDIATE",
                                "English");

                createBlog(
                                "Web Development Full Course: HTML, CSS, JavaScript",
                                "Complete web development course covering HTML, CSS, and JavaScript. Build real-world projects and start your web development career.",
                                "Learn complete web development skills with hands-on projects and examples.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/webdev/800/450",
                                "Web Development Instructor",
                                null,
                                BlogCategory.SKILL_DEVELOPMENT,
                                BlogType.VIDEO,
                                "Web Development, HTML, CSS, JavaScript",
                                LocalDateTime.now().minusDays(17),
                                true,
                                false,
                                200,
                                "BEGINNER",
                                "English");

                // Current Affairs for Students
                createBlog(
                                "Weekly Current Affairs: January 2026 - Complete Roundup",
                                "Weekly current affairs roundup covering important national and international events relevant for competitive exams. Perfect for UPSC, SSC, and other government exams.",
                                "Stay updated with this week's important current affairs for competitive exams.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/currentaffairs/800/450",
                                "Current Affairs Expert",
                                null,
                                BlogCategory.CURRENT_AFFAIRS,
                                BlogType.VIDEO,
                                "Current Affairs, UPSC, Competitive Exams",
                                LocalDateTime.now().minusDays(18),
                                true,
                                true,
                                45,
                                "INTERMEDIATE",
                                "English");

                createBlog(
                                "Education Policy Changes 2025: Impact on Students",
                                "Detailed analysis of recent education policy changes and their impact on students. Includes NEP 2025 updates, exam pattern changes, and new opportunities.",
                                "Understand how education policy changes affect your academic journey.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/edupolicy/800/450",
                                "Education Policy Analyst",
                                null,
                                BlogCategory.CURRENT_AFFAIRS,
                                BlogType.VIDEO,
                                "Education Policy, NEP, Students",
                                LocalDateTime.now().minusDays(19),
                                true,
                                false,
                                35,
                                "BEGINNER",
                                "English");

                // College Life & Admission
                createBlog(
                                "College Life: What to Expect in First Year",
                                "Honest video about college life experiences. Learn about academics, extracurricular activities, hostel life, making friends, and balancing studies with fun.",
                                "Get ready for college with this honest guide about first-year experiences.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/collegelife/800/450",
                                "College Students",
                                null,
                                BlogCategory.COLLEGE_LIFE,
                                BlogType.VIDEO,
                                "College Life, First Year, Student Experience",
                                LocalDateTime.now().minusDays(20),
                                true,
                                false,
                                25,
                                "BEGINNER",
                                "English");

                createBlog(
                                "IIT Campus Tour: Virtual Walkthrough",
                                "Virtual tour of IIT Delhi campus. Explore facilities, hostels, labs, libraries, and student life. Get a real feel of IIT campus environment.",
                                "Take a virtual tour of IIT Delhi and experience campus life.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/iitcampus/800/450",
                                "IIT Students",
                                null,
                                BlogCategory.COLLEGE_LIFE,
                                BlogType.VIDEO,
                                "IIT, Campus Tour, College",
                                LocalDateTime.now().minusDays(21),
                                true,
                                false,
                                30,
                                "BEGINNER",
                                "English");

                createBlog(
                                "How to Write a Winning Statement of Purpose (SOP)",
                                "Complete guide on writing an effective Statement of Purpose for college applications. Includes templates, examples, and common mistakes to avoid.",
                                "Learn to write a compelling SOP that stands out in college applications.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/sop/800/450",
                                "Admission Expert",
                                null,
                                BlogCategory.ADMISSION_GUIDE,
                                BlogType.VIDEO,
                                "SOP, Admission, Application, College",
                                LocalDateTime.now().minusDays(22),
                                true,
                                false,
                                40,
                                "INTERMEDIATE",
                                "English");

                // Scholarship Information
                createBlog(
                                "Top 10 Scholarships for Indian Students: How to Apply",
                                "Complete guide to top 10 scholarships available for Indian students. Learn about eligibility, application process, deadlines, and tips to increase chances of selection.",
                                "Discover and apply for the best scholarships available for Indian students.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/scholarships/800/450",
                                "Scholarship Advisor",
                                null,
                                BlogCategory.SCHOLARSHIP_INFO,
                                BlogType.VIDEO,
                                "Scholarships, Financial Aid, Education",
                                LocalDateTime.now().minusDays(23),
                                true,
                                true,
                                50,
                                "BEGINNER",
                                "English");

                createBlog(
                                "Merit Scholarships: Eligibility and Application Guide",
                                "Detailed guide on merit-based scholarships. Learn about various merit scholarship programs, eligibility criteria, and application procedures.",
                                "Complete guide to merit scholarships for high-achieving students.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/meritscholarship/800/450",
                                "Financial Aid Expert",
                                null,
                                BlogCategory.SCHOLARSHIP_INFO,
                                BlogType.VIDEO,
                                "Merit Scholarship, Financial Aid",
                                LocalDateTime.now().minusDays(24),
                                true,
                                false,
                                30,
                                "BEGINNER",
                                "English");

                // Hybrid Blogs (Text + Video)
                createBlog(
                                "JEE Advanced 2026: Complete Preparation Guide",
                                "Comprehensive preparation guide for JEE Advanced including syllabus, important topics, study plan, book recommendations, and expert tips.",
                                "Your complete guide to JEE Advanced preparation with study plan and strategies.",
                                "https://www.youtube.com/embed/dQw4w9WgXcQ",
                                "https://picsum.photos/seed/jeeadvanced/800/450",
                                "JEE Expert",
                                null,
                                BlogCategory.EXAM_PREPARATION,
                                BlogType.HYBRID,
                                "JEE Advanced, Preparation, Strategy",
                                LocalDateTime.now().minusDays(25),
                                true,
                                true,
                                60,
                                "ADVANCED",
                                "English");

                System.out.println("✓ Created educational video blogs");
        }

        private void createBlog(String title, String description, String content, String videoUrl,
                        String thumbnailUrl, String author, Institution institution, BlogCategory category,
                        BlogType type, String tags, LocalDateTime published, Boolean isPublished,
                        Boolean isFeatured, Integer duration, String level, String language) {
                Blog blog = new Blog();
                blog.setTitle(title);
                blog.setDescription(description);
                blog.setContent(content);
                blog.setVideoUrl(videoUrl);
                blog.setThumbnailUrl(thumbnailUrl);
                blog.setAuthor(author);
                blog.setInstitution(institution);
                blog.setCategory(category);
                blog.setType(type);
                blog.setTags(tags);
                blog.setPublishedDate(published);
                blog.setIsPublished(isPublished);
                blog.setIsFeatured(isFeatured);
                blog.setDurationMinutes(duration);
                blog.setLevel(level);
                blog.setLanguage(language);
                blogRepository.save(blog);
        }

        // Helper methods
        private Institution createInstitution(String name, String location, String description,
                        Integer year, String website, Double rating, InstitutionType type, String accreditation,
                        String approvedBy, String facilities, Double placementRate, Double highestPackage,
                        Double avgPackage, Integer students, Integer faculty, String imageUrl, String logoUrl,
                        Boolean verified, Boolean featured) {
                // Default brochure URL
                String brochureUrl = null;
                String defaultAdmission = "Admission is based on merit and entrance exams. Please check the official website for detailed procedures.";
                return createInstitution(name, location, description, year, website, rating, type, accreditation,
                                approvedBy, facilities, placementRate, highestPackage, avgPackage, students, faculty,
                                imageUrl, logoUrl, verified, featured, defaultAdmission, brochureUrl);
        }

        private Institution createDetailedInstitution(String name, String location, String description,
                        Integer year, String website, Double rating, InstitutionType type, String accreditation,
                        String approvedBy, String facilities, Double placementRate, Double highestPackage,
                        Double avgPackage, Integer students, Integer faculty, String imageUrl, String logoUrl,
                        Boolean verified, Boolean featured, String admissionProcess) {
                return createInstitution(name, location, description, year, website, rating, type, accreditation,
                                approvedBy, facilities, placementRate, highestPackage, avgPackage, students, faculty,
                                imageUrl, logoUrl, verified, featured, admissionProcess, null);
        }

        private Institution createInstitution(String name, String location, String description, Integer establishedYear,
                        String website, Double rating, InstitutionType type, String accreditation, String approvedBy,
                        String facilities, Double placementRate, Double highestPackage, Double averagePackage,
                        Integer totalStudents, Integer facultyCount, String imageUrl, String logoUrl,
                        Boolean isVerified,
                        Boolean isFeatured, String admissionProcess, String brochureUrl) {
                // Apply User Requested Admission Process Logic
                if (name != null) {
                        String upperName = name.toUpperCase();
                        if (upperName.contains("IIT ") || upperName.contains("NIT ") ||
                                        upperName.contains("INDIAN INSTITUTE OF TECHNOLOGY") ||
                                        upperName.contains("NATIONAL INSTITUTE OF TECHNOLOGY") ||
                                        upperName.contains("IITB") || upperName.contains("IITD")) {
                                admissionProcess = "Apply for JEE MAINS";
                        } else {
                                // For private universities and others (Default to the 4-step process as
                                // requested)
                                admissionProcess = "1. Study and analyse brochure\n2. Select the course\n3. Apply for that\n4. Approval";
                        }
                }
                Institution institution = institutionRepository.findByName(name).orElse(new Institution());
                institution.setName(name);
                institution.setLocation(location);
                institution.setDescription(description);
                institution.setEstablishedYear(establishedYear);
                institution.setWebsite(website);
                institution.setRating(rating);
                institution.setType(type);
                institution.setAccreditation(accreditation);
                institution.setApprovedBy(approvedBy);
                institution.setFacilities(facilities);
                institution.setPlacementRate(placementRate);
                institution.setHighestPackage(highestPackage);
                institution.setAveragePackage(averagePackage);
                institution.setTotalStudents(totalStudents);
                institution.setFacultyCount(facultyCount);
                institution.setImageUrl(imageUrl);
                institution.setLogoUrl(logoUrl);
                institution.setIsVerified(isVerified);
                institution.setIsFeatured(isFeatured);
                institution.setAdmissionProcess(admissionProcess);
                institution.setBrochureUrl(brochureUrl);

                // Auto-create/Update User for Institution
                if (name != null) {
                        try {
                                // Generate username pattern: [CollegeNameNoSpaces]@edu as requested
                                // User request: "Indian Institute of Technology Bombay@edu ... reduce the
                                // spaces"
                                // Result: IndianInstituteofTechnologyBombay@edu
                                String cleanName = name.trim().replaceAll("\\s+", "");

                                String baseUsername = cleanName + "@edu";
                                String username = baseUsername;
                                int counter = 1;

                                // If institution already has a user, check if it matches pattern or needs
                                // update
                                User user = institution.getUser();

                                if (user == null) {
                                        // Ensure username is unique for NEW users
                                        while (userRepository.findByUsername(username).isPresent()) {
                                                username = cleanName + counter + "@edu";
                                                counter++;
                                        }
                                        user = new User();
                                        user.setUsername(username);
                                        // Email usually shouldn't have spaces, but for internal consistency we'll
                                        // matching username or clean it.
                                        // However, user didn't specify email format, just username.
                                        // Let's keep email clean to avoid validation errors if explicit email
                                        // validation exists.
                                        // Actually, if username has spaces, standard email validators will fail.
                                        // But User entity might not enforce it. Let's try to make email safe-ish.
                                        user.setEmail(cleanName.replaceAll(" ", "").toLowerCase() + "@vidyaloka.com");
                                } else {
                                        // Update existing user credentials
                                        if (!user.getUsername().equals(username)) {
                                                // Check collision excluding self
                                                String targetUsername = baseUsername;
                                                int c = 1;
                                                final Long existingUserId = user.getId();
                                                while (userRepository.findByUsername(targetUsername)
                                                                .filter(u -> !u.getId().equals(existingUserId))
                                                                .isPresent()) {
                                                        targetUsername = cleanName + c + "@edu";
                                                        c++;
                                                }
                                                user.setUsername(targetUsername);
                                                // Update email too for consistency? Or keep safe?
                                                user.setEmail(cleanName.replaceAll(" ", "").toLowerCase()
                                                                + "@vidyaloka.com");
                                        }
                                }

                                user.setPassword(passwordEncoder.encode("123456"));
                                user.setRole(Role.INSTITUTION);
                                user = userRepository.save(user);

                                institution.setUser(user);
                                System.out.println("✓ Configured user for: " + name + " -> " + user.getUsername());
                        } catch (Exception e) {
                                System.err.println("Error configuring user for " + name + ": " + e.getMessage());
                        }
                }

                return institutionRepository.save(institution);
        }

        private void createCourse(Institution inst, String name, String duration, Double fees,
                        String eligibility, CourseCategory category, DegreeLevel degree, CourseMode mode,
                        Integer seats, String admission) {
                if (courseRepository.findByNameAndInstitution(name, inst).isPresent()) {
                        return;
                }
                Course course = new Course();
                course.setName(name);
                course.setDuration(duration);
                course.setFees(fees);
                course.setEligibility(eligibility);
                course.setInstitution(inst);
                course.setCategory(category);
                course.setDegree(degree);
                course.setMode(mode);
                course.setSeats(seats);
                course.setAdmissionProcess(admission);
                course.setDescription("Comprehensive course covering all aspects of " + name
                                + ". Designed to provide in-depth knowledge and practical skills.");
                courseRepository.save(course);
        }

        private void createExam(String name, String description, LocalDate examDate,
                        LocalDate regStart, LocalDate regEnd, String eligibility, String syllabus,
                        String pattern, String website, String conductingBody, ExamLevel level,
                        ExamCategory category) {
                if (examRepository.findByName(name).isPresent()) {
                        return;
                }
                Exam exam = new Exam();
                exam.setName(name);
                exam.setDescription(description);
                exam.setExamDate(examDate);
                exam.setRegistrationStartDate(regStart);
                exam.setRegistrationEndDate(regEnd);
                exam.setEligibility(eligibility);
                exam.setSyllabus(syllabus);
                exam.setExamPattern(pattern);
                exam.setOfficialWebsite(website);
                exam.setConductingBody(conductingBody);
                exam.setExamLevel(level);
                exam.setCategory(category);
                examRepository.save(exam);
        }

        private void createRanking(Institution inst, Integer rank, Integer year,
                        RankingCategory category, String agency, Double score) {
                Ranking ranking = new Ranking();
                ranking.setInstitution(inst);
                ranking.setRank(rank);
                ranking.setRankingYear(year);
                ranking.setCategory(category);
                ranking.setRankingAgency(agency);
                ranking.setScore(score);
                rankingRepository.save(ranking);
        }

        private void createArticle(String title, String content, String summary, String author,
                        LocalDateTime published, ArticleCategory category, String tags, String imageUrl,
                        Boolean isLive) {

                // Check if article with same title exists
                java.util.List<Article> existing = articleRepository.findByTitle(title);
                Article article;
                if (!existing.isEmpty()) {
                        article = existing.get(0);
                } else {
                        article = new Article();
                        article.setTitle(title);
                }

                article.setContent(content);
                article.setSummary(summary);
                article.setAuthor(author);
                article.setPublishedDate(published);
                article.setCategory(category);
                article.setTags(tags);
                article.setImageUrl(imageUrl);
                article.setIsLive(isLive);
                articleRepository.save(article);
        }

        private void createNurserySchools() {
                // 1. Kidzee Preschool
                Institution kidzee = createInstitution(
                                "Kidzee Preschool",
                                "Bangalore, Karnataka",
                                "Kidzee is India's largest preschool chain with over 2000 centers. We provide a safe, nurturing environment for early childhood development.",
                                2003,
                                "https://www.kidzee.com",
                                4.6,
                                InstitutionType.NURSERY_SCHOOL,
                                "ISO Certified",
                                "Ministry of Women and Child Development",
                                "Play Area, Activity Room, Library, Safe Environment, CCTV",
                                null,
                                null,
                                null,
                                150,
                                25,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);

                createCourse(kidzee, "Nursery", "1 Year", 50000.0, "Age 2.5 - 3.5 years",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 30,
                                "Direct Admission");
                createCourse(kidzee, "Pre-Primary", "1 Year", 55000.0, "Age 3.5 - 4.5 years",
                                CourseCategory.PRE_PRIMARY, DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 30,
                                "Direct Admission");

                createNurserySchoolDetails(kidzee, "Playway Method", 2, 5, "Indoor & Outdoor Play Area",
                                "Art & Craft, Music, Dance, Storytelling, Sports, Field Trips",
                                "CCTV Surveillance, Secure Entry/Exit, First Aid, Fire Safety",
                                true, true, true, "1:10", "Age-based admission, Parent interaction",
                                "9:00 AM - 12:00 PM (Morning Session)",
                                "Early Learning Program, Montessori Activities");

                // 2. EuroKids Preschool
                Institution eurokids = createInstitution(
                                "EuroKids Preschool",
                                "Mumbai, Maharashtra",
                                "EuroKids is a leading preschool chain in India, focusing on holistic development through play-based learning.",
                                2001,
                                "https://www.eurokids.in",
                                4.5,
                                InstitutionType.NURSERY_SCHOOL,
                                "ISO 9001:2015",
                                "Ministry of Women and Child Development",
                                "Modern Classrooms, Playground, Library, Computer Lab, Music Room",
                                null,
                                null,
                                null,
                                200,
                                40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);

                createCourse(eurokids, "Playgroup", "1 Year", 45000.0, "Age 1.8 - 2.5 years",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 25,
                                "Direct Admission");

                createNurserySchoolDetails(eurokids, "Montessori", 1, 4, "Large Playground, Sand Pit",
                                "Yoga, Music, Pottery", "Gated Security, Background Checked Staff",
                                true, true, false, "1:8", "Interactive Session", "9:30 AM - 12:30 PM",
                                "EUNOIA Curriculum");

                // 3. Kangaroo Kids
                Institution kangaroo = createInstitution(
                                "Kangaroo Kids International Preschool",
                                "Chennai, Tamil Nadu",
                                "Pioneering new age education with a research-based curriculum that makes learning fun and engaging.",
                                1993,
                                "https://www.kangarookids.in",
                                4.7,
                                InstitutionType.NURSERY_SCHOOL,
                                "Education World Ranked",
                                "Private Board",
                                "AC Classrooms, Audio-Visual Rooms, puppet theatre",
                                null, null, null, 180, 30,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(kangaroo, "Junior KG", "1 Year", 60000.0, "Age 3.5 - 4.5 years",
                                CourseCategory.NURSERY, DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 25, "Interview");
                createNurserySchoolDetails(kangaroo, "Experiential Learning", 2, 6, "Swimming Pool, Tablet Lab",
                                "Robotics, Coding for Kids", "Biometric Access", true, true, true, "1:12",
                                "Parent Interview",
                                "8:30 AM - 1:30 PM", "iCan Learning System");

                // 4. Podar Jumbo Kids
                Institution podar = createInstitution(
                                "Podar Jumbo Kids",
                                "Pune, Maharashtra",
                                "Established in 1927, focusing on the Kiducation philosophy which promotes growth and learning in a stress-free environment.",
                                1927,
                                "https://jumbokids.podar.org",
                                4.4,
                                InstitutionType.NURSERY_SCHOOL,
                                "Various Awards",
                                "State Govt Recognized",
                                "Traffic Park, Water Play, sensory spa",
                                null, null, null, 250, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(podar, "Nursery", "1 Year", 48000.0, "Age 3 years",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 40, "Direct");
                createNurserySchoolDetails(podar, "Kiducation", 2, 6, "Sensory Garden",
                                "Role Play, Dramatics", "CCTV, Nurse on Campus", true, false, true, "1:15",
                                "First Come First Serve",
                                "9:00 AM - 12:00 PM", "Early Childhood Care");

                // 5. Shemrock Preschool
                Institution shemrockNew = createInstitution(
                                "Shemrock Preschool",
                                "Delhi, NCR",
                                "India's 1st Playschool Chain, credited with revolutionizing the concept of early childhood education since 1989.",
                                1989,
                                "https://www.shemrock.com",
                                4.3,
                                InstitutionType.NURSERY_SCHOOL,
                                "Limca Book of Records",
                                "MCD Recognized",
                                "Ball Pool, Doll House, Celebration Area",
                                null, null, null, 120, 20,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                false, true);
                createCourse(shemrockNew, "ShemFoundation", "1 Year", 40000.0, "Age 2+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 20, "Interaction");
                createNurserySchoolDetails(shemrockNew, "Thematic Learning", 2, 5, "Colorful Ambience",
                                "Festivals Celebration", "Child Safe Furniture", true, true, false, "1:10",
                                "Interaction",
                                "9:00 AM - 12:30 PM", "Shemrock Thematic Curriculum");

                // 6. Hello Kids
                Institution hellokids = createInstitution("Hello Kids", "Hyderabad, Telangana",
                                "A unique concept preschool where children grow and learn while reading, listening and playing.",
                                2005,
                                "https://hellokids.co.in", 4.2, InstitutionType.NURSERY_SCHOOL, "ISO Certified",
                                "Govt Rec.",
                                "Digital Classroom, Splash Pool", null, null, null, 100, 15,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(hellokids, "Pre-Nursery", "1 Year", 35000.0, "Age 1.5+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 20, "Direct");
                createNurserySchoolDetails(hellokids, "Montessori + Playway", 1, 5, "Activity Room", "Clay Modeling",
                                "CCTV", true, true,
                                false, "1:10", "Direct", "9:00 AM - 12:00 PM", "Hello Kids Curriculum");

                // 7. Little Millennium
                Institution littlem = createInstitution("Little Millennium", "Pune, Maharashtra",
                                "One of the fastest growing preschool brands in India using the Seven Petal curriculum.",
                                2008,
                                "https://www.littlemillennium.com", 4.5, InstitutionType.NURSERY_SCHOOL,
                                "Award Winning", "Private",
                                "Structured Learning Areas", null, null, null, 220, 35,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(littlem, "Developing Roots", "1 Year", 55000.0, "Age 2-3",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 25, "Visit");
                createNurserySchoolDetails(littlem, "Eclectic Approach", 2, 6, "Soft Play Area", "Story Yoga",
                                "ID Cards", true, true,
                                true, "1:10", "School Visit", "8:30 AM - 12:30 PM", "Seven Petal Curriculum");

                // 8. Bachpan Play School
                Institution bachpan = createInstitution("Bachpan Play School", "Jaipur, Rajasthan",
                                "Innovative preschool education with advanced technology aids like speak-o-kit and robots.",
                                2004,
                                "https://www.bachpanglobal.com", 4.4, InstitutionType.NURSERY_SCHOOL, "Franchise Award",
                                "Private",
                                "Tech-enabled Classrooms", null, null, null, 160, 25,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                false, true);
                createCourse(bachpan, "Nursery", "1 Year", 42000.0, "Age 2.5+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 30, "Direct");
                createNurserySchoolDetails(bachpan, "Tech-Integrated", 2, 5, "Talking Books", "Virtual Reality",
                                "App Updates", true,
                                true, false, "1:12", "Registration", "9:00 AM - 12:30 PM", "Bachpan Curriculum");

                // 9. TreeHouse Play Group
                Institution treehouse = createInstitution("TreeHouse Play Group", "Mumbai, Maharashtra",
                                "Providing a self-discovery based learning environment for children.", 2003,
                                "https://treehouseplaygroup.net", 4.1, InstitutionType.NURSERY_SCHOOL, "Listed Company",
                                "Private",
                                "Green Campus", null, null, null, 140, 20,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(treehouse, "Playgroup", "1 Year", 38000.0, "Age 1.5-2.5",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 20, "Direct");
                createNurserySchoolDetails(treehouse, "Playway", 1, 6, "Tree House", "Gardening", "CCTV", true, false,
                                false, "1:10",
                                "Direct", "9:30 AM - 12:30 PM", "Social Skills Focus");

                // 10. Maple Bear Canadian Preschool
                Institution maple = createInstitution("Maple Bear Canadian Preschool", "Gurgaon, Haryana",
                                "Bringing the best of Canadian bilingual education to the world.", 2005,
                                "https://www.maplebear.in", 4.8, InstitutionType.NURSERY_SCHOOL, "International",
                                "Private",
                                "Global Standards", null, null, null, 200, 35,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(maple, "Senior Kindergarten", "1 Year", 120000.0, "Age 5+",
                                CourseCategory.PRE_PRIMARY, DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 25,
                                "Assessment");
                createNurserySchoolDetails(maple, "Canadian Methodology", 1, 6, "Immersion Learning", "Bilingual",
                                "High Security", true,
                                true, true, "1:8", "Interaction", "8:30 AM - 1:30 PM", "Canadian Curriculum");

                // 11. Billabong High International
                Institution billa = createInstitution("Billabong High International (Preschool)", "Bhopal, MP",
                                "Creating a purpose for learning and allowing children to be thinkers and innovators.",
                                2004,
                                "https://www.billabonghighbhopal.com", 4.6, InstitutionType.NURSERY_SCHOOL,
                                "International", "CBSE",
                                "Integrated Campus", null, null, null, 300, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(billa, "Nursery", "1 Year", 85000.0, "Age 3+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 30, "Interaction");
                createNurserySchoolDetails(billa, "Integrated", 3, 12, "Swimming, Horse Riding", "Performing Arts",
                                "GPS Bus", true, true,
                                true, "1:12", "Selection", "8:00 AM - 12:30 PM", "Integrated Curriculum");

                // 12. Mother's Pride
                Institution mother = createInstitution("Mother's Pride", "Delhi",
                                "Where love blossoms. The most loved preschool in India.", 1996,
                                "https://motherspridepreschool.com", 4.5, InstitutionType.NURSERY_SCHOOL,
                                "Award Winning", "Private",
                                "Castle Architecture", null, null, null, 250, 40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(mother, "Nursery", "1 Year", 90000.0, "Age 3+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 25, "Direct");
                createNurserySchoolDetails(mother, "Holistic", 2, 5, "Ball Pool, Projector", "Stage Exposure", "CCTV",
                                true, true, true,
                                "1:10", "Direct", "9:00 AM - 12:30 PM", "Love Blossoms");

                // 13. The Indus Parent (Indus Early Learning Centre)
                Institution indus = createInstitution("Indus Early Learning Centre", "Hyderabad, Telangana",
                                "Part of the prestigious Indus International Schools.", 2011,
                                "https://www.indusearlylearning.com", 4.9, InstitutionType.NURSERY_SCHOOL, "Top Ranked",
                                "IB",
                                "World Class", null, null, null, 150, 25,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(indus, "Reception", "1 Year", 150000.0, "Age 4+",
                                CourseCategory.PRE_PRIMARY, DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 20,
                                "Assessment");
                createNurserySchoolDetails(indus, "Inquiry-based", 3, 6, "Leadership Curriculum", "Golf, Swimming",
                                "High Security", true,
                                true, true, "1:8", "Interview", "8:30 AM - 2:30 PM", "IB PYP");

                // 14. KLAY Preschool
                Institution klay = createInstitution("KLAY Preschool and Daycare", "Bangalore, Karnataka",
                                "India's most trusted parenting partner and corporate daycare service provider.", 2011,
                                "https://www.klayschools.com", 4.6, InstitutionType.NURSERY_SCHOOL, "Corporate Trusted",
                                "Private",
                                "Daycare, Infant Care", null, null, null, 200, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(klay, "Junior Toddler", "1 Year", 80000.0, "Age 1-2",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 15, "Direct");
                createNurserySchoolDetails(klay, "Multiple Intelligences", 0, 6, "Sleeping Area, Nursing Room",
                                "Sensory Play",
                                "Live CCTV Access", true, true, true, "1:3 (Infants)", "Direct", "8:30 AM - 6:30 PM",
                                "KLAY Curriculum");

                // 15. The Magic Years
                Institution magic = createInstitution("The Magic Years", "Vasant Vihar, Delhi",
                                "A Montessori house of children running for over 30 years.", 1978,
                                "http://themagicyears.com", 4.7, InstitutionType.NURSERY_SCHOOL, "Montessori",
                                "Private",
                                "Lush Green Gardens", null, null, null, 100, 15,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(magic, "Montessori Program", "3 Years", 100000.0, "Age 2.5+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 25, "Observation");
                createNurserySchoolDetails(magic, "Pure Montessori", 2, 6, "Farm Animals, Nature Walk",
                                "Practical Life Exercises",
                                "Gated", true, true, true, "1:10", "Waitlist", "9:00 AM - 1:00 PM",
                                "Montessori Method");

                // 16. Serra International
                Institution serra = createInstitution("Serra International", "Pune, Maharashtra",
                                "Inspired by the Reggio Emilia approach of Northern Italy.", 2008,
                                "https://serrapreschools.com", 4.4, InstitutionType.NURSERY_SCHOOL, "International",
                                "Private",
                                "Atelier", null, null, null, 120, 20,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(serra, "Pre-Nursery", "1 Year", 70000.0, "Age 2+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 20, "Interaction");
                createNurserySchoolDetails(serra, "Reggio Emilia", 1, 6, "Piazza", "Light Studio", "CCTV", true, true,
                                true, "1:8",
                                "Interaction", "9:00 AM - 12:30 PM", "Inquiry Based");

                // 17. Oi Playschool
                Institution oi = createInstitution("Oi Playschool", "Hyderabad, Telangana",
                                "Premium playschool chain committed to preparing the child for life.", 2010,
                                "https://oiplayschool.com", 4.3, InstitutionType.NURSERY_SCHOOL, "Safest School Award",
                                "Private",
                                "Safe Infrastructure", null, null, null, 150, 25,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(oi, "PP1", "1 Year", 55000.0, "Age 3.5+",
                                CourseCategory.PRE_PRIMARY, DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 25,
                                "Direct");
                createNurserySchoolDetails(oi, "Safety & Hygiene", 1, 5, "Soft Flooring", "Sanitized Toys",
                                "Safety Audits", true, true,
                                false, "1:12", "Direct", "9:00 AM - 12:30 PM", "Sparkz Curriculum");

                // 18. Little Elly
                Institution elly = createInstitution("Little Elly", "Bangalore, Karnataka",
                                "Where learning is a joy. A Concept Preschool.", 2004,
                                "https://www.littleelly.com", 4.4, InstitutionType.NURSERY_SCHOOL, "Concept School",
                                "Private",
                                "Creative Corners", null, null, null, 130, 20,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(elly, "Toddler", "1 Year", 45000.0, "Age 1.5+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 15, "Direct");
                createNurserySchoolDetails(elly, "Playway + Montessori", 1, 5, "Story Corner, Sand Pit",
                                "Creative Arts", "CCTV", true,
                                true, false, "1:10", "Direct", "9:30 AM - 12:30 PM", "Elly's World");

                // 19. Mindseed
                Institution mindseed = createInstitution("Mindseed Preschool", "Navi Mumbai",
                                "Personalized learning for every child. We customize the curriculum.", 2012,
                                "https://www.mindseed.in", 4.5, InstitutionType.NURSERY_SCHOOL, "Innovative", "Private",
                                "Learning Apps", null, null, null, 180, 30,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(mindseed, "Nursery", "1 Year", 60000.0, "Age 3+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 25,
                                "Skill Assessment");
                createNurserySchoolDetails(mindseed, "Personalized", 2, 6, "Skill Stations", "App for Parents",
                                "Live Feed", true, true,
                                true, "1:12", "Skill Check", "8:30 AM - 12:30 PM", "Mindseed Curriculum");

                // 20. I Play I Learn
                Institution iplay = createInstitution("I Play I Learn", "Kolkata, West Bengal",
                                "Gen-Next Pre-school. Understanding the childhood of today.", 2015,
                                "https://iplayilearn.com", 4.1, InstitutionType.NURSERY_SCHOOL, "Gen-Next", "Private",
                                "Interactive Zones", null, null, null, 110, 15,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(iplay, "Play Group", "1 Year", 30000.0, "Age 2+",
                                CourseCategory.NURSERY, DegreeLevel.NURSERY, CourseMode.FULL_TIME, 20, "Direct");
                createNurserySchoolDetails(iplay, "Play Based", 2, 5, "Audio Visual", "Phonics", "Security Guard", true,
                                false, false,
                                "1:15", "Direct", "9:00 AM - 12:00 PM", "I Play I Learn");

                System.out.println("✓ Created 20 nursery schools and courses");
        }

        private void createPrimarySchools() {
                // Delhi Public School
                Institution dps = createInstitution(
                                "Delhi Public School",
                                "New Delhi",
                                "Premier primary school providing quality education from Class 1 to 5 with modern teaching methods.",
                                1949,
                                "https://www.dps.in",
                                4.6,
                                InstitutionType.PRIMARY_SCHOOL,
                                "CBSE Affiliated",
                                "CBSE",
                                "Smart Classrooms, Library, Playground, Computer Lab, Music Room",
                                null, null, null, 1500, 80,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(dps, "Class 1", "1 Year", 80000.0, "Age 5-6 years",
                                CourseCategory.PRIMARY, DegreeLevel.PRIMARY, CourseMode.FULL_TIME, 60,
                                "Admission Test");
                createCourse(dps, "Class 2", "1 Year", 85000.0, "Class 1 completion",
                                CourseCategory.PRIMARY, DegreeLevel.PRIMARY, CourseMode.FULL_TIME, 60, "Merit based");
                createCourse(dps, "Class 3", "1 Year", 90000.0, "Class 2 completion",
                                CourseCategory.PRIMARY, DegreeLevel.PRIMARY, CourseMode.FULL_TIME, 60, "Merit based");
                createCourse(dps, "Class 4", "1 Year", 95000.0, "Class 3 completion",
                                CourseCategory.PRIMARY, DegreeLevel.UPPER_PRIMARY, CourseMode.FULL_TIME, 60,
                                "Merit based");
                createCourse(dps, "Class 5", "1 Year", 100000.0, "Class 4 completion",
                                CourseCategory.PRIMARY, DegreeLevel.UPPER_PRIMARY, CourseMode.FULL_TIME, 60,
                                "Merit based");

                // Modern School
                Institution modernSchool = createInstitution(
                                "Modern School",
                                "Delhi",
                                "Leading primary school known for holistic education and excellent infrastructure.",
                                1920,
                                "https://www.modernschool.net",
                                4.5,
                                InstitutionType.PRIMARY_SCHOOL,
                                "CBSE Affiliated",
                                "CBSE",
                                "Library, Labs, Sports Complex, Art Studio, Auditorium",
                                null, null, null, 1200, 70,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);

                createCourse(modernSchool, "Primary Classes 1-5", "5 Years", 450000.0, "Age 5-10 years",
                                CourseCategory.PRIMARY, DegreeLevel.PRIMARY, CourseMode.FULL_TIME, 300,
                                "Entrance Test + Interview");

                System.out.println("✓ Created primary schools");
        }

        private void createMiddleSchools() {
                // Kendriya Vidyalaya
                Institution kv = createInstitution(
                                "Kendriya Vidyalaya",
                                "New Delhi",
                                "Central government school providing quality education from Class 6 to 8 with affordable fees.",
                                1963,
                                "https://kvsangathan.nic.in",
                                4.4,
                                InstitutionType.MIDDLE_SCHOOL,
                                "CBSE Affiliated",
                                "KVS",
                                "Library, Science Labs, Computer Lab, Sports Ground, Hostel",
                                null, null, null, 2500, 100,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(kv, "Class 6", "1 Year", 20000.0, "Class 5 pass",
                                CourseCategory.SECONDARY, DegreeLevel.SECONDARY, CourseMode.FULL_TIME, 120,
                                "Registration + Lottery");
                createCourse(kv, "Class 7", "1 Year", 20000.0, "Class 6 pass",
                                CourseCategory.SECONDARY, DegreeLevel.SECONDARY, CourseMode.FULL_TIME, 120,
                                "Merit based");
                createCourse(kv, "Class 8", "1 Year", 20000.0, "Class 7 pass",
                                CourseCategory.SECONDARY, DegreeLevel.SECONDARY, CourseMode.FULL_TIME, 120,
                                "Merit based");

                System.out.println("✓ Created middle schools");
        }

        private void createSecondarySchools() {
                // Springdales School
                Institution springdales = createInstitution(
                                "Springdales School",
                                "New Delhi",
                                "Renowned secondary school offering classes 9-10 with focus on academics and co-curricular activities.",
                                1955,
                                "https://www.springdales.com",
                                4.5,
                                InstitutionType.SECONDARY_SCHOOL,
                                "CBSE Affiliated",
                                "CBSE",
                                "Science Labs, Computer Lab, Library, Sports, Art & Craft",
                                null, null, null, 800, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(springdales, "Class 9", "1 Year", 120000.0, "Class 8 pass",
                                CourseCategory.SECONDARY, DegreeLevel.SECONDARY, CourseMode.FULL_TIME, 80,
                                "Merit based");
                createCourse(springdales, "Class 10", "1 Year", 130000.0, "Class 9 pass",
                                CourseCategory.SECONDARY, DegreeLevel.SECONDARY, CourseMode.FULL_TIME, 80,
                                "Merit based");

                System.out.println("✓ Created secondary schools");
        }

        private void createHigherSecondarySchools() {
                // St. Xavier's School
                Institution stxaviers = createInstitution(
                                "St. Xavier's School",
                                "Mumbai, Maharashtra",
                                "Premium higher secondary school offering classes 11-12 in Science, Commerce, and Arts streams.",
                                1869,
                                "https://www.stxaviers.com",
                                4.7,
                                InstitutionType.HIGHER_SECONDARY_SCHOOL,
                                "State Board / CBSE Affiliated",
                                "State Board, CBSE",
                                "Science Labs, Commerce Lab, Library, Sports Complex, Auditorium",
                                null, null, null, 600, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(stxaviers, "Class 11 Science", "1 Year", 150000.0, "Class 10 pass with 85%+",
                                CourseCategory.SCIENCE, DegreeLevel.HIGHER_SECONDARY, CourseMode.FULL_TIME, 60,
                                "Merit + Entrance");
                createCourse(stxaviers, "Class 11 Commerce", "1 Year", 140000.0, "Class 10 pass with 80%+",
                                CourseCategory.COMMERCE, DegreeLevel.HIGHER_SECONDARY, CourseMode.FULL_TIME, 60,
                                "Merit based");
                createCourse(stxaviers, "Class 11 Arts", "1 Year", 130000.0, "Class 10 pass with 75%+",
                                CourseCategory.ARTS, DegreeLevel.HIGHER_SECONDARY, CourseMode.FULL_TIME, 40,
                                "Merit based");
                createCourse(stxaviers, "Class 12 Science", "1 Year", 160000.0, "Class 11 Science pass",
                                CourseCategory.SCIENCE, DegreeLevel.HIGHER_SECONDARY, CourseMode.FULL_TIME, 60,
                                "Merit based");
                createCourse(stxaviers, "Class 12 Commerce", "1 Year", 150000.0, "Class 11 Commerce pass",
                                CourseCategory.COMMERCE, DegreeLevel.HIGHER_SECONDARY, CourseMode.FULL_TIME, 60,
                                "Merit based");
                createCourse(stxaviers, "Class 12 Arts", "1 Year", 140000.0, "Class 11 Arts pass",
                                CourseCategory.ARTS, DegreeLevel.HIGHER_SECONDARY, CourseMode.FULL_TIME, 40,
                                "Merit based");

                System.out.println("✓ Created higher secondary schools");
        }

        private void createVocationalInstitutes() {
                // National Skill Development Corporation Institute
                Institution nsdc = createInstitution(
                                "NSDC Skill Development Center",
                                "New Delhi",
                                "Vocational training institute offering skill-based courses for employability.",
                                2008,
                                "https://www.nsdcindia.org",
                                4.3,
                                InstitutionType.VOCATIONAL_INSTITUTE,
                                "NSDC Certified",
                                "NSDC, Ministry of Skill Development",
                                "Training Labs, Industry Partnerships, Placement Support",
                                null, null, null, 2000, 120,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(nsdc, "Plumber (General)", "6 Months", 15000.0, "Class 8 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL, CourseMode.FULL_TIME, 50,
                                "Direct Admission");
                createCourse(nsdc, "Electrician", "1 Year", 25000.0, "Class 10 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL, CourseMode.FULL_TIME, 50,
                                "Direct Admission");
                createCourse(nsdc, "Beauty & Wellness", "6 Months", 20000.0, "Class 10 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL, CourseMode.FULL_TIME, 40,
                                "Direct Admission");
                createCourse(nsdc, "Hospitality Services", "1 Year", 30000.0, "Class 12 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL, CourseMode.FULL_TIME, 60,
                                "Direct Admission");

                System.out.println("✓ Created vocational institutes");
        }

        private void createITIs() {
                // Government ITI
                Institution goviiti = createInstitution(
                                "Government Industrial Training Institute",
                                "Bangalore, Karnataka",
                                "Premier ITI offering various technical trades with excellent placement records.",
                                1950,
                                "https://www.iti.karnataka.gov.in",
                                4.2,
                                InstitutionType.ITI,
                                "NCVT Approved",
                                "NCVT, Government of Karnataka",
                                "Workshops, Labs, Hostel, Placement Cell",
                                null, null, null, 500, 35,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(goviiti, "Fitter", "2 Years", 5000.0, "Class 10 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.ITI_COURSE, CourseMode.FULL_TIME, 40,
                                "NCVT Entrance");
                createCourse(goviiti, "Electrician", "2 Years", 5000.0, "Class 10 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.ITI_COURSE, CourseMode.FULL_TIME, 40,
                                "NCVT Entrance");
                createCourse(goviiti, "Welder", "1 Year", 3000.0, "Class 8 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.ITI_COURSE, CourseMode.FULL_TIME, 30,
                                "NCVT Entrance");
                createCourse(goviiti, "Mechanic Motor Vehicle", "2 Years", 5000.0, "Class 10 pass",
                                CourseCategory.VOCATIONAL, DegreeLevel.ITI_COURSE, CourseMode.FULL_TIME, 40,
                                "NCVT Entrance");

                System.out.println("✓ Created ITIs");
        }

        private void createPolytechnics() {
                // Government Polytechnic
                Institution govpoly = createInstitution(
                                "Government Polytechnic",
                                "Pune, Maharashtra",
                                "Leading polytechnic offering diploma programs in engineering and technology.",
                                1958,
                                "https://www.gppune.ac.in",
                                4.4,
                                InstitutionType.POLYTECHNIC,
                                "AICTE Approved",
                                "AICTE, MSBTE",
                                "Engineering Labs, Workshops, Hostel, Library, Sports",
                                null, null, null, 2000, 150,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(govpoly, "Diploma in Mechanical Engineering", "3 Years", 25000.0,
                                "Class 10 pass with 50%+",
                                CourseCategory.DIPLOMA, DegreeLevel.DIPLOMA, CourseMode.FULL_TIME, 120,
                                "MHT CET Polytechnic");
                createCourse(govpoly, "Diploma in Civil Engineering", "3 Years", 25000.0, "Class 10 pass with 50%+",
                                CourseCategory.DIPLOMA, DegreeLevel.DIPLOMA, CourseMode.FULL_TIME, 120,
                                "MHT CET Polytechnic");
                createCourse(govpoly, "Diploma in Computer Engineering", "3 Years", 30000.0, "Class 10 pass with 50%+",
                                CourseCategory.COMPUTER_SCIENCE, DegreeLevel.DIPLOMA, CourseMode.FULL_TIME, 120,
                                "MHT CET Polytechnic");
                createCourse(govpoly, "Diploma in Electronics Engineering", "3 Years", 28000.0,
                                "Class 10 pass with 50%+",
                                CourseCategory.ENGINEERING, DegreeLevel.DIPLOMA, CourseMode.FULL_TIME, 120,
                                "MHT CET Polytechnic");

                System.out.println("✓ Created polytechnics");
        }

        private void createAdditionalUniversities() {
                // Jawaharlal Nehru University
                Institution jnu = createInstitution(
                                "Jawaharlal Nehru University",
                                "New Delhi",
                                "Premier central university known for research and diverse academic programs.",
                                1969,
                                "https://www.jnu.ac.in",
                                4.6,
                                InstitutionType.UNIVERSITY,
                                "NAAC A++",
                                "UGC",
                                "Central Library, Research Centers, Hostels, Sports Complex",
                                null, null, null, 8000, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(jnu, "B.A. (Hons) Political Science", "3 Years", 50000.0, "Class 12th + CUET",
                                CourseCategory.ARTS, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "CUET");
                createCourse(jnu, "M.A. International Relations", "2 Years", 30000.0, "Bachelor's degree",
                                CourseCategory.ARTS, DegreeLevel.PG, CourseMode.FULL_TIME, 60, "JNU Entrance");
                createCourse(jnu, "M.Phil International Studies", "1 Year", 20000.0, "Master's degree",
                                CourseCategory.ARTS, DegreeLevel.PG, CourseMode.FULL_TIME, 30,
                                "JNU Entrance + Interview");
                createCourse(jnu, "Ph.D. Political Science", "3-5 Years", 15000.0, "M.Phil/Master's with 55%+",
                                CourseCategory.ARTS, DegreeLevel.DOCTORATE, CourseMode.FULL_TIME, 20,
                                "JNU Entrance + Interview");

                // Note: Delhi University (du) already created in createInstitutions() method
                // Additional courses will be added via addAllArtsCourses, addAllScienceCourses,
                // etc.

                System.out.println("✓ Created additional universities");
        }

        // ==================== COMPREHENSIVE COURSES FOR STUDY & BUSINESS
        // ====================

        private void addAllEngineeringCourses() {
                // Get or create a comprehensive engineering institution
                Institution engInst = institutionRepository.findByNameContainingIgnoreCase("New Horizon").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "Indian Institute of Engineering",
                                                "Bangalore, Karnataka",
                                                "Comprehensive engineering institute offering all engineering disciplines.",
                                                2000, "https://www.iie.edu", 4.4,
                                                InstitutionType.INSTITUTE, "NAAC A", "AICTE",
                                                "All Engineering Labs, Workshops, Library", 90.0, 35.0, 12.0,
                                                3000, 250,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                // Computer Science & IT
                createCourse(engInst, "B.Tech Computer Science Engineering", "4 Years", 600000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.COMPUTER_SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "JEE Main");
                createCourse(engInst, "B.Tech Information Technology", "4 Years", 580000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.INFORMATION_TECHNOLOGY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "JEE Main");
                createCourse(engInst, "B.Tech Artificial Intelligence", "4 Years", 750000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ARTIFICIAL_INTELLIGENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "JEE Main");
                createCourse(engInst, "B.Tech Data Science", "4 Years", 700000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.DATA_SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "JEE Main");
                createCourse(engInst, "B.Tech Cyber Security", "4 Years", 680000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.CYBER_SECURITY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "JEE Main");
                createCourse(engInst, "M.Tech Computer Science", "2 Years", 300000.0,
                                "B.Tech CSE + GATE", CourseCategory.COMPUTER_SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "GATE");
                createCourse(engInst, "M.Tech Data Science", "2 Years", 350000.0,
                                "B.Tech + GATE", CourseCategory.DATA_SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "GATE");

                // Mechanical Engineering
                createCourse(engInst, "B.Tech Mechanical Engineering", "4 Years", 550000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 150, "JEE Main");
                createCourse(engInst, "B.Tech Mechanical Engineering (Automobile)", "4 Years", 600000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "JEE Main");
                createCourse(engInst, "M.Tech Mechanical Engineering", "2 Years", 280000.0,
                                "B.Tech Mechanical + GATE", CourseCategory.ENGINEERING, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 50, "GATE");

                // Civil Engineering
                createCourse(engInst, "B.Tech Civil Engineering", "4 Years", 500000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "JEE Main");
                createCourse(engInst, "M.Tech Structural Engineering", "2 Years", 250000.0,
                                "B.Tech Civil + GATE", CourseCategory.ENGINEERING, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "GATE");

                // Electronics & Communication
                createCourse(engInst, "B.Tech Electronics & Communication Engineering", "4 Years", 580000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "JEE Main");
                createCourse(engInst, "B.Tech Electronics Engineering", "4 Years", 560000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "JEE Main");

                // Electrical Engineering
                createCourse(engInst, "B.Tech Electrical Engineering", "4 Years", 570000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 110, "JEE Main");
                createCourse(engInst, "B.Tech Electrical & Electronics Engineering", "4 Years", 580000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "JEE Main");

                // Chemical Engineering
                createCourse(engInst, "B.Tech Chemical Engineering", "4 Years", 550000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "JEE Main");

                // Other Engineering Branches
                createCourse(engInst, "B.Tech Aeronautical Engineering", "4 Years", 800000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.AVIATION, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "JEE Main");
                createCourse(engInst, "B.Tech Aerospace Engineering", "4 Years", 850000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.AVIATION, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 30, "JEE Main");
                createCourse(engInst, "B.Tech Biotechnology", "4 Years", 600000.0,
                                "Class 12th PCB/PCM + JEE Main", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "JEE Main");
                createCourse(engInst, "B.Tech Environmental Engineering", "4 Years", 550000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENVIRONMENTAL_SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "JEE Main");

                // Additional Engineering Specializations
                createCourse(engInst, "B.Tech Electronics & Telecommunication", "4 Years", 590000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "JEE Main");
                createCourse(engInst, "B.Tech Instrumentation Engineering", "4 Years", 560000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "JEE Main");
                createCourse(engInst, "B.Tech Production Engineering", "4 Years", 540000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 70, "JEE Main");
                createCourse(engInst, "B.Tech Industrial Engineering", "4 Years", 550000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "JEE Main");
                createCourse(engInst, "B.Tech Textile Engineering", "4 Years", 500000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "JEE Main");
                createCourse(engInst, "M.Tech VLSI Design", "2 Years", 320000.0,
                                "B.Tech ECE + GATE", CourseCategory.ENGINEERING, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "GATE");
                createCourse(engInst, "M.Tech Power Systems", "2 Years", 290000.0,
                                "B.Tech Electrical + GATE", CourseCategory.ENGINEERING, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "GATE");

                System.out.println("✓ Added all engineering courses");
        }

        private void addAllBusinessCourses() {
                // Get or create comprehensive business institution
                Institution bizInst = institutionRepository.findByNameContainingIgnoreCase("Christ").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "National Business School",
                                                "Mumbai, Maharashtra",
                                                "Premier business school offering all business and management courses.",
                                                1990, "https://www.nbs.edu", 4.5,
                                                InstitutionType.COLLEGE, "NAAC A+", "AICTE, UGC",
                                                "Business Labs, Library, Corporate Connections", 95.0, 45.0, 18.0,
                                                2500, 180,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                // Undergraduate Business Courses
                createCourse(bizInst, "BBA - Bachelor of Business Administration", "3 Years", 400000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 180, "Entrance Test");
                createCourse(bizInst, "BBA (Hons) - Finance", "3 Years", 450000.0,
                                "Class 12th Commerce/Science", CourseCategory.FINANCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(bizInst, "BBA (Hons) - Marketing", "3 Years", 450000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(bizInst, "BBA (Hons) - Human Resource Management", "3 Years", 420000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(bizInst, "BBA (Hons) - International Business", "3 Years", 480000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "Entrance Test");
                createCourse(bizInst, "BBA (Hons) - Entrepreneurship", "3 Years", 460000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "Entrance Test");

                // Postgraduate Business Courses
                createCourse(bizInst, "MBA - Master of Business Administration", "2 Years", 1200000.0,
                                "Bachelor's degree + CAT/MAT/XAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 120, "CAT/MAT/XAT");
                createCourse(bizInst, "MBA - Finance", "2 Years", 1300000.0,
                                "Bachelor's degree + CAT", CourseCategory.FINANCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "CAT");
                createCourse(bizInst, "MBA - Marketing", "2 Years", 1250000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "CAT");
                createCourse(bizInst, "MBA - Human Resource Management", "2 Years", 1200000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "CAT");
                createCourse(bizInst, "MBA - Operations Management", "2 Years", 1250000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "CAT");
                createCourse(bizInst, "MBA - International Business", "2 Years", 1400000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "CAT");
                createCourse(bizInst, "MBA - Business Analytics", "2 Years", 1350000.0,
                                "Bachelor's degree + CAT", CourseCategory.DATA_SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "CAT");
                createCourse(bizInst, "MBA - Digital Marketing", "2 Years", 1150000.0,
                                "Bachelor's degree + CAT/MAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "CAT/MAT");
                createCourse(bizInst, "MBA - Entrepreneurship", "2 Years", 1300000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "CAT");
                createCourse(bizInst, "Executive MBA", "2 Years", 1500000.0,
                                "Bachelor's + 3 years work experience", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.PART_TIME, 50, "EMAT + Interview");
                createCourse(bizInst, "PGDM - Post Graduate Diploma in Management", "2 Years", 1000000.0,
                                "Bachelor's degree + CAT/MAT", CourseCategory.MBA, DegreeLevel.PG_DIPLOMA,
                                CourseMode.FULL_TIME, 100, "CAT/MAT");

                // Commerce & Accounting Courses
                createCourse(bizInst, "B.Com - Bachelor of Commerce", "3 Years", 80000.0,
                                "Class 12th Commerce", CourseCategory.COMMERCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 200, "Merit based");
                createCourse(bizInst, "B.Com (Hons)", "3 Years", 120000.0,
                                "Class 12th Commerce with 85%+", CourseCategory.COMMERCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 150, "Entrance Test");
                createCourse(bizInst, "B.Com - Accounting & Finance", "3 Years", 150000.0,
                                "Class 12th Commerce", CourseCategory.ACCOUNTING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "Entrance Test");
                createCourse(bizInst, "M.Com - Master of Commerce", "2 Years", 60000.0,
                                "B.Com degree", CourseCategory.COMMERCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 80, "Entrance Test");

                // Professional Accounting Courses
                createCourse(bizInst, "CA - Chartered Accountancy", "3-5 Years", 200000.0,
                                "Class 12th pass", CourseCategory.ACCOUNTING, DegreeLevel.PROFESSIONAL,
                                CourseMode.FULL_TIME, 500, "CA Foundation");
                createCourse(bizInst, "CMA - Cost and Management Accountancy", "3-4 Years", 150000.0,
                                "Class 12th pass", CourseCategory.ACCOUNTING, DegreeLevel.PROFESSIONAL,
                                CourseMode.FULL_TIME, 300, "CMA Foundation");
                createCourse(bizInst, "CS - Company Secretary", "3-4 Years", 180000.0,
                                "Class 12th pass", CourseCategory.BUSINESS_STUDIES, DegreeLevel.PROFESSIONAL,
                                CourseMode.FULL_TIME, 250, "CS Foundation");

                // Finance & Economics
                createCourse(bizInst, "B.A. (Hons) Economics", "3 Years", 100000.0,
                                "Class 12th any stream", CourseCategory.ECONOMICS, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "CUET/Entrance");
                createCourse(bizInst, "M.A. Economics", "2 Years", 80000.0,
                                "B.A. Economics/B.Com", CourseCategory.ECONOMICS, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(bizInst, "M.Sc Finance", "2 Years", 500000.0,
                                "Bachelor's degree with Mathematics", CourseCategory.FINANCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "Entrance Test");

                // Additional Business Specializations
                createCourse(bizInst, "BBA - Retail Management", "3 Years", 420000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "Entrance Test");
                createCourse(bizInst, "BBA - Supply Chain Management", "3 Years", 430000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "Entrance Test");
                createCourse(bizInst, "BBA - E-Commerce", "3 Years", 440000.0,
                                "Class 12th any stream", CourseCategory.BUSINESS_STUDIES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "Entrance Test");
                createCourse(bizInst, "MBA - Healthcare Management", "2 Years", 1100000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "CAT");
                createCourse(bizInst, "MBA - Agri-Business Management", "2 Years", 1050000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "CAT");
                createCourse(bizInst, "MBA - Real Estate Management", "2 Years", 1150000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "CAT");
                createCourse(bizInst, "MBA - Logistics & Supply Chain", "2 Years", 1250000.0,
                                "Bachelor's degree + CAT", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 35, "CAT");

                System.out.println("✓ Added all business courses");
        }

        private void addAllMedicalCourses() {
                Institution medInst = institutionRepository.findByNameContainingIgnoreCase("AIIMS").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "All India Institute of Medical Sciences",
                                                "New Delhi",
                                                "India's premier medical institute.",
                                                1956, "https://www.aiims.edu", 4.9,
                                                InstitutionType.INSTITUTE, "NAAC A++", "MCI",
                                                "Hospital, Research Centers", 98.0, 25.0, 15.0,
                                                3000, 2500,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                // Undergraduate Medical
                createCourse(medInst, "MBBS - Bachelor of Medicine, Bachelor of Surgery", "5.5 Years", 10000.0,
                                "Class 12th PCB + NEET UG", CourseCategory.MEDICAL, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 150, "NEET UG");
                createCourse(medInst, "BDS - Bachelor of Dental Surgery", "5 Years", 8000.0,
                                "Class 12th PCB + NEET UG", CourseCategory.MEDICAL, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "NEET UG");
                createCourse(medInst, "B.Pharm - Bachelor of Pharmacy", "4 Years", 300000.0,
                                "Class 12th PCB/PCM + NEET UG/State Entrance", CourseCategory.PHARMACY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "NEET UG/State Entrance");
                createCourse(medInst, "BPT - Bachelor of Physiotherapy", "4.5 Years", 400000.0,
                                "Class 12th PCB", CourseCategory.PHYSIOTHERAPY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "NEET UG/Entrance");
                createCourse(medInst, "B.Sc Nursing", "4 Years", 250000.0,
                                "Class 12th PCB", CourseCategory.NURSING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "NEET UG/Entrance");
                createCourse(medInst, "BAMS - Bachelor of Ayurvedic Medicine", "5.5 Years", 150000.0,
                                "Class 12th PCB + NEET UG", CourseCategory.AYUSH, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "NEET UG");
                createCourse(medInst, "BHMS - Bachelor of Homeopathic Medicine", "5.5 Years", 120000.0,
                                "Class 12th PCB + NEET UG", CourseCategory.AYUSH, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "NEET UG");
                createCourse(medInst, "BVSc - Bachelor of Veterinary Science", "5 Years", 200000.0,
                                "Class 12th PCB + NEET UG", CourseCategory.VETERINARY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "NEET UG");

                // Postgraduate Medical
                createCourse(medInst, "MD - Doctor of Medicine", "3 Years", 50000.0,
                                "MBBS + NEET PG", CourseCategory.MEDICAL, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 50, "NEET PG");
                createCourse(medInst, "MS - Master of Surgery", "3 Years", 60000.0,
                                "MBBS + NEET PG", CourseCategory.MEDICAL, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "NEET PG");
                createCourse(medInst, "M.Pharm", "2 Years", 300000.0,
                                "B.Pharm", CourseCategory.PHARMACY, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "GPAT");
                createCourse(medInst, "MPT - Master of Physiotherapy", "2 Years", 250000.0,
                                "BPT", CourseCategory.PHYSIOTHERAPY, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "Entrance Test");
                createCourse(medInst, "M.Sc Nursing", "2 Years", 200000.0,
                                "B.Sc Nursing", CourseCategory.NURSING, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "Entrance Test");

                System.out.println("✓ Added all medical courses");
        }

        private void addAllArtsCourses() {
                Institution artsInst = institutionRepository.findByNameContainingIgnoreCase("Delhi University").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "University of Delhi",
                                                "New Delhi",
                                                "Premier central university.",
                                                1922, "http://du.ac.in", 4.5,
                                                InstitutionType.UNIVERSITY, "NAAC A++", "UGC",
                                                "Multiple Colleges, Libraries", 85.0, 12.0, 6.5,
                                                132000, 9000,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                // Languages & Literature
                createCourse(artsInst, "B.A. (Hons) English Literature", "3 Years", 50000.0,
                                "Class 12th any stream", CourseCategory.ARTS, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 150, "CUET");
                createCourse(artsInst, "B.A. (Hons) Hindi", "3 Years", 45000.0,
                                "Class 12th any stream", CourseCategory.LANGUAGES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "CUET");
                createCourse(artsInst, "B.A. (Hons) Sanskrit", "3 Years", 40000.0,
                                "Class 12th any stream", CourseCategory.LANGUAGES, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "CUET");
                createCourse(artsInst, "M.A. English", "2 Years", 40000.0,
                                "B.A. English", CourseCategory.ARTS, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 80, "Entrance Test");

                // History & Geography
                createCourse(artsInst, "B.A. (Hons) History", "3 Years", 45000.0,
                                "Class 12th any stream", CourseCategory.HISTORY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "CUET");
                createCourse(artsInst, "B.A. (Hons) Geography", "3 Years", 50000.0,
                                "Class 12th any stream", CourseCategory.GEOGRAPHY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "CUET");
                createCourse(artsInst, "M.A. History", "2 Years", 40000.0,
                                "B.A. History", CourseCategory.HISTORY, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 50, "Entrance Test");

                // Political Science & Sociology
                createCourse(artsInst, "B.A. (Hons) Political Science", "3 Years", 48000.0,
                                "Class 12th any stream", CourseCategory.POLITICAL_SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "CUET");
                createCourse(artsInst, "B.A. (Hons) Sociology", "3 Years", 47000.0,
                                "Class 12th any stream", CourseCategory.SOCIOLOGY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "CUET");
                createCourse(artsInst, "M.A. Political Science", "2 Years", 42000.0,
                                "B.A. Political Science", CourseCategory.POLITICAL_SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");

                // Psychology
                createCourse(artsInst, "B.A. (Hons) Psychology", "3 Years", 60000.0,
                                "Class 12th any stream", CourseCategory.PSYCHOLOGY, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "CUET");
                createCourse(artsInst, "M.A. Psychology", "2 Years", 50000.0,
                                "B.A. Psychology", CourseCategory.PSYCHOLOGY, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "Entrance Test");

                // Fine Arts
                createCourse(artsInst, "B.F.A. - Bachelor of Fine Arts", "4 Years", 200000.0,
                                "Class 12th + Portfolio", CourseCategory.FINE_ARTS, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "Entrance + Portfolio");
                createCourse(artsInst, "M.F.A. - Master of Fine Arts", "2 Years", 150000.0,
                                "B.F.A.", CourseCategory.FINE_ARTS, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "Entrance + Portfolio");

                System.out.println("✓ Added all arts courses");
        }

        private void addAllScienceCourses() {
                Institution sciInst = institutionRepository.findByNameContainingIgnoreCase("Delhi University").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "University of Delhi",
                                                "New Delhi",
                                                "Premier central university.",
                                                1922, "http://du.ac.in", 4.5,
                                                InstitutionType.UNIVERSITY, "NAAC A++", "UGC",
                                                "Multiple Colleges, Libraries", 85.0, 12.0, 6.5,
                                                132000, 9000,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                // Pure Sciences
                createCourse(sciInst, "B.Sc (Hons) Physics", "3 Years", 60000.0,
                                "Class 12th Science PCM", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 150, "CUET");
                createCourse(sciInst, "B.Sc (Hons) Chemistry", "3 Years", 65000.0,
                                "Class 12th Science PCM", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 150, "CUET");
                createCourse(sciInst, "B.Sc (Hons) Mathematics", "3 Years", 55000.0,
                                "Class 12th Science PCM", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "CUET");
                createCourse(sciInst, "B.Sc (Hons) Biology", "3 Years", 60000.0,
                                "Class 12th Science PCB", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "CUET");
                createCourse(sciInst, "B.Sc (Hons) Zoology", "3 Years", 58000.0,
                                "Class 12th Science PCB", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "CUET");
                createCourse(sciInst, "B.Sc (Hons) Botany", "3 Years", 57000.0,
                                "Class 12th Science PCB", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "CUET");
                createCourse(sciInst, "B.Sc Biotechnology", "3 Years", 150000.0,
                                "Class 12th Science PCB/PCM", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "CUET/Entrance");
                createCourse(sciInst, "B.Sc Microbiology", "3 Years", 120000.0,
                                "Class 12th Science PCB", CourseCategory.SCIENCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "CUET/Entrance");

                // Postgraduate Sciences
                createCourse(sciInst, "M.Sc Physics", "2 Years", 50000.0,
                                "B.Sc Physics", CourseCategory.SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(sciInst, "M.Sc Chemistry", "2 Years", 52000.0,
                                "B.Sc Chemistry", CourseCategory.SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(sciInst, "M.Sc Mathematics", "2 Years", 48000.0,
                                "B.Sc Mathematics", CourseCategory.SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 50, "Entrance Test");
                createCourse(sciInst, "M.Sc Biotechnology", "2 Years", 120000.0,
                                "B.Sc Biotechnology", CourseCategory.SCIENCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "Entrance Test");

                System.out.println("✓ Added all science courses");
        }

        private void addAllCommerceCourses() {
                Institution commInst = institutionRepository.findByNameContainingIgnoreCase("Delhi University").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "University of Delhi",
                                                "New Delhi",
                                                "Premier central university.",
                                                1922, "http://du.ac.in", 4.5,
                                                InstitutionType.UNIVERSITY, "NAAC A++", "UGC",
                                                "Multiple Colleges, Libraries", 85.0, 12.0, 6.5,
                                                132000, 9000,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                createCourse(commInst, "B.Com (Hons)", "3 Years", 50000.0,
                                "Class 12th Commerce", CourseCategory.COMMERCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 200, "CUET");
                createCourse(commInst, "B.Com - General", "3 Years", 40000.0,
                                "Class 12th Commerce", CourseCategory.COMMERCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 300, "Merit based");
                createCourse(commInst, "B.Com - Accounting & Taxation", "3 Years", 80000.0,
                                "Class 12th Commerce", CourseCategory.ACCOUNTING, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "Entrance Test");
                createCourse(commInst, "B.Com - Banking & Insurance", "3 Years", 90000.0,
                                "Class 12th Commerce", CourseCategory.FINANCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "Entrance Test");
                createCourse(commInst, "B.Com - Financial Markets", "3 Years", 100000.0,
                                "Class 12th Commerce", CourseCategory.FINANCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "Entrance Test");
                createCourse(commInst, "M.Com", "2 Years", 60000.0,
                                "B.Com", CourseCategory.COMMERCE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 100, "Entrance Test");

                System.out.println("✓ Added all commerce courses");
        }

        private void addAllProfessionalCourses() {
                // Law
                Institution lawInst = createInstitution(
                                "National Law School",
                                "Bangalore, Karnataka",
                                "Premier law school offering comprehensive law programs.",
                                1987, "https://www.nls.ac.in", 4.7,
                                InstitutionType.INSTITUTE, "NAAC A++", "UGC, BCI",
                                "Moot Court, Library, Legal Aid Clinic", null, null, null,
                                1500, 120,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(lawInst, "BA LLB (Hons)", "5 Years", 800000.0,
                                "Class 12th + CLAT", CourseCategory.LAW, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "CLAT");
                createCourse(lawInst, "BBA LLB (Hons)", "5 Years", 850000.0,
                                "Class 12th + CLAT", CourseCategory.LAW, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "CLAT");
                createCourse(lawInst, "LLM - Master of Laws", "1 Year", 400000.0,
                                "LLB degree", CourseCategory.LAW, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 60, "CLAT PG");

                // Architecture
                Institution archInst = createInstitution(
                                "School of Planning and Architecture",
                                "New Delhi",
                                "Premier architecture and planning institute.",
                                1959, "https://www.spa.ac.in", 4.6,
                                InstitutionType.INSTITUTE, "NAAC A++", "AICTE, UGC",
                                "Design Studios, Labs, Model Making Workshop", null, null, null,
                                1200, 90,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(archInst, "B.Arch - Bachelor of Architecture", "5 Years", 600000.0,
                                "Class 12th PCM + NATA", CourseCategory.ARCHITECTURE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "NATA + JEE Main");
                createCourse(archInst, "M.Arch - Master of Architecture", "2 Years", 300000.0,
                                "B.Arch", CourseCategory.ARCHITECTURE, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "Entrance Test");

                // Design
                Institution designInst = createInstitution(
                                "National Institute of Design",
                                "Ahmedabad, Gujarat",
                                "Premier design institute offering various design programs.",
                                1961, "https://www.nid.edu", 4.8,
                                InstitutionType.INSTITUTE, "NAAC A++", "Government of India",
                                "Design Labs, Workshops, Exhibition Spaces", null, null, null,
                                1000, 80,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(designInst, "B.Des - Bachelor of Design", "4 Years", 800000.0,
                                "Class 12th + NID Entrance", CourseCategory.DESIGN, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "NID Entrance");
                createCourse(designInst, "B.Des - Communication Design", "4 Years", 850000.0,
                                "Class 12th + NID Entrance", CourseCategory.DESIGN, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "NID Entrance");
                createCourse(designInst, "B.Des - Industrial Design", "4 Years", 820000.0,
                                "Class 12th + NID Entrance", CourseCategory.DESIGN, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 30, "NID Entrance");
                createCourse(designInst, "M.Des - Master of Design", "2.5 Years", 500000.0,
                                "Bachelor's degree + NID Entrance", CourseCategory.DESIGN, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "NID Entrance");

                // Fashion
                createCourse(designInst, "B.Des - Fashion Design", "4 Years", 900000.0,
                                "Class 12th + NIFT Entrance", CourseCategory.FASHION, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "NIFT Entrance");
                createCourse(designInst, "M.Des - Fashion Design", "2 Years", 600000.0,
                                "B.Des Fashion", CourseCategory.FASHION, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "NIFT Entrance");

                // Journalism & Mass Communication
                Institution mediaInst = createInstitution(
                                "Indian Institute of Mass Communication",
                                "New Delhi",
                                "Premier institute for journalism and mass communication.",
                                1965, "https://www.iimc.nic.in", 4.5,
                                InstitutionType.INSTITUTE, "NAAC A+", "Government of India",
                                "News Rooms, Studio, Radio Station", null, null, null,
                                800, 60,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(mediaInst, "BA (Hons) Journalism & Mass Communication", "3 Years", 200000.0,
                                "Class 12th any stream", CourseCategory.JOURNALISM, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "Entrance Test");
                createCourse(mediaInst, "MA Journalism", "2 Years", 150000.0,
                                "Bachelor's degree", CourseCategory.JOURNALISM, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 50, "Entrance Test");
                createCourse(mediaInst, "MA Mass Communication", "2 Years", 160000.0,
                                "Bachelor's degree", CourseCategory.MASS_COMMUNICATION, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 40, "Entrance Test");

                // Film & TV
                createCourse(mediaInst, "B.A. Film & Television Production", "3 Years", 400000.0,
                                "Class 12th any stream", CourseCategory.FILM_TV, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "Entrance + Portfolio");
                createCourse(mediaInst, "M.A. Film Studies", "2 Years", 300000.0,
                                "Bachelor's degree", CourseCategory.FILM_TV, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 25, "Entrance + Portfolio");

                // Hotel Management
                Institution hotelInst = createInstitution(
                                "Institute of Hotel Management",
                                "Mumbai, Maharashtra",
                                "Premier hotel management institute offering hospitality programs.",
                                1954, "https://www.ihmctan.edu", 4.4,
                                InstitutionType.INSTITUTE, "NAAC A", "AICTE, NCHMCT",
                                "Training Kitchens, Restaurant, Hostel", 95.0, 20.0, 8.0,
                                600, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(hotelInst, "B.Sc Hospitality & Hotel Administration", "3 Years", 600000.0,
                                "Class 12th any stream", CourseCategory.HOTEL_MANAGEMENT, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 120, "NCHMCT JEE");
                createCourse(hotelInst, "BHM - Bachelor of Hotel Management", "4 Years", 700000.0,
                                "Class 12th any stream", CourseCategory.HOTEL_MANAGEMENT, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 80, "NCHMCT JEE");
                createCourse(hotelInst, "M.Sc Hospitality Administration", "2 Years", 400000.0,
                                "BHM/B.Sc Hotel Management", CourseCategory.HOTEL_MANAGEMENT, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "Entrance Test");

                // Aviation
                Institution avInst = createInstitution(
                                "Indira Gandhi Rashtriya Uran Akademi",
                                "Uttar Pradesh",
                                "Premier aviation training institute.",
                                1985, "https://www.igrua.gov.in", 4.5,
                                InstitutionType.INSTITUTE, "DGCA Approved", "Ministry of Civil Aviation",
                                "Aircraft, Simulators, Training Facilities", null, null, null,
                                500, 40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(avInst, "B.Tech Aeronautical Engineering", "4 Years", 1500000.0,
                                "Class 12th PCM + JEE Main", CourseCategory.AVIATION, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 40, "JEE Main");
                createCourse(avInst, "Commercial Pilot License (CPL)", "18 Months", 2000000.0,
                                "Class 12th PCM", CourseCategory.AVIATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 30, "DGCA Medical + Entrance");
                createCourse(avInst, "Airline Transport Pilot License (ATPL)", "2 Years", 2500000.0,
                                "CPL + 1500 hours flying", CourseCategory.AVIATION, DegreeLevel.ADVANCED_CERTIFICATE,
                                CourseMode.FULL_TIME, 20, "DGCA Requirements");

                // Music & Dance
                Institution musicInst = createInstitution(
                                "Sangeet Natak Akademi",
                                "New Delhi",
                                "Premier institute for performing arts.",
                                1953, "https://www.sangeetnatak.gov.in", 4.3,
                                InstitutionType.INSTITUTE, "NAAC A", "Ministry of Culture",
                                "Auditoriums, Practice Rooms, Recording Studio", null, null, null,
                                400, 35,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);

                createCourse(musicInst, "B.A. (Hons) Music", "3 Years", 150000.0,
                                "Class 12th + Audition", CourseCategory.MUSIC, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 60, "Entrance + Audition");
                createCourse(musicInst, "B.A. (Hons) Dance", "3 Years", 140000.0,
                                "Class 12th + Audition", CourseCategory.DANCE, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 50, "Entrance + Audition");
                createCourse(musicInst, "M.A. Music", "2 Years", 120000.0,
                                "B.A. Music", CourseCategory.MUSIC, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 30, "Entrance + Audition");

                // Sports
                Institution sportsInst = createInstitution(
                                "National Institute of Sports",
                                "Patiala, Punjab",
                                "Premier sports training and education institute.",
                                1961, "https://www.nis.gov.in", 4.2,
                                InstitutionType.INSTITUTE, "Government Approved", "Sports Authority of India",
                                "Sports Complex, Training Facilities, Hostel", null, null, null,
                                300, 30,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                createCourse(sportsInst, "B.P.Ed - Bachelor of Physical Education", "3 Years", 80000.0,
                                "Class 12th + Sports Proficiency", CourseCategory.SPORTS, DegreeLevel.UG,
                                CourseMode.FULL_TIME, 100, "Entrance + Sports Test");
                createCourse(sportsInst, "M.P.Ed - Master of Physical Education", "2 Years", 60000.0,
                                "B.P.Ed", CourseCategory.SPORTS, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 50, "Entrance + Sports Test");

                System.out.println("✓ Added all professional courses");
        }

        private void addAllSkillDevelopmentCourses() {
                Institution skillInst = institutionRepository.findByNameContainingIgnoreCase("NSDC").stream()
                                .findFirst()
                                .orElseGet(() -> createInstitution(
                                                "National Skill Development Center",
                                                "New Delhi",
                                                "Comprehensive skill development and vocational training center.",
                                                2008, "https://www.nsdcindia.org", 4.3,
                                                InstitutionType.VOCATIONAL_INSTITUTE, "NSDC Certified",
                                                "NSDC, Ministry of Skill Development",
                                                "Training Labs, Industry Partnerships", null, null, null,
                                                2000, 120,
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                                true, true));

                // IT & Computer Skills
                createCourse(skillInst, "Full Stack Web Development", "6 Months", 50000.0,
                                "Class 12th pass", CourseCategory.SKILL_DEVELOPMENT, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 60, "Direct Admission");
                createCourse(skillInst, "Data Analytics with Python", "4 Months", 40000.0,
                                "Class 12th pass", CourseCategory.DATA_SCIENCE, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 40, "Direct Admission");
                createCourse(skillInst, "Digital Marketing", "3 Months", 30000.0,
                                "Class 12th pass", CourseCategory.SKILL_DEVELOPMENT, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 50, "Direct Admission");
                createCourse(skillInst, "UI/UX Design", "4 Months", 45000.0,
                                "Class 12th pass", CourseCategory.DESIGN, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 30, "Direct Admission");
                createCourse(skillInst, "Cloud Computing (AWS)", "6 Months", 60000.0,
                                "Class 12th pass", CourseCategory.INFORMATION_TECHNOLOGY, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 40, "Direct Admission");
                createCourse(skillInst, "Cybersecurity Fundamentals", "5 Months", 55000.0,
                                "Class 12th pass", CourseCategory.CYBER_SECURITY, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 35, "Direct Admission");

                // Business Skills
                createCourse(skillInst, "Business Communication", "2 Months", 20000.0,
                                "Class 12th pass", CourseCategory.BUSINESS_STUDIES, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 50, "Direct Admission");
                createCourse(skillInst, "Entrepreneurship & Start-up Management", "6 Months", 70000.0,
                                "Class 12th pass", CourseCategory.BUSINESS_STUDIES, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 40, "Direct Admission");
                createCourse(skillInst, "Financial Planning & Investment", "3 Months", 35000.0,
                                "Class 12th pass", CourseCategory.FINANCE, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 30, "Direct Admission");
                createCourse(skillInst, "Sales & Marketing", "4 Months", 40000.0,
                                "Class 12th pass", CourseCategory.BUSINESS_STUDIES, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 50, "Direct Admission");

                // Trades & Crafts
                createCourse(skillInst, "Plumber (General)", "6 Months", 15000.0,
                                "Class 8 pass", CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL,
                                CourseMode.FULL_TIME, 50, "Direct Admission");
                createCourse(skillInst, "Electrician", "1 Year", 25000.0,
                                "Class 10 pass", CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL,
                                CourseMode.FULL_TIME, 50, "Direct Admission");
                createCourse(skillInst, "Welder", "6 Months", 20000.0,
                                "Class 8 pass", CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL,
                                CourseMode.FULL_TIME, 40, "Direct Admission");
                createCourse(skillInst, "Beauty & Wellness", "6 Months", 30000.0,
                                "Class 10 pass", CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL,
                                CourseMode.FULL_TIME, 40, "Direct Admission");
                createCourse(skillInst, "Tailoring & Fashion Designing", "1 Year", 35000.0,
                                "Class 10 pass", CourseCategory.FASHION, DegreeLevel.VOCATIONAL,
                                CourseMode.FULL_TIME, 30, "Direct Admission");
                createCourse(skillInst, "Carpentry", "6 Months", 22000.0,
                                "Class 8 pass", CourseCategory.VOCATIONAL, DegreeLevel.VOCATIONAL,
                                CourseMode.FULL_TIME, 35, "Direct Admission");

                System.out.println("✓ Added all skill development courses");
        }

        private void addAllCertificationCourses() {
                Institution certInst = createInstitution(
                                "Professional Certification Institute",
                                "Hyderabad, Telangana",
                                "Leading certification training provider for professional courses.",
                                2010, "https://www.pci.edu", 4.4,
                                InstitutionType.INSTITUTE, "Industry Certified", "Various Certifying Bodies",
                                "Labs, Study Materials, Online Support", null, null, null,
                                1500, 100,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);

                // IT Certifications
                createCourse(certInst, "Microsoft Azure Certification", "2 Months", 35000.0,
                                "Basic IT knowledge", CourseCategory.CERTIFICATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 50, "Direct Admission");
                createCourse(certInst, "Oracle Database Administrator", "3 Months", 45000.0,
                                "Class 12th + IT Background", CourseCategory.CERTIFICATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 40, "Direct Admission");
                createCourse(certInst, "Cisco CCNA", "3 Months", 40000.0,
                                "Class 12th", CourseCategory.CERTIFICATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 45, "Direct Admission");
                createCourse(certInst, "PMP - Project Management Professional", "2 Months", 50000.0,
                                "Bachelor's + Experience", CourseCategory.CERTIFICATION,
                                DegreeLevel.ADVANCED_CERTIFICATE,
                                CourseMode.FULL_TIME, 30, "Direct Admission");
                createCourse(certInst, "Six Sigma Green Belt", "1 Month", 25000.0,
                                "Bachelor's degree", CourseCategory.CERTIFICATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 40, "Direct Admission");

                // Business Certifications
                createCourse(certInst, "HR Certification (HRCI)", "2 Months", 30000.0,
                                "Bachelor's degree", CourseCategory.CERTIFICATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 35, "Direct Admission");
                createCourse(certInst, "Supply Chain Management Certification", "3 Months", 40000.0,
                                "Bachelor's degree", CourseCategory.CERTIFICATION, DegreeLevel.CERTIFICATE,
                                CourseMode.FULL_TIME, 30, "Direct Admission");

                System.out.println("✓ Added all certification courses");
        }

        private void addAllOnlineAndDistanceCourses() {
                // Online courses to be added separately
        }

        private void createNurserySchoolDetails(Institution institution, String curriculum, Integer minAge,
                        Integer maxAge,
                        String playArea, String activities, String safetyMeasures, Boolean hasTransport,
                        Boolean hasMeals,
                        Boolean hasDayCare, String ratio, String admissionCriteria, String sessionTimings,
                        String specialPrograms) {
                NurserySchool nurserySchool = nurserySchoolRepository.findByInstitutionId(institution.getId())
                                .orElse(new NurserySchool());

                nurserySchool.setInstitution(institution);
                nurserySchool.setCurriculum(curriculum);
                nurserySchool.setMinAge(minAge);
                nurserySchool.setMaxAge(maxAge);
                nurserySchool.setPlayArea(playArea);
                nurserySchool.setActivities(activities);
                nurserySchool.setSafetyMeasures(safetyMeasures);
                nurserySchool.setHasTransport(hasTransport);
                nurserySchool.setHasMeals(hasMeals);
                nurserySchool.setHasDayCare(hasDayCare);
                nurserySchool.setTeacherStudentRatio(ratio);
                nurserySchool.setAdmissionCriteria(admissionCriteria);
                nurserySchool.setSessionTimings(sessionTimings);
                nurserySchool.setSpecialPrograms(specialPrograms);
                nurserySchoolRepository.save(nurserySchool);
        }

        // ==================== INTERACTIVE FEATURES DATA ====================

        private void createQuizzes() {
                // Get exam references
                Exam jeeMain = examRepository.findByNameContainingIgnoreCase("JEE Main").stream()
                                .findFirst().orElse(null);
                Exam neet = examRepository.findByNameContainingIgnoreCase("NEET").stream()
                                .findFirst().orElse(null);
                Exam cat = examRepository.findByNameContainingIgnoreCase("CAT").stream()
                                .findFirst().orElse(null);

                // JEE Main Practice Quiz
                Quiz jeeQuiz = createQuiz(
                                "JEE Main 2026 Practice Quiz - Physics",
                                "Test your physics knowledge with this comprehensive JEE Main practice quiz covering Mechanics, Thermodynamics, and Modern Physics.",
                                jeeMain,
                                null,
                                QuizCategory.EXAM_PREPARATION,
                                QuizLevel.INTERMEDIATE,
                                60,
                                25,
                                60,
                                3,
                                true);
                createQuizQuestions(jeeQuiz);

                // NEET Biology Quiz
                Quiz neetQuiz = createQuiz(
                                "NEET Biology Practice Quiz - Cell Biology",
                                "Master cell biology concepts with this NEET-focused quiz covering cell structure, organelles, and cellular processes.",
                                neet,
                                null,
                                QuizCategory.EXAM_PREPARATION,
                                QuizLevel.INTERMEDIATE,
                                45,
                                20,
                                70,
                                3,
                                true);
                createQuizQuestions(neetQuiz);

                // CAT Quantitative Aptitude Quiz
                Quiz catQuiz = createQuiz(
                                "CAT Quantitative Aptitude - Arithmetic",
                                "Practice arithmetic problems for CAT exam. Covers percentages, ratios, profit & loss, and time & work.",
                                cat,
                                null,
                                QuizCategory.EXAM_PREPARATION,
                                QuizLevel.ADVANCED,
                                40,
                                15,
                                65,
                                5,
                                true);
                createQuizQuestions(catQuiz);

                // Daily Challenge Quiz
                Quiz dailyQuiz = createQuiz(
                                "Daily Challenge: General Knowledge",
                                "Today's challenge! Test your general knowledge across various topics.",
                                null,
                                null,
                                QuizCategory.DAILY_CHALLENGE,
                                QuizLevel.BEGINNER,
                                15,
                                10,
                                50,
                                1,
                                true);
                createQuizQuestions(dailyQuiz);

                // Current Affairs Quiz
                Quiz currentAffairsQuiz = createQuiz(
                                "Current Affairs Quiz - January 2026",
                                "Stay updated with current events! Quiz covering important national and international news.",
                                null,
                                null,
                                QuizCategory.CURRENT_AFFAIRS,
                                QuizLevel.INTERMEDIATE,
                                20,
                                15,
                                60,
                                3,
                                true);
                createQuizQuestions(currentAffairsQuiz);

                System.out.println("✓ Created interactive quizzes");
        }

        private Quiz createQuiz(String title, String description, Exam exam, Course course,
                        QuizCategory category, QuizLevel level, Integer duration, Integer totalQuestions,
                        Integer passingScore, Integer maxAttempts, Boolean isActive) {
                Quiz quiz = new Quiz();
                quiz.setTitle(title);
                quiz.setDescription(description);
                quiz.setExam(exam);
                quiz.setCourse(course);
                quiz.setCategory(category);
                quiz.setLevel(level);
                quiz.setDurationMinutes(duration);
                quiz.setTotalQuestions(totalQuestions);
                quiz.setPassingScore(passingScore);
                quiz.setMaxAttempts(maxAttempts);
                quiz.setIsActive(isActive);
                quiz.setCreatedAt(LocalDateTime.now());
                quiz.setUpdatedAt(LocalDateTime.now());
                return quizRepository.save(quiz);
        }

        private void createQuizQuestions(Quiz quiz) {
                // Create sample questions for the quiz
                if (quiz.getTitle().contains("JEE Main") || quiz.getTitle().contains("Physics")) {
                        createQuestion(quiz, 1, "What is the SI unit of force?",
                                        "Newton", "Joule", "Watt", "Pascal", null, 1,
                                        "Force is measured in Newtons (N) in the SI system.",
                                        QuizQuestion.QuestionType.MULTIPLE_CHOICE, 1);

                        createQuestion(quiz, 2, "Which law states that energy cannot be created or destroyed?",
                                        "Newton's First Law", "Law of Conservation of Energy", "Ohm's Law",
                                        "Boyle's Law", null, 2,
                                        "The Law of Conservation of Energy states that energy can only be transformed from one form to another.",
                                        QuizQuestion.QuestionType.MULTIPLE_CHOICE, 1);
                } else if (quiz.getTitle().contains("NEET") || quiz.getTitle().contains("Biology")) {
                        createQuestion(quiz, 1, "What is the powerhouse of the cell?",
                                        "Nucleus", "Mitochondria", "Ribosome", "Golgi apparatus", null, 2,
                                        "Mitochondria is known as the powerhouse of the cell as it produces ATP through cellular respiration.",
                                        QuizQuestion.QuestionType.MULTIPLE_CHOICE, 1);

                        createQuestion(quiz, 2, "Which organelle contains DNA?",
                                        "Ribosome", "Mitochondria", "Endoplasmic Reticulum", "Lysosome", null, 2,
                                        "Mitochondria contains its own DNA, known as mitochondrial DNA.",
                                        QuizQuestion.QuestionType.MULTIPLE_CHOICE, 1);
                } else {
                        // Generic questions
                        createQuestion(quiz, 1, "What is the capital of India?",
                                        "Mumbai", "New Delhi", "Bangalore", "Kolkata", null, 2,
                                        "New Delhi is the capital of India.",
                                        QuizQuestion.QuestionType.MULTIPLE_CHOICE, 1);
                }
        }

        private void createQuestion(Quiz quiz, Integer order, String questionText,
                        String option1, String option2, String option3, String option4, String option5,
                        Integer correctAnswer, String explanation,
                        QuizQuestion.QuestionType type, Integer points) {
                QuizQuestion question = new QuizQuestion();
                question.setQuiz(quiz);
                question.setQuestionText(questionText);
                question.setOption1(option1);
                question.setOption2(option2);
                question.setOption3(option3);
                question.setOption4(option4);
                if (option5 != null) {
                        question.setOption5(option5);
                }
                question.setCorrectAnswer(correctAnswer);
                question.setExplanation(explanation);
                question.setPoints(points);
                question.setQuestionOrder(order);
                question.setType(type);
                quizQuestionRepository.save(question);
        }

        private void createDailyChallenges() {
                // Today's challenges
                DailyChallenge challenge1 = new DailyChallenge();
                challenge1.setTitle("Complete 3 Quizzes Today");
                challenge1.setDescription("Complete any 3 quizzes to earn bonus points!");
                challenge1.setChallengeDate(LocalDate.now());
                challenge1.setType(ChallengeType.QUIZ_COMPLETION);
                challenge1.setTargetValue("3 quizzes");
                challenge1.setRewardPoints(50);
                challenge1.setRewardBadge("Quiz Master");
                challenge1.setIsActive(true);
                challenge1.setCreatedAt(LocalDateTime.now());
                dailyChallengeRepository.save(challenge1);

                DailyChallenge challenge2 = new DailyChallenge();
                challenge2.setTitle("Study for 2 Hours");
                challenge2.setDescription("Maintain your study streak by studying for at least 2 hours today.");
                challenge2.setChallengeDate(LocalDate.now());
                challenge2.setType(ChallengeType.STUDY_HOURS);
                challenge2.setTargetValue("2 hours");
                challenge2.setRewardPoints(30);
                challenge2.setRewardBadge("Dedicated Learner");
                challenge2.setIsActive(true);
                challenge2.setCreatedAt(LocalDateTime.now());
                dailyChallengeRepository.save(challenge2);

                DailyChallenge challenge3 = new DailyChallenge();
                challenge3.setTitle("Answer 20 Questions");
                challenge3.setDescription("Test your knowledge by answering 20 quiz questions today.");
                challenge3.setChallengeDate(LocalDate.now());
                challenge3.setType(ChallengeType.QUESTIONS_ANSWERED);
                challenge3.setTargetValue("20 questions");
                challenge3.setRewardPoints(40);
                challenge3.setRewardBadge("Question Solver");
                challenge3.setIsActive(true);
                challenge3.setCreatedAt(LocalDateTime.now());
                dailyChallengeRepository.save(challenge3);

                DailyChallenge challenge4 = new DailyChallenge();
                challenge4.setTitle("Watch 2 Educational Videos");
                challenge4.setDescription("Enhance your learning by watching educational video blogs.");
                challenge4.setChallengeDate(LocalDate.now());
                challenge4.setType(ChallengeType.VIDEOS_WATCHED);
                challenge4.setTargetValue("2 videos");
                challenge4.setRewardPoints(25);
                challenge4.setRewardBadge("Visual Learner");
                challenge4.setIsActive(true);
                challenge4.setCreatedAt(LocalDateTime.now());
                dailyChallengeRepository.save(challenge4);

                System.out.println("✓ Created daily challenges");
        }

        private void createAchievements() {
                // Quiz Achievements
                createAchievement("FIRST_QUIZ", "First Quiz Completed",
                                "Congratulations on completing your first quiz!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                10, AchievementCategory.QUIZ, AchievementRarity.COMMON,
                                "Complete your first quiz");

                createAchievement("QUIZ_MASTER_10", "Quiz Master",
                                "Completed 10 quizzes! You're becoming a quiz expert!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                100, AchievementCategory.QUIZ, AchievementRarity.RARE,
                                "Complete 10 quizzes");

                createAchievement("PERFECT_SCORE", "Perfect Score",
                                "Achieved 100% in a quiz! Outstanding performance!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                200, AchievementCategory.PERFECT_SCORE, AchievementRarity.EPIC,
                                "Score 100% in any quiz");

                // Study Achievements
                createAchievement("STUDY_STREAK_7", "Week Warrior",
                                "Studied for 7 consecutive days! Consistency is key!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                150, AchievementCategory.STREAK, AchievementRarity.RARE,
                                "Maintain 7-day study streak");

                createAchievement("STUDY_STREAK_30", "Monthly Champion",
                                "30 days of continuous learning! You're unstoppable!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                500, AchievementCategory.STREAK, AchievementRarity.EPIC,
                                "Maintain 30-day study streak");

                createAchievement("STUDY_HOURS_100", "Century of Learning",
                                "Completed 100 hours of study! Your dedication is inspiring!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                300, AchievementCategory.STUDY, AchievementRarity.EPIC,
                                "Complete 100 hours of study");

                // Milestone Achievements
                createAchievement("FIRST_NOTE", "Note Taker",
                                "Created your first study note! Keep organizing your thoughts!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                20, AchievementCategory.MILESTONE, AchievementRarity.COMMON,
                                "Create your first study note");

                createAchievement("BOOKMARK_COLLECTOR", "Knowledge Collector",
                                "Bookmarked 20 items! Building your knowledge library!",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                50, AchievementCategory.EXPLORATION, AchievementRarity.COMMON,
                                "Bookmark 20 items");

                System.out.println("✓ Created achievements");
        }

        private void createAchievement(String code, String title, String description,
                        String iconUrl, Integer points, AchievementCategory category,
                        AchievementRarity rarity, String condition) {
                Achievement achievement = new Achievement();
                achievement.setAchievementCode(code);
                achievement.setTitle(title);
                achievement.setDescription(description);
                achievement.setIconUrl(iconUrl);
                achievement.setPointsReward(points);
                achievement.setCategory(category);
                achievement.setRarity(rarity);
                achievement.setAchievementCondition(condition);
                achievementRepository.save(achievement);
        }

        private void addTopMBAColleges() {
                System.out.println("Adding Top 20 MBA Colleges...");

                // 1. FMS Delhi
                Institution fms = createInstitution("Faculty of Management Studies", "New Delhi",
                                "FMS Delhi is one of India's oldest business schools, known for its high ROI and rigorous academic curriculum.",
                                1954, "http://fms.edu", 4.9, InstitutionType.COLLEGE, "NAAC A", "University of Delhi",
                                "Library, Computer Center, Hostel, Auditorium", 100.0, 34.0, 123.0, 500, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);
                createCourse(fms, "MBA - Full Time", "2 Years", 200000.0, "Bachelor's Degree + CAT", CourseCategory.MBA,
                                DegreeLevel.PG, CourseMode.FULL_TIME, 250, "CAT");

                // 2. XLRI Jamshedpur
                Institution xlri = createInstitution("XLRI - Xavier School of Management", "Jamshedpur, Jharkhand",
                                "XLRI is India's oldest business management school and a top-tier institute for HR and Business Management.",
                                1949, "https://xlri.ac.in", 4.8, InstitutionType.INSTITUTE, "AACSB, AMBA", "Private",
                                "Library, Hostels, Sports Complex, Learning Center", 100.0, 32.0, 110.0, 1200, 80,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(xlri, "PGDM (Business Management)", "2 Years", 2600000.0, "Bachelor's Degree + XAT",
                                CourseCategory.MBA, DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 180, "XAT");
                createCourse(xlri, "PGDM (Human Resource Management)", "2 Years", 2600000.0, "Bachelor's Degree + XAT",
                                CourseCategory.MBA, DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 180, "XAT");

                // 3. ISB Hyderabad
                Institution isb = createInstitution("Indian School of Business", "Hyderabad, Telangana",
                                "ISB is a premier business school offering world-class management education with global faculty.",
                                2001, "https://www.isb.edu", 4.9, InstitutionType.INSTITUTE, "AACSB, EQUIS, AMBA",
                                "Private",
                                "World-class Campus, Student Villages, Recreation Centre", 99.0, 34.0, 60.0, 900, 100,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true,
                                true);
                createCourse(isb, "PGP in Management", "1 Year", 4000000.0, "Bachelor's + GMAT/GRE", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 600, "GMAT/GRE");

                // 4. SP Jain Mumbai
                Institution spjimr = createInstitution("S.P. Jain Institute of Management and Research",
                                "Mumbai, Maharashtra",
                                "SPJIMR is a leading school of management in the heart of India's financial center.",
                                1981, "https://www.spjimr.org", 4.7, InstitutionType.INSTITUTE, "AACSB, AMBA, NBA",
                                "Private",
                                "Library, Hostels, Amphitheatre, Lake", 100.0, 33.0, 81.0, 700, 60,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(spjimr, "PGDM", "2 Years", 2400000.0, "Bachelor's + CAT/GMAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 240, "CAT/GMAT");

                // 5. MDI Gurgaon
                Institution mdi = createInstitution("Management Development Institute", "Gurgaon, Haryana",
                                "MDI Gurgaon is one of the top B-Schools in India known for its strong corporate connections.",
                                1973, "https://www.mdi.ac.in", 4.6, InstitutionType.INSTITUTE, "AACSB, AMBA, SAQS",
                                "Private",
                                "Green Campus, Golf Course, Computer Centre, Library", 100.0, 27.0, 60.0, 1000, 75,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(mdi, "PGDM", "2 Years", 2500000.0, "Bachelor's + CAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 240, "CAT");

                // 6. IIFT Delhi
                Institution iift = createInstitution("Indian Institute of Foreign Trade", "New Delhi",
                                "IIFT is an autonomous public business school established by the Ministry of Commerce and Industry.",
                                1963, "https://www.iift.ac.in", 4.6, InstitutionType.DEEMED_UNIVERSITY, "NAAC A",
                                "Government",
                                "Hostels, Auditorium, Library, Computer Labs", 100.0, 29.0, 85.0, 600, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iift, "MBA (International Business)", "2 Years", 2200000.0, "Bachelor's + IIFT Entrance",
                                CourseCategory.MBA, DegreeLevel.PG, CourseMode.FULL_TIME, 250, "IIFT Entrance");

                // 7. JBIMS Mumbai
                Institution jbims = createInstitution("Jamnalal Bajaj Institute of Management Studies",
                                "Mumbai, Maharashtra",
                                "JBIMS is known as the CEO Factory of India, offering a flagship MMS program.",
                                1965, "https://jbims.edu", 4.7, InstitutionType.COLLEGE, "NAAC A",
                                "University of Mumbai",
                                "Library, Auditorium, Classrooms", 100.0, 28.0, 45.0, 300, 30,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(jbims, "MMS - Masters in Management Studies", "2 Years", 600000.0,
                                "Bachelor's + MAH-MBA CET/CAT",
                                CourseCategory.MBA, DegreeLevel.PG, CourseMode.FULL_TIME, 150, "MAH-MBA CET");

                // 8. NMIMS Mumbai
                Institution nmims = createInstitution("Narsee Monjee Institute of Management Studies",
                                "Mumbai, Maharashtra",
                                "NMIMS is a leading deemed university with a strong focus on management education.",
                                1981, "https://nmims.edu", 4.5, InstitutionType.DEEMED_UNIVERSITY, "NAAC A+", "Private",
                                "Modern Campus, Library, Bloomberg Labs, Hostels", 100.0, 26.0, 67.0, 5000, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nmims, "MBA", "2 Years", 2400000.0, "Bachelor's + NMAT", CourseCategory.MBA,
                                DegreeLevel.PG, CourseMode.FULL_TIME, 600, "NMAT");

                // 9. SIBM Pune
                Institution sibm = createInstitution("Symbiosis Institute of Business Management", "Pune, Maharashtra",
                                "SIBM Pune is a premier B-School of India recognized for its excellence in academics.",
                                1978, "https://www.sibm.edu", 4.6, InstitutionType.COLLEGE, "NAAC A", "SIU",
                                "Hilltop Campus, Hostels, Sports, Library", 100.0, 28.0, 50.0, 500, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(sibm, "MBA", "2 Years", 2450000.0, "Bachelor's + SNAP", CourseCategory.MBA, DegreeLevel.PG,
                                CourseMode.FULL_TIME, 180, "SNAP");

                // 10. IMT Ghaziabad
                Institution imt = createInstitution("Institute of Management Technology", "Ghaziabad, Uttar Pradesh",
                                "IMT Ghaziabad is a top ranked B-School known for its marketing program.",
                                1980, "https://www.imt.edu", 4.4, InstitutionType.INSTITUTE, "AACSB, SAQS", "Private",
                                "Green Campus, Library, Hostels, Sports", 98.0, 17.0, 65.0, 800, 70,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(imt, "PGDM", "2 Years", 2100000.0, "Bachelor's + CAT/XAT/GMAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 480, "CAT/XAT");

                // 11. IMI New Delhi
                Institution imi = createInstitution("International Management Institute", "New Delhi",
                                "IMI New Delhi is India's first corporate sponsored business school.",
                                1981, "https://www.imi.edu", 4.4, InstitutionType.INSTITUTE, "AMBA, SAQS, NBA",
                                "Private",
                                "Library, Labs, Auditorium, Hostels", 100.0, 17.0, 57.0, 600, 55,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(imi, "PGDM", "2 Years", 2000000.0, "Bachelor's + CAT/XAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 360, "CAT/XAT");

                // 12. Great Lakes Chennai
                Institution glim = createInstitution("Great Lakes Institute of Management", "Chennai, Tamil Nadu",
                                "Great Lakes is a premier management institute known for its Analytics and Data Science focus.",
                                2004, "https://www.greatlakes.edu.in", 4.5, InstitutionType.INSTITUTE, "AMBA, SAQS",
                                "Private",
                                "LEED Platinum Campus, Hostels, Resource Centre", 99.0, 18.0, 46.0, 700, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(glim, "PGPM", "1 Year", 2100000.0, "Bachelor's + CAT/XAT/GMAT + Work Ex",
                                CourseCategory.MBA, DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 400, "CAT/XAT/GMAT");

                // 13. TAPMI Manipal
                Institution tapmi = createInstitution("T.A. Pai Management Institute", "Manipal, Karnataka",
                                "TAPMI is a top ranking B-School with a legacy of 40 years.",
                                1980, "https://www.tapmi.edu.in", 4.3, InstitutionType.INSTITUTE, "AACSB, AMBA", "MAHE",
                                "World class infrastructure, Finance Lab, Hostels", 100.0, 15.0, 32.0, 500, 60,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(tapmi, "MBA", "2 Years", 1800000.0, "Bachelor's + CAT/XAT/GMAT", CourseCategory.MBA,
                                DegreeLevel.PG, CourseMode.FULL_TIME, 420, "CAT/XAT");

                // 14. GIM Goa
                Institution gim = createInstitution("Goa Institute of Management", "Sanquelim, Goa",
                                "GIM Goa is a leading business school known for its rigorous curriculum and student life.",
                                1993, "https://gim.ac.in", 4.4, InstitutionType.INSTITUTE, "NBA, SAQS", "Private",
                                "Scenic Campus, Library, Hostels, Sports", 100.0, 15.0, 60.0, 600, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(gim, "PGDM", "2 Years", 1900000.0, "Bachelor's + CAT/XAT/CMAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 300, "CAT/XAT/CMAT");

                // 15. FORE Delhi
                Institution fore = createInstitution("FORE School of Management", "New Delhi",
                                "FORE School of Management is a non-profit institution known for advancement of Management Education.",
                                1981, "https://www.fsm.ac.in", 4.2, InstitutionType.INSTITUTE, "SAQS, NBA", "Private",
                                "Library, Computer Centre, Auditorium", 100.0, 16.0, 70.0, 480, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(fore, "PGDM", "2 Years", 1800000.0, "Bachelor's + CAT/XAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 180, "CAT/XAT");

                // 16. KJ Somaiya Mumbai
                Institution kjs = createInstitution("K J Somaiya Institute of Management", "Mumbai, Maharashtra",
                                "KJ Somaiya is a leading B-school under Somaiya Vidyavihar University.",
                                1981, "https://simsr.somaiya.edu", 4.3, InstitutionType.INSTITUTE, "AACSB, NBA",
                                "Private",
                                "Green Campus, Sports Facilities, Hostels", 97.0, 13.0, 28.0, 600, 80,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(kjs, "MBA", "2 Years", 2100000.0, "Bachelor's + CAT/XAT/CMAT/NMAT", CourseCategory.MBA,
                                DegreeLevel.PG, CourseMode.FULL_TIME, 600, "CAT/XAT/CMAT");

                // 17. LBSIM Delhi
                Institution lbsim = createInstitution("Lal Bahadur Shastri Institute of Management", "New Delhi",
                                "LBSIM is a premier management institute known for its finance specialization.",
                                1995, "https://www.lbsim.ac.in", 4.2, InstitutionType.INSTITUTE, "NBA, AIU", "Private",
                                "Bloomberg Lab, Library, Auditorium, Hostel", 100.0, 12.0, 25.0, 300, 35,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(lbsim, "PGDM (General)", "2 Years", 1500000.0, "Bachelor's + CAT/XAT", CourseCategory.MBA,
                                DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 180, "CAT/XAT");

                // 18. XIM Bhubaneswar
                Institution ximb = createInstitution("Xavier Institute of Management", "Bhubaneswar, Odisha",
                                "XIMB is one of the top B-schools in India with a 35-year legacy.",
                                1987, "https://xim.edu.in", 4.4, InstitutionType.INSTITUTE, "NBA, SAQS",
                                "XIM University",
                                "Residential Campus, Library, Sports, Gym", 100.0, 19.0, 71.0, 450, 60,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(ximb, "MBA (Business Management)", "2 Years", 2100000.0, "Bachelor's + XAT/CAT",
                                CourseCategory.MBA, DegreeLevel.PG, CourseMode.FULL_TIME, 360, "XAT/CAT");

                // 19. IRMA Anand
                Institution irma = createInstitution("Institute of Rural Management Anand", "Anand, Gujarat",
                                "IRMA is a pioneering institution in rural management education.",
                                1979, "https://irma.ac.in", 4.5, InstitutionType.INSTITUTE, "NBA, AIU", "Private",
                                "Green Campus, Library, Hostels, Auditorium", 100.0, 15.0, 31.0, 300, 40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(irma, "PGDM (Rural Management)", "2 Years", 1800000.0, "Bachelor's + CAT/XAT/CMAT",
                                CourseCategory.MBA, DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 240, "CAT/XAT");

                // 20. MICA Ahmedabad
                Institution mica = createInstitution("MICA", "Ahmedabad, Gujarat",
                                "MICA is the only residential institute in the country dedicated to Strategic Marketing and Communication.",
                                1991, "https://www.mica.ac.in", 4.7, InstitutionType.INSTITUTE, "AICTE, NBA", "Private",
                                "Creative Campus, Community Radio, Library", 100.0, 20.0, 36.0, 250, 45,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(mica, "PGDM (Communications)", "2 Years", 2300000.0, "Bachelor's + CAT/XAT + MICAT",
                                CourseCategory.MBA, DegreeLevel.PG_DIPLOMA, CourseMode.FULL_TIME, 216, "MICAT");

                System.out.println("✓ Added Top 20 MBA Colleges");
        }

        private void addTopEngineeringColleges() {
                // 1. IIT Madras
                Institution iitm = createInstitution("Indian Institute of Technology Madras", "Chennai, Tamil Nadu",
                                "IIT Madras is recognized as an Institute of National Importance.", 1959,
                                "https://www.iitm.ac.in", 4.9, InstitutionType.INSTITUTE, "NIRF Rank 1", "Government",
                                "Sprawling Campus, Research Park, Hostels", 90.0, 198.0, 45.0, 10000, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitm, "B.Tech Computer Science", "4 Years", 800000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "JEE Advanced");

                // 2. IIT Delhi
                Institution iitd = createInstitution("Indian Institute of Technology Delhi", "New Delhi, Delhi",
                                "IIT Delhi is one of the premier technical institutions in India.", 1961,
                                "https://home.iitd.ac.in", 4.8, InstitutionType.INSTITUTE, "NIRF Rank 2", "Government",
                                "Urban Campus, Central Library, Research Centers", 92.0, 200.0, 42.0, 9000, 550,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitd, "B.Tech Artificial Intelligence", "4 Years", 850000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "JEE Advanced");

                // 3. IIT Bombay
                Institution iitb = createInstitution("Indian Institute of Technology Bombay", "Mumbai, Maharashtra",
                                "IIT Bombay is a leading institution in engineering education and research.", 1958,
                                "https://www.iitb.ac.in", 4.9, InstitutionType.INSTITUTE, "NIRF Rank 3", "Government",
                                "Lakeside Campus, Powai Lake, Tech Park", 95.0, 367.0, 45.0, 11000, 650,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitb, "B.Tech Electrical Engineering", "4 Years", 900000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "JEE Advanced");

                // 4. IIT Kanpur
                Institution iitk = createInstitution("Indian Institute of Technology Kanpur", "Kanpur, Uttar Pradesh",
                                "IIT Kanpur is known for its strong research capabilities and large campus.", 1959,
                                "https://www.iitk.ac.in", 4.7, InstitutionType.INSTITUTE, "NIRF Rank 4", "Government",
                                "Airstrip, Large Library, Computer Centre", 90.0, 190.0, 40.0, 8000, 450,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitk, "B.Tech Mechanical Engineering", "4 Years", 820000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 110, "JEE Advanced");

                // 5. IIT Kharagpur
                Institution iitkgp = createInstitution("Indian Institute of Technology Kharagpur",
                                "Kharagpur, West Bengal",
                                "IIT Kharagpur is the oldest IIT with the largest campus area.", 1951,
                                "http://www.iitkgp.ac.in", 4.7, InstitutionType.INSTITUTE, "NIRF Rank 5", "Government",
                                "Huge Campus, Nehru Museum, Gymkhana", 88.0, 260.0, 35.0, 12000, 700,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitkgp, "B.Tech Aerospace Engineering", "4 Years", 810000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 50, "JEE Advanced");

                // 6. IIT Roorkee
                Institution iitr = createInstitution("Indian Institute of Technology Roorkee", "Roorkee, Uttarakhand",
                                "Usually known for its civil engineering department, IIT Roorkee is the oldest technical institution in Asia.",
                                1847, "https://www.iitr.ac.in", 4.7, InstitutionType.INSTITUTE, "NIRF Rank 6",
                                "Government",
                                "Historical Building, Ganga Canal, Sports Complex", 85.0, 215.0, 30.0, 8500, 480,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitr, "B.Tech Civil Engineering", "4 Years", 800000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 150, "JEE Advanced");

                // 7. IIT Guwahati
                Institution iitg = createInstitution("Indian Institute of Technology Guwahati", "Guwahati, Assam",
                                "IIT Guwahati is known for its scenic campus on the banks of Brahmaputra.", 1994,
                                "https://www.iitg.ac.in", 4.6, InstitutionType.INSTITUTE, "NIRF Rank 7", "Government",
                                "Scenic Campus, View Points, Hostels", 86.0, 240.0, 32.0, 7000, 400,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitg, "B.Tech Design", "4 Years", 850000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 40, "JEE Advanced");

                // 8. NIT Trichy
                Institution nitt = createInstitution("National Institute of Technology Tiruchirappalli",
                                "Tiruchirappalli, Tamil Nadu",
                                "NIT Trichy is the top-ranked NIT in India.", 1964, "https://www.nitt.edu", 4.6,
                                InstitutionType.INSTITUTE, "NIRF Rank 8", "Government",
                                "Large Campus, Shopping Complex, Hospital", 90.0, 55.0, 15.0, 6000, 350,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nitt, "B.Tech Computer Science", "4 Years", 600000.0, "Class 12 + JEE Main",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "JEE Main");

                // 9. IIT Hyderabad
                Institution iith = createInstitution("Indian Institute of Technology Hyderabad",
                                "Sangareddy, Telangana",
                                "IIT Hyderabad is a second-generation IIT known for fast growth and research.", 2008,
                                "https://www.iith.ac.in", 4.5, InstitutionType.INSTITUTE, "NIRF Rank 9", "Government",
                                "Modern Architecture, Research Park, Hostels", 88.0, 65.0, 25.0, 4000, 280,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iith, "B.Tech AI and Data Science", "4 Years", 800000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "JEE Advanced");

                // 10. NIT Karnataka (Surathkal)
                Institution nitk = createInstitution("National Institute of Technology Karnataka",
                                "Surathkal, Karnataka",
                                "NITK Surathkal is one of the premier NITs located by the Arabian Sea.", 1960,
                                "https://www.nitk.ac.in", 4.5, InstitutionType.INSTITUTE, "NIRF Rank 10", "Government",
                                "Private Beach, Library, Sports Complex", 89.0, 54.0, 18.0, 5500, 320,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nitk, "B.Tech Information Technology", "4 Years", 550000.0, "Class 12 + JEE Main",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "JEE Main");

                // 11. Jadavpur University
                Institution ju = createInstitution("Jadavpur University", "Kolkata, West Bengal",
                                "Jadavpur University is a premier state university known for high ROI.", 1955,
                                "http://www.jaduniv.edu.in", 4.6, InstitutionType.UNIVERSITY, "NIRF Rank 11",
                                "State Govt",
                                "Urban Campus, Labs, Library", 95.0, 85.0, 15.0, 11000, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(ju, "B.E. Computer Science", "4 Years", 10000.0, "Class 12 + WBJEE",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "WBJEE");

                // 12. VIT Vellore
                Institution vit = createInstitution("Vellore Institute of Technology", "Vellore, Tamil Nadu",
                                "VIT is a top private deemed university known for its massive placement records.", 1984,
                                "https://vit.ac.in", 4.4, InstitutionType.DEEMED_UNIVERSITY, "NIRF Rank 12", "Private",
                                "Huge Campus, Smart Classrooms, Food Courts", 85.0, 75.0, 8.5, 35000, 1200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(vit, "B.Tech CSE", "4 Years", 780000.0, "Class 12 + VITEEE",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 1200, "VITEEE");

                // 13. IIT BHU (Varanasi)
                Institution iitbhu = createInstitution("Indian Institute of Technology (BHU) Varanasi",
                                "Varanasi, Uttar Pradesh",
                                "IIT BHU is located within the Banaras Hindu University campus.", 1919,
                                "https://www.iitbhu.ac.in", 4.5, InstitutionType.INSTITUTE, "NIRF Rank 13",
                                "Government",
                                "Historic Campus, Library, Hostels", 91.0, 160.0, 30.0, 6000, 380,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iitbhu, "B.Tech Electronics", "4 Years", 800000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "JEE Advanced");

                // 14. IIT ISM Dhanbad
                Institution ism = createInstitution("Indian Institute of Technology (ISM) Dhanbad",
                                "Dhanbad, Jharkhand",
                                "Formerly Indian School of Mines, now an IIT, known for Mining and Petroleum studies.",
                                1926, "https://www.iitism.ac.in", 4.4, InstitutionType.INSTITUTE, "NIRF Rank 14",
                                "Government",
                                "Heritage Building, Rock Museum, Library", 88.0, 80.0, 20.0, 6500, 350,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(ism, "B.Tech Mining Engineering", "4 Years", 800000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 90, "JEE Advanced");

                // 15. NIT Warangal
                Institution nitw = createInstitution("National Institute of Technology Warangal", "Warangal, Telangana",
                                "NIT Warangal is the first REC to be established in India.", 1959,
                                "https://www.nitw.ac.in",
                                4.5, InstitutionType.INSTITUTE, "NIRF Rank 21", "Government",
                                "Green Campus, Mega Hostel, Sports Facilities", 89.0, 62.0, 15.0, 5000, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nitw, "B.Tech ECE", "4 Years", 550000.0, "Class 12 + JEE Main",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "JEE Main");

                // 16. BITS Pilani
                Institution bits = createInstitution("Birla Institute of Technology and Science Pilani",
                                "Pilani, Rajasthan",
                                "BITS Pilani is a premier private institute known for its no-reservation policy and flexibility.",
                                1964, "https://www.bits-pilani.ac.in", 4.7, InstitutionType.DEEMED_UNIVERSITY,
                                "NIRF Rank 25", "Private",
                                "Clock Tower, Library, Student Activities Centre", 96.0, 60.0, 30.0, 4500, 350,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(bits, "B.E. Computer Science", "4 Years", 2200000.0, "Class 12 + BITSAT",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "BITSAT");

                // 17. Anna University
                Institution anna = createInstitution("Anna University", "Chennai, Tamil Nadu",
                                "Anna University is known for its CEG campus, one of the oldest engineering colleges.",
                                1978, "https://www.annauniv.edu", 4.5, InstitutionType.UNIVERSITY, "NIRF Rank 18",
                                "State Govt",
                                "Historic Campus, Library, Hostels", 85.0, 36.0, 6.0, 12000, 800,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(anna, "B.E. ECE", "4 Years", 200000.0, "Class 12 + TNEA",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 180, "TNEA");

                // 18. IIT Indore
                Institution iiti = createInstitution("Indian Institute of Technology Indore", "Indore, Madhya Pradesh",
                                "IIT Indore is a prominent new IIT with strong research metrics.", 2009,
                                "https://www.iiti.ac.in", 4.4, InstitutionType.INSTITUTE, "NIRF Rank 16", "Government",
                                "Modern Campus, Research Park, Observatory", 86.0, 60.0, 25.0, 2500, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(iiti, "B.Tech Metallurgy", "4 Years", 800000.0, "Class 12 + JEE Advanced",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "JEE Advanced");

                // 19. Amrita Vishwa Vidyapeetham
                Institution amrita = createInstitution("Amrita Vishwa Vidyapeetham", "Coimbatore, Tamil Nadu",
                                "Amrita is a top-ranked multi-disciplinary deemed university.", 2003,
                                "https://www.amrita.edu", 4.3, InstitutionType.DEEMED_UNIVERSITY, "NIRF Rank 19",
                                "Private",
                                "Green Campus, Swimming Pool, Ashrama", 88.0, 56.0, 7.5, 8000, 700,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(amrita, "B.Tech CSE", "4 Years", 1400000.0, "Class 12 + AEEE",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 300, "AEEE");

                // 20. Thapar Institute
                Institution thapar = createInstitution("Thapar Institute of Engineering and Technology",
                                "Patiala, Punjab",
                                "Thapar Institute is a top-ranked private engineering institution in North India.",
                                1956,
                                "https://www.thapar.edu", 4.3, InstitutionType.DEEMED_UNIVERSITY, "NIRF Rank 20",
                                "Private",
                                "Modern Campus, Library, Hostels", 87.0, 55.0, 10.0, 6000, 500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(thapar, "B.E. Computer Engineering", "4 Years", 1800000.0, "Class 12 + JEE Main/Merit",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 400, "JEE Main");

                // 7. Amrita Vishwa Vidyapeetham
                Institution amritaEng = createInstitution("Amrita Vishwa Vidyapeetham", "Coimbatore, Tamil Nadu",
                                "Amrita Vishwa Vidyapeetham is a multi-disciplinary, research-intensive, private university.",
                                1994, "https://www.amrita.edu", 4.8, InstitutionType.DEEMED_UNIVERSITY, "NIRF Rank 19",
                                "Private", "Green Campus, Research Labs, Hostels", 95.0, 60.0, 30.0, 5000, 450,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(amritaEng, "B.Tech Computer Science", "4 Years", 1200000.0, "Class 12 + AEEE/JEE Main",
                                CourseCategory.ENGINEERING, DegreeLevel.UG, CourseMode.FULL_TIME, 300, "AEEE");

                System.out.println("✓ Added Top Engineering Colleges");
        }

        private void addTopMedicalColleges() {
                // 1. AIIMS Delhi
                Institution aiims = createInstitution("All India Institute of Medical Sciences, New Delhi",
                                "New Delhi, Delhi",
                                "AIIMS Delhi is the most prestigious medical college in India.", 1956,
                                "https://www.aiims.edu", 5.0, InstitutionType.INSTITUTE, "NIRF Rank 1", "Government",
                                "World Class Hospital, Research Block, Hostels", 100.0, 50.0, 25.0, 2000, 500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(aiims, "MBBS", "5.5 Years", 6000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 125, "NEET UG");

                // 2. PGIMER Chandigarh
                Institution pgi = createInstitution("Post Graduate Institute of Medical Education and Research",
                                "Chandigarh", "PGIMER is a premier medical and research institution.", 1962,
                                "https://pgimer.edu.in", 4.8, InstitutionType.INSTITUTE, "NIRF Rank 2", "Government",
                                "Advanced Trauma Centre, Research Labs", 100.0, 45.0, 22.0, 1500, 400,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(pgi, "MD General Medicine", "3 Years", 10000.0, "MBBS + INI-CET",
                                CourseCategory.MEDICAL, DegreeLevel.PG, CourseMode.FULL_TIME, 50, "INI-CET");

                // 3. CMC Vellore
                Institution cmc = createInstitution("Christian Medical College", "Vellore, Tamil Nadu",
                                "CMC Vellore is one of the oldest and top-ranked private medical colleges.", 1900,
                                "https://www.cmch-vellore.edu", 4.9, InstitutionType.COLLEGE, "NIRF Rank 3", "Private",
                                "Historic Campus, Hospital, Chapel", 98.0, 40.0, 18.0, 2500, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(cmc, "MBBS", "5.5 Years", 150000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "NEET UG");

                // 4. NIMHANS Bangalore
                Institution nimhans = createInstitution("National Institute of Mental Health and Neuro Sciences",
                                "Bengaluru, Karnataka",
                                "NIMHANS is the apex centre for mental health and neuroscience.",
                                1974, "https://nimhans.ac.in", 4.8, InstitutionType.INSTITUTE, "NIRF Rank 4",
                                "Government",
                                "Neuro Centre, Brain Museum, Green Campus", 100.0, 35.0, 15.0, 800, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nimhans, "M.Ch Neurosurgery", "3 Years", 50000.0, "MBBS/MS + INI-SS",
                                CourseCategory.MEDICAL, DegreeLevel.PG, CourseMode.FULL_TIME, 20, "INI-SS");

                // 5. JIPMER Puducherry
                Institution jipmer = createInstitution(
                                "Jawaharlal Institute of Postgraduate Medical Education & Research",
                                "Puducherry", "JIPMER is an Institute of National Importance.", 1823,
                                "https://jipmer.edu.in",
                                4.7, InstitutionType.INSTITUTE, "NIRF Rank 5", "Government",
                                "Coastal Campus, Regional Cancer Centre", 99.0, 42.0, 20.0, 3000, 450,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(jipmer, "MBBS", "5.5 Years", 12000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 200, "NEET UG");

                // 6. Amrita Vishwa Vidyapeetham (Medical)
                Institution amritaMed = createInstitution("Amrita Institute of Medical Sciences", "Kochi, Kerala",
                                "AIMS Kochi is known for its advanced healthcare facilities and robotics.", 1998,
                                "https://www.amrita.edu/campus/kochi", 4.6, InstitutionType.DEEMED_UNIVERSITY,
                                "NIRF Rank 6",
                                "Private",
                                "Riverside Campus, Nano Medicine Lab", 95.0, 30.0, 12.0, 4000, 700,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(amritaMed, "MBBS", "5.5 Years", 8500000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 150, "NEET UG");

                // 7. SGPGIMS Lucknow
                Institution sgpgi = createInstitution("Sanjay Gandhi Postgraduate Institute of Medical Sciences",
                                "Lucknow, Uttar Pradesh", "SGPGIMS is a super-specialty teaching hospital.", 1983,
                                "https://www.sgpgijs.org.in", 4.7, InstitutionType.INSTITUTE, "NIRF Rank 7",
                                "State Govt",
                                "Green Campus, Advanced Diagnostics", 100.0, 38.0, 18.0, 1000, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(sgpgi, "DM Cardiology", "3 Years", 45000.0, "MD + NEET SS",
                                CourseCategory.MEDICAL, DegreeLevel.PG, CourseMode.FULL_TIME, 15, "NEET SS");

                // 8. BHU Varanasi (IMS)
                Institution bhuMed = createInstitution("Institute of Medical Sciences, BHU", "Varanasi, Uttar Pradesh",
                                "IMS-BHU is the medical school of Banaras Hindu University.", 1960,
                                "https://www.bhu.ac.in/ims", 4.6, InstitutionType.INSTITUTE, "NIRF Rank 8",
                                "Government",
                                "University Campus, Trauma Centre", 98.0, 40.0, 18.0, 2000, 350,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(bhuMed, "MBBS", "5.5 Years", 30000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "NEET UG");

                // 9. KMC Manipal
                Institution kmc = createInstitution("Kasturba Medical College", "Manipal, Karnataka",
                                "KMC Manipal is one of the most respected private medical colleges.", 1953,
                                "https://manipal.edu/kmc-manipal", 4.7, InstitutionType.COLLEGE, "NIRF Rank 9",
                                "Private",
                                "Manipal Edu City, Simulation Lab", 96.0, 30.0, 14.0, 3000, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(kmc, "MBBS", "5.5 Years", 8000000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                // 10. Sree Chitra Tirunal
                Institution sct = createInstitution("Sree Chitra Tirunal Institute for Medical Sciences and Technology",
                                "Thiruvananthapuram, Kerala",
                                "SCTIMST is known for biomedical technology and public health.",
                                1973, "https://www.sctimst.ac.in", 4.5, InstitutionType.INSTITUTE, "NIRF Rank 10",
                                "Government", "Tech Wing, Hospital Wing", 100.0, 35.0, 16.0, 500, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(sct, "MPH", "2 Years", 60000.0, "Bachelor's + Entrance",
                                CourseCategory.MEDICAL, DegreeLevel.PG, CourseMode.FULL_TIME, 40,
                                "Institutional Entrance");

                // 11. Madras Medical College
                Institution mmc = createInstitution("Madras Medical College", "Chennai, Tamil Nadu",
                                "MMC is one of the oldest medical colleges in India, attached to RGGGH.", 1835,
                                "https://www.mmc.ac.in", 4.6, InstitutionType.COLLEGE, "NIRF Rank 11", "State Govt",
                                "Heritage Building, Huge Patient Flow", 99.0, 35.0, 15.0, 4000, 550,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(mmc, "MBBS", "5.5 Years", 20000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                // 12. King George's Medical University
                Institution kgmu = createInstitution("King George's Medical University", "Lucknow, Uttar Pradesh",
                                "KGMU is a historic medical university in North India.", 1911, "https://www.kgmu.org",
                                4.5,
                                InstitutionType.UNIVERSITY, "NIRF Rank 12", "State Govt",
                                "Historical Campus, Trauma Centre", 97.0, 36.0, 16.0, 3500, 500,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(kgmu, "MBBS", "5.5 Years", 55000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                // 13. AIIMS Jodhpur
                Institution aiimsJ = createInstitution("All India Institute of Medical Sciences, Jodhpur",
                                "Jodhpur, Rajasthan",
                                "AIIMS Jodhpur is one of the top new AIIMS.", 2012, "https://www.aiimsjodhpur.edu.in",
                                4.5,
                                InstitutionType.INSTITUTE, "NIRF Rank 13", "Government",
                                "Modern Architecture, Desert Ecosystem", 98.0, 38.0, 20.0, 1000, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(aiimsJ, "MBBS", "5.5 Years", 5800.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 125, "NEET UG");

                // 14. Vardhman Mahavir Medical College
                Institution vmmc = createInstitution("Vardhman Mahavir Medical College & Safdarjung Hospital",
                                "New Delhi, Delhi", "VMMC is attached to the famous Safdarjung Hospital.", 2001,
                                "http://www.vmmc-sjh.nic.in", 4.6, InstitutionType.COLLEGE, "NIRF Rank 14",
                                "Government",
                                "Central Location, Huge Clinical Exposure", 99.0, 40.0, 18.0, 1500, 400,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(vmmc, "MBBS", "5.5 Years", 50000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 170, "NEET UG");

                // 15. Dr. D.Y. Patil Vidyapeeth
                Institution dyp = createInstitution("Dr. D.Y. Patil Vidyapeeth", "Pune, Maharashtra",
                                "DY Patil is a renowned deemed university for medical education.", 2003,
                                "https://dpu.edu.in", 4.4, InstitutionType.DEEMED_UNIVERSITY, "NIRF Rank 15", "Private",
                                "Modern Campus, High-tech Hospital", 90.0, 28.0, 12.0, 3000, 600,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(dyp, "MBBS", "5.5 Years", 11000000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                // 16. Siksha 'O' Anusandhan
                Institution soa = createInstitution("Siksha 'O' Anusandhan", "Bhubaneswar, Odisha",
                                "SOA is a deemed university known for its medical college IMS and SUM Hospital.", 2007,
                                "https://www.soa.ac.in", 4.4, InstitutionType.DEEMED_UNIVERSITY, "NIRF Rank 16",
                                "Private",
                                "Sprawling Campus, Multi-specialty Hospital", 92.0, 25.0, 10.0, 5000, 800,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(soa, "MBBS", "5.5 Years", 9000000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                // 17. AIIMS Bhubaneswar
                Institution aiimsB = createInstitution("All India Institute of Medical Sciences, Bhubaneswar",
                                "Bhubaneswar, Odisha",
                                "AIIMS Bhubaneswar is another premier institute in the AIIMS family.",
                                2012, "https://aiimsbhubaneswar.nic.in", 4.5, InstitutionType.INSTITUTE, "NIRF Rank 17",
                                "Government", "Green Campus, Advanced Care", 97.0, 38.0, 18.0, 1000, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(aiimsB, "MBBS", "5.5 Years", 5800.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 125, "NEET UG");

                // 18. Saveetha Institute of Medical and Technical Sciences
                Institution saveetha = createInstitution("Saveetha Institute of Medical and Technical Sciences",
                                "Chennai, Tamil Nadu",
                                "Saveetha is known for its high clinical load and research output.",
                                2005, "https://www.saveetha.com", 4.4, InstitutionType.DEEMED_UNIVERSITY,
                                "NIRF Rank 18",
                                "Private", "Modern Labs, Dental College", 94.0, 26.0, 11.0, 6000, 900,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(saveetha, "MBBS", "5.5 Years", 10000000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                // 19. St. John's Medical College
                Institution stjohn = createInstitution("St. John's Medical College", "Bengaluru, Karnataka",
                                "St. John's is a top-ranked private medical college with a strong social mission.",
                                1963,
                                "https://www.stjohns.in", 4.6, InstitutionType.COLLEGE, "NIRF Rank 19", "Private",
                                "Green Campus, Huge Hospital", 95.0, 28.0, 12.0, 1000, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(stjohn, "MBBS", "5.5 Years", 3000000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 150, "NEET UG");

                // 20. SRIMST
                Institution sriram = createInstitution("Sri Ramachandra Institute of Higher Education and Research",
                                "Chennai, Tamil Nadu",
                                "SRIHER is a major deemed university with a focus on healthcare.",
                                1985, "https://www.sriramachandra.edu.in", 4.5, InstitutionType.DEEMED_UNIVERSITY,
                                "NIRF Rank 20", "Private", "Porur Campus, Medical Centre", 93.0, 27.0, 11.0, 5000, 800,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(sriram, "MBBS", "5.5 Years", 10000000.0, "Class 12 + NEET UG",
                                CourseCategory.MEDICAL, DegreeLevel.UG, CourseMode.FULL_TIME, 250, "NEET UG");

                System.out.println("✓ Added Top 20 Medical Colleges");
        }

        private void addTopDesignColleges() {
                // 1. NID Ahmedabad
                Institution nid = createInstitution("National Institute of Design, Ahmedabad", "Ahmedabad, Gujarat",
                                "NID Ahmedabad is the premier design institute in India.", 1961, "https://www.nid.edu",
                                4.9,
                                InstitutionType.INSTITUTE, "Rank 1", "Government",
                                "Heritage Campus, Design Studios, Workshops", 85.0, 25.0, 12.0, 1000, 150,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nid, "B.Des Industrial Design", "4 Years", 1200000.0, "Class 12 + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "NID DAT");
                nid.getCategories().add(InstitutionCategory.DESIGN);
                institutionRepository.save(nid);

                // 2. NIFT Delhi
                Institution nift = createInstitution("National Institute of Fashion Technology, Delhi",
                                "New Delhi, Delhi",
                                "NIFT Delhi is a leader in fashion education.", 1986, "https://www.nift.ac.in", 4.8,
                                InstitutionType.INSTITUTE, "Rank 2", "Government",
                                "Creative Campus, Resource Centre, Labs", 90.0, 18.0, 8.0, 2000, 250,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nift, "B.Des Fashion Design", "4 Years", 1000000.0, "Class 12 + NIFT Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 150, "NIFT Entrance");
                nift.getCategories().add(InstitutionCategory.DESIGN);
                institutionRepository.save(nift);

                // 3. IDC School of Design, IIT Bombay
                Institution idc = createInstitution("IDC School of Design, IIT Bombay", "Mumbai, Maharashtra",
                                "IDC is a renowned design school within IIT Bombay.", 1969, "https://idc.iitb.ac.in",
                                4.9,
                                InstitutionType.INSTITUTE, "Rank 3", "Government",
                                "Integrated with IITB, Design Labs", 95.0, 30.0, 15.0, 400, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(idc, "B.Des", "4 Years", 900000.0, "Class 12 + UCEED",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 30, "UCEED");
                idc.getCategories().add(InstitutionCategory.DESIGN);
                institutionRepository.save(idc);

                // 4. NIFT Mumbai
                Institution niftM = createInstitution("National Institute of Fashion Technology, Mumbai",
                                "Navi Mumbai, Maharashtra", "NIFT Mumbai is located in the fashion capital of India.",
                                1995,
                                "https://nift.ac.in/mumbai", 4.7, InstitutionType.INSTITUTE, "Rank 4", "Government",
                                "Modern Campus, Weaving Labs", 88.0, 16.0, 7.5, 1800, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(niftM, "B.Des Fashion Communication", "4 Years", 1000000.0, "Class 12 + NIFT Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NIFT Entrance");
                niftM.getCategories().add(InstitutionCategory.DESIGN);
                institutionRepository.save(niftM);

                // 5. NID Bengaluru
                Institution nidB = createInstitution("National Institute of Design, Bengaluru", "Bengaluru, Karnataka",
                                "NID Bengaluru focuses on R&D and digital design.", 2006, "https://nid.edu", 4.7,
                                InstitutionType.INSTITUTE, "Rank 5", "Government",
                                "IT City Campus, Digital Labs", 90.0, 22.0, 11.0, 300, 60,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nidB, "M.Des Digital Game Design", "2.5 Years", 800000.0, "Bachelor's + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.PG, CourseMode.FULL_TIME, 15, "NID DAT");
                nidB.getCategories().add(InstitutionCategory.DESIGN);
                institutionRepository.save(nidB);

                // 6. Srishti Manipal Institute
                Institution srishti = createInstitution("Srishti Manipal Institute of Art, Design and Technology",
                                "Bengaluru, Karnataka", "Srishti is known for its experimental and artistic approach.",
                                1996,
                                "https://srishtimanipalinstitute.in", 4.5, InstitutionType.COLLEGE, "Rank 6", "Private",
                                "Artistic Campus, Open Studios", 80.0, 12.0, 6.0, 1500, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(srishti, "B.Des Visual Communication", "4 Years", 2000000.0, "Class 12 + SMEAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "SMEAT");

                // 7. NIFT Bengaluru
                Institution niftB = createInstitution("National Institute of Fashion Technology, Bengaluru",
                                "Bengaluru, Karnataka", "NIFT Bengaluru is a hub for textile and tech fashion.", 1986,
                                "https://nift.ac.in/bengaluru", 4.7, InstitutionType.INSTITUTE, "Rank 7", "Government",
                                "Tech Integrated, Green Campus", 89.0, 15.0, 7.0, 1800, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(niftB, "B.Des Textile Design", "4 Years", 1000000.0, "Class 12 + NIFT Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NIFT Entrance");

                // 8. Pearl Academy Delhi
                Institution pearl = createInstitution("Pearl Academy, Delhi", "New Delhi, Delhi",
                                "Pearl Academy is a leading private design institute with strong industry links.", 1993,
                                "https://pearlacademy.com", 4.4, InstitutionType.COLLEGE, "Rank 8", "Private",
                                "Urban Campus, Fashion Labs", 85.0, 14.0, 6.5, 2500, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(pearl, "B.Des Fashion Design", "4 Years", 2500000.0, "Class 12 + Pearl Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 120,
                                "Institutional Entrance");

                // 9. NID Gandhinagar
                Institution nidG = createInstitution("National Institute of Design, Gandhinagar",
                                "Gandhinagar, Gujarat",
                                "NID Gandhinagar offers PG programs in lifestyle and apparel.", 2004, "https://nid.edu",
                                4.6,
                                InstitutionType.INSTITUTE, "Rank 9", "Government",
                                "Serene Campus, Apparel Labs", 88.0, 18.0, 9.0, 300, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nidG, "M.Des Apparel Design", "2.5 Years", 800000.0, "Bachelor's + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.PG, CourseMode.FULL_TIME, 15, "NID DAT");

                // 10. NIFT Chennai
                Institution niftC = createInstitution("National Institute of Fashion Technology, Chennai",
                                "Chennai, Tamil Nadu", "NIFT Chennai is known for leather and footwear design.", 1995,
                                "https://nift.ac.in/chennai", 4.6, InstitutionType.INSTITUTE, "Rank 10", "Government",
                                "Spacious Campus, Leather Workshops", 87.0, 14.0, 7.0, 1800, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(niftC, "B.Des Leather Design", "4 Years", 1000000.0, "Class 12 + NIFT Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NIFT Entrance");

                // 11. MIT Institute of Design
                Institution mit = createInstitution("MIT Institute of Design", "Pune, Maharashtra",
                                "MIT ID is a prominent private design school part of MIT Art, Design and Technology University.",
                                2006, "https://mitid.edu.in", 4.4, InstitutionType.COLLEGE, "Rank 11", "Private",
                                "Riverside Campus, Design Hub", 85.0, 15.0, 6.0, 2000, 250,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(mit, "B.Des Product Design", "4 Years", 1800000.0, "Class 12 + MIT DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 100, "MIT DAT");

                // 12. NIFT Hyderabad
                Institution niftH = createInstitution("National Institute of Fashion Technology, Hyderabad",
                                "Hyderabad, Telangana", "NIFT Hyderabad honors the region's rich textile heritage.",
                                1995,
                                "https://nift.ac.in/hyderabad", 4.6, InstitutionType.INSTITUTE, "Rank 12", "Government",
                                "Heritage Inspired Campus, Labs", 88.0, 14.0, 7.0, 1800, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(niftH, "B.Des Fashion Design", "4 Years", 1000000.0, "Class 12 + NIFT Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NIFT Entrance");

                // 13. Symbiosis Institute of Design
                Institution sid = createInstitution("Symbiosis Institute of Design", "Pune, Maharashtra",
                                "SID is a constituent of Symbiosis International University.", 2006,
                                "https://sid.edu.in",
                                4.3, InstitutionType.COLLEGE, "Rank 13", "Private",
                                "Urban Campus, Viman Nagar", 82.0, 12.0, 6.0, 1500, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(sid, "B.Des Communication Design", "4 Years", 1600000.0, "Class 12 + SEED",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "SEED");

                // 14. NIFT Kolkata
                Institution niftK = createInstitution("National Institute of Fashion Technology, Kolkata",
                                "Kolkata, West Bengal", "NIFT Kolkata serves the eastern region's fashion industry.",
                                1995,
                                "https://nift.ac.in/kolkata", 4.5, InstitutionType.INSTITUTE, "Rank 14", "Government",
                                "Green Campus, Salt Lake", 86.0, 13.0, 6.5, 1800, 200,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(niftK, "B.Des Leather Design", "4 Years", 1000000.0, "Class 12 + NIFT Entrance",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NIFT Entrance");

                // 15. NID Haryana
                Institution nidH = createInstitution("National Institute of Design, Haryana", "Kurukshetra, Haryana",
                                "NID Haryana is one of the new NIDs established by the Govt of India.", 2016,
                                "https://nidh.ac.in", 4.4, InstitutionType.INSTITUTE, "Rank 15", "Government",
                                "Emerging Campus, Workshops", 80.0, 12.0, 7.0, 400, 50,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nidH, "B.Des Industrial Design", "4 Years", 1000000.0, "Class 12 + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NID DAT");

                // 16. NID Madhya Pradesh
                Institution nidMP = createInstitution("National Institute of Design, Madhya Pradesh", "Bhopal, MP",
                                "NID MP upholds the design education standards of NID.", 2019, "https://nidmp.ac.in",
                                4.4,
                                InstitutionType.INSTITUTE, "Rank 16", "Government",
                                "Scenic Campus, New Labs", 78.0, 10.0, 6.0, 300, 40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nidMP, "B.Des Communication Design", "4 Years", 1000000.0, "Class 12 + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NID DAT");

                // 17. NID Assam
                Institution nidA = createInstitution("National Institute of Design, Assam", "Jorhat, Assam",
                                "NID Assam focuses on bamboo and social innovation.", 2019, "https://nidj.ac.in", 4.3,
                                InstitutionType.INSTITUTE, "Rank 17", "Government",
                                "Green Campus, Bamboo Workshops", 75.0, 10.0, 5.5, 300, 40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nidA, "B.Des Textile & Apparel", "4 Years", 1000000.0, "Class 12 + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NID DAT");

                // 18. NID Andhra Pradesh
                Institution nidAP = createInstitution("National Institute of Design, Andhra Pradesh", "Amaravati, AP",
                                "NID AP is establishing itself in the new capital region.", 2015,
                                "https://nid.ac.in/ap", 4.4,
                                InstitutionType.INSTITUTE, "Rank 18", "Government",
                                "Transit Campus, Labs", 78.0, 11.0, 6.0, 300, 40,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, true);
                createCourse(nidAP, "B.Des Industrial Design", "4 Years", 1000000.0, "Class 12 + NID DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 60, "NID DAT");

                // 19. CEPT University
                Institution cept = createInstitution("CEPT University", "Ahmedabad, Gujarat",
                                "CEPT is a premier university for architecture, planning and design.", 1962,
                                "https://cept.ac.in", 4.6, InstitutionType.UNIVERSITY, "Rank 19", "Private",
                                "Open Campus, Studios", 85.0, 12.0, 7.0, 2000, 300,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(cept, "B.Des Interior Design", "5 Years", 2000000.0, "Class 12 + UCEED/NATA",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 80,
                                "Institutional Entrance");

                // 20. UID Karnavati
                Institution uid = createInstitution("Unitedworld Institute of Design (UID)", "Gandhinagar, Gujarat",
                                "UID is a constituent of Karnavati University.", 2011,
                                "https://karnavatiuniversity.edu.in/uid",
                                4.3, InstitutionType.COLLEGE, "Rank 20", "Private",
                                "Modern Campus, Labs", 80.0, 10.0, 5.0, 2000, 250,
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true, false);
                createCourse(uid, "B.Des Product Design", "4 Years", 2200000.0, "Class 12 + UID DAT",
                                CourseCategory.DESIGN, DegreeLevel.UG, CourseMode.FULL_TIME, 120, "UID DAT");

                System.out.println("✓ Added Top 20 Design Colleges");
        }

        private void addNewsArticles() {
                // Use the idempotent helper method for all articles
                // 1. JEE Main Date
                createArticle("JEE Main 2025 Dates Announced",
                                "The National Testing Agency (NTA) has announced the dates for JEE Main 2025. Session 1 will be held in January and Session 2 in April.",
                                "JEE Main 2025 dates are out. Session 1 in Jan, Session 2 in April.", "NTA News Desk",
                                LocalDateTime.now().minusDays(2), ArticleCategory.EXAM_NEWS,
                                "JEE Main, NTA, Engineering",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 2. NEET UG Patterns
                createArticle("NEET UG 2025: No Change in Exam Pattern",
                                "The NTA has clarified that there will be no changes to the NEET UG 2025 exam pattern. The syllabus remains valid as per the NMC guidelines.",
                                "NTA confirms NEET UG 2025 pattern remains unchanged.", "Education Bureau",
                                LocalDateTime.now().minusDays(5), ArticleCategory.EXAM_NEWS, "NEET UG, Medical, NTA",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 3. CBSE Datesheet
                createArticle("CBSE Class 10 and 12 Date Sheet Expected Soon",
                                "The Central Board of Secondary Education (CBSE) is expected to release the date sheet for Class 10 and 12 board exams by the end of this month.",
                                "CBSE Board Exam 2025 date sheet expected soon.", "School Desk",
                                LocalDateTime.now().minusDays(1), ArticleCategory.EDUCATION_NEWS,
                                "CBSE, Boards, Class 10, Class 12",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 4. IIT Madras Ranking
                createArticle("IIT Madras Retains Top Spot in NIRF Rankings 2024",
                                "For the sixth consecutive year, IIT Madras has topped the NIRF India Rankings in the overall category, showcasing its academic excellence.",
                                "IIT Madras tops NIRF Rankings again.", "Campus Reporter",
                                LocalDateTime.now().minusDays(10),
                                ArticleCategory.COLLEGE_NEWS, "IIT Madras, NIRF, Ranking",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 5. Study Abroad Trends
                createArticle("Study Abroad: UK Visa Rules Tightened for Dependents",
                                "The UK government has implemented stricter visa rules for international students bringing dependents, affecting many master's applicants.",
                                "UK tightens student visa rules for dependents.", "Global Ed",
                                LocalDateTime.now().minusDays(15),
                                ArticleCategory.CAREER_GUIDANCE, "Study Abroad, UK, Visa",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 6. CAT Result
                createArticle("CAT 2024 Results Declared, 14 Students Score 100 Percentile",
                                "IIM Lucknow has announced the CAT 2024 results. 14 students have achieved the perfect 100 percentile score.",
                                "CAT 2024 results out, 14 toppers.", "MBA Desk", LocalDateTime.now().minusDays(3),
                                ArticleCategory.EXAM_NEWS, "CAT, MBA, IIM",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 7. GATE Admit Card
                createArticle("GATE 2025 Admit Cards to be Released next week",
                                "IISc Bangalore will release the GATE 2025 admit cards on the official website. Candidates can download using their enrollment ID.",
                                "GATE 2025 admit cards coming soon.", "Tech News", LocalDateTime.now().minusHours(5),
                                ArticleCategory.EXAM_NEWS, "GATE, Engineering, PSU",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 8. New IIMs
                createArticle("Cabinet Approves Establishment of 2 New IIMs",
                                "The Union Cabinet has given the nod for setting up two new IIMs to boost management education in the country.",
                                "Two new IIMs approved by Cabinet.", "Govt News", LocalDateTime.now().minusDays(20),
                                ArticleCategory.COLLEGE_NEWS, "IIM, MBA, Education Policy",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 9. Scholarship Alert
                createArticle("Applications Open for PMSS Scholarship 2025",
                                "The Prime Minister's Scholarship Scheme (PMSS) for RPF/RPSF is now accepting applications. Eligible students can apply through the National Scholarship Portal.",
                                "PMSS Scholarship 2025 applications open.", "Scholarship News",
                                LocalDateTime.now().minusDays(1), ArticleCategory.SCHOLARSHIP_NEWS,
                                "Scholarship, PMSS, RPF",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 10. Digital University
                createArticle("India's First Digital University to Start Operations in July",
                                "The proposed Digital University will offer skill-based courses and degree programs completely online, increasing accessibility.",
                                "Digital University to launch this July.", "Tech Ed", LocalDateTime.now().minusDays(12),
                                ArticleCategory.TECHNOLOGY_NEWS, "Digital University, Online Learning, EdTech",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 11. UPSC Prelims
                createArticle("UPSC CSE Prelims 2025: Key Preparation Tips",
                                "With the UPSC Prelims approaching, experts share vital strategies for revision and mock test analysis.",
                                "Tips for UPSC CSE Prelims 2025.", "Civil Services Mentor",
                                LocalDateTime.now().minusDays(6),
                                ArticleCategory.CAREER_GUIDANCE, "UPSC, IAS, Preparation",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 12. Medical Seats
                createArticle("Government Adds 5000 New Medical Seats for 2025 Session",
                                "In a major boost to medical aspirants, the Health Ministry has sanctioned 5000 additional MBBS seats across various states.",
                                "5000 new MBBS seats added.", "Health Bureau", LocalDateTime.now().minusDays(8),
                                ArticleCategory.ADMISSION_UPDATES, "MBBS, NEET, Medical Counseling",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 13. CLAT Results
                createArticle("CLAT 2025 Results: Counseling Schedule Released",
                                "The Consortium of NLUs has released the result and counseling schedule for CLAT 2025. Registration starts tomorrow.",
                                "CLAT 2025 results and counseling schedule out.", "Law Desk",
                                LocalDateTime.now().minusHours(12),
                                ArticleCategory.EXAM_NEWS, "CLAT, Law, NLU",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 14. AI in Education
                createArticle("How AI is Transforming Classroom Learning in India",
                                "From personalized learning paths to automated grading, Artificial Intelligence is reshaping the Indian education landscape.",
                                "AI's impact on Indian classrooms.", "Tech Ed", LocalDateTime.now().minusDays(14),
                                ArticleCategory.TECHNOLOGY_NEWS, "AI, EdTech, Future of Work",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 15. Board Exam Stress
                createArticle("Managing Board Exam Stress: Tips for Students and Parents",
                                "Psychologists advise on maintaining a healthy routine and open communication to tackle exam anxiety.",
                                "Dealing with board exam stress.", "Wellness", LocalDateTime.now().minusDays(2),
                                ArticleCategory.GENERAL, "Mental Health, Exams, Parenting",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 16. Engineering Placements
                createArticle("Tech Placements 2025: CS and AI Branches See Highest Packages",
                                "Early placement reports from top IITs and NITs suggest a surge in offers for Computer Science and AI specializations.",
                                "CS and AI lead placement offers.", "Career News", LocalDateTime.now().minusDays(7),
                                ArticleCategory.COLLEGE_NEWS, "Placements, Engineering, Jobs",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 17. CUET UG Update
                createArticle("CUET UG 2025: List of Participating Universities Expanded",
                                "More private and deemed universities have joined the CUET UG framework for the 2025 academic session.",
                                "More universities join CUET UG.", "Admission Cell", LocalDateTime.now().minusDays(4),
                                ArticleCategory.ADMISSION_UPDATES, "CUET, Admissions, UG",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 18. CA Exams
                createArticle("ICAI Releases Schedule for CA Foundation and Inter Exams",
                                "The Institute of Chartered Accountants of India has published the exam timetable for the May 2025 cycle.",
                                "ICAI releases CA exam schedule.", "Commerce Desk", LocalDateTime.now().minusDays(9),
                                ArticleCategory.EXAM_NEWS, "CA, ICAI, Commerce",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 19. Overseas Scholarships
                createArticle("Top 5 Scholarships for Indian Students to Study in USA",
                                "A comprehensive guide to the most prestigious scholarships available for Indian students planning to study in the US.",
                                "Best scholarships for USA.", "Study Abroad", LocalDateTime.now().minusDays(11),
                                ArticleCategory.SCHOLARSHIP_NEWS, "Scholarships, USA, Study Abroad",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                // 20. New Education Policy
                createArticle("NEP 2020: 4-Year Undergraduate Program Implementation Status",
                                "Universities across the nation are moving towards the 4-year FYUP model as per the National Education Policy 2020.",
                                "Status of 4-year UG program rollout.", "Policy Watch",
                                LocalDateTime.now().minusDays(18),
                                ArticleCategory.EDUCATION_NEWS, "NEP 2020, Higher Education, Policy",
                                "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80",
                                true);

                System.out.println("✓ Added 20 News Articles");
        }

        private void removeDuplicateArticles() {
                List<Article> allArticles = articleRepository.findAll();
                java.util.Set<String> titles = new java.util.HashSet<>();
                List<Article> toDelete = new ArrayList<>();

                for (Article a : allArticles) {
                        if (titles.contains(a.getTitle())) {
                                toDelete.add(a);
                        } else {
                                titles.add(a.getTitle());
                        }
                }

                if (!toDelete.isEmpty()) {
                        System.out.println("Removing " + toDelete.size() + " duplicate articles...");
                        articleRepository.deleteAll(toDelete);
                }
        }

        private void addTopRankings() {
                // OVERALL Rankings (2025 Dummy)
                createRanking("Indian Institute of Technology Madras", 1, 2025, Ranking.RankingCategory.OVERALL, "NIRF",
                                95.0);
                createRanking("Indian Institute of Science, Bengaluru", 2, 2025, Ranking.RankingCategory.OVERALL,
                                "NIRF", 92.0);
                createRanking("Indian Institute of Technology Bombay", 3, 2025, Ranking.RankingCategory.OVERALL, "NIRF",
                                90.0);
                createRanking("Indian Institute of Technology Delhi", 4, 2025, Ranking.RankingCategory.OVERALL, "NIRF",
                                88.0);
                createRanking("Indian Institute of Technology Kanpur", 5, 2025, Ranking.RankingCategory.OVERALL, "NIRF",
                                85.0);
                createRanking("All India Institute of Medical Sciences, New Delhi", 6, 2025,
                                Ranking.RankingCategory.OVERALL, "NIRF", 84.0);
                createRanking("Indian Institute of Technology Kharagpur", 7, 2025, Ranking.RankingCategory.OVERALL,
                                "NIRF", 82.0);
                createRanking("Indian Institute of Technology Roorkee", 8, 2025, Ranking.RankingCategory.OVERALL,
                                "NIRF", 80.0);
                createRanking("Indian Institute of Technology Guwahati", 9, 2025, Ranking.RankingCategory.OVERALL,
                                "NIRF", 78.0);
                createRanking("Jawaharlal Nehru University", 10, 2025, Ranking.RankingCategory.OVERALL, "NIRF", 75.0);

                // MANAGEMENT Rankings (2025 Dummy)
                createRanking("Faculty of Management Studies", 1, 2025, Ranking.RankingCategory.MBA, "NIRF", 90.0);
                createRanking("XLRI - Xavier School of Management", 2, 2025, Ranking.RankingCategory.MBA, "NIRF", 88.0);
                createRanking("Indian School of Business", 3, 2025, Ranking.RankingCategory.MBA, "NIRF", 85.0);
                createRanking("Indian Institute of Technology Delhi", 4, 2025, Ranking.RankingCategory.MBA, "NIRF",
                                84.0);
                createRanking("S.P. Jain Institute of Management and Research", 5, 2025, Ranking.RankingCategory.MBA,
                                "NIRF", 82.0);
                createRanking("Management Development Institute", 6, 2025, Ranking.RankingCategory.MBA, "NIRF", 80.0);
                createRanking("Indian Institute of Foreign Trade", 7, 2025, Ranking.RankingCategory.MBA, "NIRF", 79.0);
                createRanking("Jamnalal Bajaj Institute of Management Studies", 8, 2025, Ranking.RankingCategory.MBA,
                                "NIRF", 78.0);
                createRanking("Narsee Monjee Institute of Management Studies", 9, 2025, Ranking.RankingCategory.MBA,
                                "NIRF", 76.0);
                createRanking("Indian Institute of Technology Bombay", 10, 2025, Ranking.RankingCategory.MBA, "NIRF",
                                75.0);

                // NIRF Engineering Rankings (2025 Dummy)
                createRanking("Indian Institute of Technology Madras", 1, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 90.0);
                createRanking("Indian Institute of Technology Delhi", 2, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 88.0);
                createRanking("Indian Institute of Technology Bombay", 3, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 85.0);
                createRanking("Indian Institute of Technology Kanpur", 4, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 84.0);
                createRanking("Indian Institute of Technology Kharagpur", 5, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 82.0);
                createRanking("Indian Institute of Technology Roorkee", 6, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 80.0);
                createRanking("Indian Institute of Technology Guwahati", 7, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 78.0);
                createRanking("National Institute of Technology Tiruchirappalli", 8, 2025,
                                Ranking.RankingCategory.ENGINEERING, "NIRF", 75.0);
                createRanking("Indian Institute of Technology Hyderabad", 9, 2025, Ranking.RankingCategory.ENGINEERING,
                                "NIRF", 74.0);
                createRanking("Vellore Institute of Technology", 10, 2025, Ranking.RankingCategory.ENGINEERING, "NIRF",
                                72.0);

                // NIRF Medical Rankings (2025 Dummy)
                createRanking("All India Institute of Medical Sciences, New Delhi", 1, 2025,
                                Ranking.RankingCategory.MEDICAL, "NIRF", 95.0);
                createRanking("Post Graduate Institute of Medical Education and Research", 2, 2025,
                                Ranking.RankingCategory.MEDICAL, "NIRF", 92.0);
                createRanking("Christian Medical College", 3, 2025, Ranking.RankingCategory.MEDICAL, "NIRF", 90.0);
                createRanking("National Institute of Mental Health and Neuro Sciences", 4, 2025,
                                Ranking.RankingCategory.MEDICAL, "NIRF", 88.0);
                createRanking("Jawaharlal Institute of Postgraduate Medical Education & Research", 5, 2025,
                                Ranking.RankingCategory.MEDICAL, "NIRF", 85.0);
                createRanking("Amrita Institute of Medical Sciences", 6, 2025, Ranking.RankingCategory.MEDICAL, "NIRF",
                                82.0);
                createRanking("Sanjay Gandhi Postgraduate Institute of Medical Sciences", 7, 2025,
                                Ranking.RankingCategory.MEDICAL, "NIRF", 80.0);
                createRanking("Institute of Medical Sciences, BHU", 8, 2025, Ranking.RankingCategory.MEDICAL, "NIRF",
                                78.0);
                createRanking("Kasturba Medical College", 9, 2025, Ranking.RankingCategory.MEDICAL, "NIRF", 76.0);
                createRanking("Sree Chitra Tirunal Institute for Medical Sciences and Technology", 10, 2025,
                                Ranking.RankingCategory.MEDICAL, "NIRF", 75.0);

                System.out.println("✓ Added Top Rankings (Overall, Engineering, Medical, Management)");
        }

        private void createRanking(String institutionName, Integer rank, Integer year, Ranking.RankingCategory category,
                        String agency, Double score) {
                // Find institution carefully
                java.util.Optional<Institution> institutionOpt = institutionRepository.findByName(institutionName);
                if (institutionOpt.isPresent()) {
                        Ranking ranking = new Ranking(institutionOpt.get(), rank, year, category, agency, score);
                        rankingRepository.save(ranking);
                } else {
                        System.out.println("Warning: Institution not found for ranking: " + institutionName);
                }
        }

        private void addScholarships() {
                if (scholarshipRepository.count() > 0)
                        return;

                System.out.println("Adding sample scholarships...");
                // Fetch a sample institution to link
                Institution iitb = institutionRepository.findByName("Indian Institute of Technology Bombay")
                                .orElse(null);

                // Merit Based
                Scholarship merit = new Scholarship("National Merit Scholarship",
                                "For top rankers in class 12 boards.", 50000.0, "Class 12 > 90%",
                                LocalDate.now().plusMonths(2), "Govt of India", "https://scholarships.gov.in",
                                Scholarship.ScholarshipType.MERIT_BASED, iitb);
                scholarshipRepository.save(merit);

                Scholarship kvpy = new Scholarship("KVPY Fellowship", "For students interested in research sciences.",
                                80000.0, "Class 11/12 Science", LocalDate.now().plusMonths(3), "DST",
                                "https://kvpy.iisc.ernet.in", Scholarship.ScholarshipType.MERIT_BASED, iitb);
                scholarshipRepository.save(kvpy);

                scholarshipRepository.save(
                                new Scholarship("NTSE Scholarship", "National level scholarship for class 10 students.",
                                                20000.0, "Class 10 Student", LocalDate.now().plusMonths(1), "NCERT",
                                                "https://ncert.nic.in", Scholarship.ScholarshipType.MERIT_BASED));
                scholarshipRepository.save(new Scholarship("Inspire Scholarship",
                                "For top 1% students in board exams pursuing basic sciences.", 80000.0,
                                "Top 1% in Class 12", LocalDate.now().plusMonths(4), "DST",
                                "https://online-inspire.gov.in", Scholarship.ScholarshipType.MERIT_BASED));
                scholarshipRepository.save(new Scholarship("Rhodes Scholarship India",
                                "Prestigious scholarship for Oxford University.", 3000000.0, "Graduate",
                                LocalDate.now().plusMonths(6), "Rhodes Trust", "https://rhodeshouse.ox.ac.uk",
                                Scholarship.ScholarshipType.MERIT_BASED));

                // Need Based
                scholarshipRepository.save(new Scholarship("Central Sector Scheme of Scholarship",
                                "For college and university students from low income families.", 10000.0,
                                "Income < 8L PA", LocalDate.now().plusMonths(2), "MoE", "https://scholarships.gov.in",
                                Scholarship.ScholarshipType.NEED_BASED));
                scholarshipRepository.save(new Scholarship("Post Matric Scholarship for SC/ST",
                                "Financial assistance for SC/ST students.", 15000.0, "SC/ST Categories",
                                LocalDate.now().plusMonths(3), "Ministry of Social Justice",
                                "https://scholarships.gov.in", Scholarship.ScholarshipType.NEED_BASED));
                scholarshipRepository.save(new Scholarship("Merit-cum-Means Scholarship",
                                "For professional and technical courses.", 25000.0, "Merit + Low Income",
                                LocalDate.now().plusMonths(2), "MoMA", "https://scholarships.gov.in",
                                Scholarship.ScholarshipType.NEED_BASED));
                scholarshipRepository.save(new Scholarship("HDFC Badhte Kadam", "For students facing financial crisis.",
                                30000.0, "Crisis affected", LocalDate.now().plusMonths(1), "HDFC Bank",
                                "https://hdfc.com", Scholarship.ScholarshipType.NEED_BASED));
                scholarshipRepository.save(new Scholarship("Vidyasaarathi Scholarship",
                                "Various corporate scholarships.", 40000.0, "Varies", LocalDate.now().plusMonths(2),
                                "NSDL", "https://vidyasaarathi.co.in", Scholarship.ScholarshipType.NEED_BASED));

                // Sports
                scholarshipRepository.save(new Scholarship("Khelo India Scholarship", "For talented sports persons.",
                                120000.0, "National Level Player", LocalDate.now().plusMonths(2), "SAI",
                                "https://kheloindia.gov.in", Scholarship.ScholarshipType.SPORTS));
                scholarshipRepository.save(
                                new Scholarship("AAI Sports Scholarship", "Airports Authority of India scholarship.",
                                                60000.0, "Represented State/Nation", LocalDate.now().plusMonths(3),
                                                "AAI", "https://aai.aero", Scholarship.ScholarshipType.SPORTS));
                scholarshipRepository.save(new Scholarship("Indian Oil Sports Scholarship",
                                "For promising young players.", 100000.0, "State Level+", LocalDate.now().plusMonths(2),
                                "Indian Oil", "https://iocl.com", Scholarship.ScholarshipType.SPORTS));
                scholarshipRepository.save(new Scholarship("ONGC Sports Scholarship", "Support for upcoming athletes.",
                                80000.0, "National Level", LocalDate.now().plusMonths(3), "ONGC",
                                "https://ongcindia.com", Scholarship.ScholarshipType.SPORTS));

                // Minority & Girl Child
                scholarshipRepository.save(new Scholarship("Maulana Azad National Fellowship",
                                "For minority students pursuing M.Phil/Ph.D.", 300000.0, "Minority Community",
                                LocalDate.now().plusMonths(4), "MoMA", "https://scholarships.gov.in",
                                Scholarship.ScholarshipType.MINORITY));
                scholarshipRepository.save(new Scholarship("Begum Hazrat Mahal National Scholarship",
                                "For meritorious girl students from minority communities.", 6000.0, "Minority Girls",
                                LocalDate.now().plusMonths(2), "MAEF", "https://maef.nic.in",
                                Scholarship.ScholarshipType.GIRL_CHILD));
                scholarshipRepository.save(new Scholarship("CBSE Single Girl Child Scholarship",
                                "For single girl child of a family.", 12000.0, "Single Girl Child",
                                LocalDate.now().plusMonths(2), "CBSE", "https://cbse.gov.in",
                                Scholarship.ScholarshipType.GIRL_CHILD));
                scholarshipRepository.save(new Scholarship("AICTE Pragati Scholarship",
                                "For girl students in technical education.", 50000.0, "Girl in Technical Course",
                                LocalDate.now().plusMonths(2), "AICTE", "https://aicte-india.org",
                                Scholarship.ScholarshipType.GIRL_CHILD));
                scholarshipRepository.save(new Scholarship("L'Oreal India For Young Women in Science",
                                "For young women in science.", 250000.0, "Class 12 Science",
                                LocalDate.now().plusMonths(2), "L'Oreal", "https://loreal.com",
                                Scholarship.ScholarshipType.GIRL_CHILD));

                // General
                scholarshipRepository.save(new Scholarship("Tata Trusts Scholarship",
                                "For higher education and medical/engineering.", 100000.0, "Merit Based",
                                LocalDate.now().plusMonths(2), "Tata Trusts", "https://tatatrusts.org",
                                Scholarship.ScholarshipType.GENERAL));

                System.out.println("✓ Added 20 Scholarships");
        }

        private void seedFirstcryIntellitots() {
                String email = "firstcry@example.com";
                String password = "Firstcry123";
                String name = "Firstcry Intellitots Preschool";

                if (userRepository.findByEmail(email).isPresent()) {
                        System.out.println("Firstcry user already exists.");
                        return;
                }

                // Create User
                User user = new User();
                user.setUsername("firstcry_admin");
                user.setEmail(email);
                user.setPassword(passwordEncoder.encode(password));
                user.setRole(User.Role.INSTITUTION);
                user.setEnabled(true);
                user = userRepository.save(user);

                // Create Institution
                Institution inst = new Institution();
                inst.setName(name);
                inst.setLocation("Mumbai");
                inst.setDescription("Firstcry Intellitots Preschool is a premium nursery school.");
                inst.setEstablishedYear(2010);
                inst.setWebsite("https://www.firstcryintellitots.com");
                inst.setRating(4.8);
                inst.setType(InstitutionType.NURSERY_SCHOOL);
                inst.getTypes().add(InstitutionType.NURSERY_SCHOOL);
                inst.setPaymentStatus(PaymentStatus.COMPLETED);
                inst.setIsVerified(true);
                inst.setIsFeatured(true);
                inst.setImageUrl(
                                "https://images.unsplash.com/photo-1503676260728-1c00da094a0b?w=800&h=400&fit=crop&q=80");
                inst.setUser(user);

                institutionRepository.save(inst);
                System.out.println("✓ Seeded: " + name + " with admin: " + email);

                // Add 4 courses for Firstcry
                createRequestedCourse(inst, "Playgroup", "1 Year", 50000.0, "Age 1.5-2.5", CourseCategory.NURSERY,
                                DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 20, "Direct Admission");
                createRequestedCourse(inst, "Nursery", "1 Year", 60000.0, "Age 2.5-3.5", CourseCategory.NURSERY,
                                DegreeLevel.NURSERY, CourseMode.FULL_TIME, 20, "Direct Admission");
                createRequestedCourse(inst, "LKG", "1 Year", 65000.0, "Age 3.5-4.5", CourseCategory.NURSERY,
                                DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 20, "Direct Admission");
                createRequestedCourse(inst, "UKG", "1 Year", 70000.0, "Age 4.5-5.5", CourseCategory.NURSERY,
                                DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 20, "Direct Admission");
        }

        private void seedLittleElly() {
                String email = "littleelly@example.com";
                String password = "LittleElly123";
                String name = "Little Elly Preschool";

                if (userRepository.findByEmail(email).isPresent()) {
                        System.out.println("Little Elly user already exists.");
                        return;
                }

                // Create User
                User user = new User();
                user.setUsername("littleelly_admin");
                user.setEmail(email);
                user.setPassword(passwordEncoder.encode(password));
                user.setRole(User.Role.INSTITUTION);
                user.setEnabled(true);
                user = userRepository.save(user);

                // Create Institution
                Institution inst = new Institution();
                inst.setName(name);
                inst.setLocation("Bangalore");
                inst.setDescription(
                                "Little Elly is a premium preschool chain offering quality early childhood education.");
                inst.setEstablishedYear(2004);
                inst.setWebsite("https://www.littleelly.com");
                inst.setRating(4.7);
                inst.setType(InstitutionType.NURSERY_SCHOOL);
                inst.getTypes().add(InstitutionType.NURSERY_SCHOOL);
                inst.setPaymentStatus(PaymentStatus.COMPLETED);
                inst.setIsVerified(true);
                inst.setIsFeatured(true);
                inst.setImageUrl(
                                "https://images.unsplash.com/photo-1516627145497-ae69688df174?w=800&h=400&fit=crop&q=80");
                inst.setUser(user);

                institutionRepository.save(inst);
                System.out.println("✓ Seeded: " + name + " with admin: " + email);

                // Add 4 courses for Little Elly
                createRequestedCourse(inst, "Toddler Program", "1 Year", 45000.0, "Age 1.5-2.5", CourseCategory.NURSERY,
                                DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 15, "Direct Admission");
                createRequestedCourse(inst, "Pre-Nursery", "1 Year", 55000.0, "Age 2.5-3.5", CourseCategory.NURSERY,
                                DegreeLevel.NURSERY, CourseMode.FULL_TIME, 15, "Direct Admission");
                createRequestedCourse(inst, "Junior KG", "1 Year", 60000.0, "Age 3.5-4.5", CourseCategory.NURSERY,
                                DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 15, "Direct Admission");
                createRequestedCourse(inst, "Senior KG", "1 Year", 65000.0, "Age 4.5-5.5", CourseCategory.NURSERY,
                                DegreeLevel.PRE_PRIMARY, CourseMode.FULL_TIME, 15, "Direct Admission");
        }

        private void seedBangaloreSchools() {
                // Name, Email, Password, Location, Board, Grade Range
                String[][] schoolData = {
                                { "Indus International School", "indus@example.com", "Indus123", "Sarjapur", "IB",
                                                "Nursery - Grade 12" },
                                { "The Valley School", "valleyschool@example.com", "Valley123", "Kanakapura Road",
                                                "ICSE",
                                                "Grade 1 - 12" },
                                { "Greenwood High International School", "greenwood@example.com", "Greenwood123",
                                                "Sarjapur Road", "IB/IGCSE", "Nursery - Grade 12" },
                                { "Mallya Aditi International School", "mallyaaditi@example.com", "Mallya123",
                                                "Yelahanka", "IGCSE", "Grade 1 - 12" },
                                { "Bishop Cotton Boys' School", "bishopcotton@example.com", "Bishop123",
                                                "St. Marks Road", "ICSE", "LKG - Grade 12" }
                };

                for (String[] data : schoolData) {
                        String name = data[0];
                        String email = data[1];
                        String password = data[2];
                        String location = data[3];
                        String board = data[4];
                        String gradeRange = data[5];

                        User user;
                        if (userRepository.findByEmail(email).isPresent()) {
                                user = userRepository.findByEmail(email).get();
                                System.out.println("Updating existing school: " + name);
                        } else {
                                // Create User
                                user = new User();
                                user.setUsername(name.toLowerCase().replace(" ", "_").replace("'", ""));
                                user.setEmail(email);
                                user.setPassword(passwordEncoder.encode(password));
                                user.setRole(User.Role.INSTITUTION);
                                user.setEnabled(true);
                                user = userRepository.save(user);
                        }

                        // Create or Update Institution
                        Institution inst = institutionRepository.findByName(name).orElse(new Institution());
                        inst.setName(name);
                        inst.setLocation(location + ", Bangalore");
                        if (inst.getDescription() == null || inst.getDescription().isEmpty()) {
                                inst.setDescription(name
                                                + " is a premier educational institution in Bangalore, committed to excellence in academics and extracurricular activities.");
                        }
                        inst.setWebsite("https://example.com/" + name.toLowerCase().replace(" ", "-").replace("'", ""));
                        if (inst.getRating() == null) {
                                inst.setRating(4.5 + (Math.random() * 0.4)); // Random rating between 4.5 and 4.9
                        }
                        inst.setType(InstitutionType.SCHOOL);
                        inst.setBoard(board);
                        inst.setGradeRange(gradeRange);

                        if (!inst.getTypes().contains(InstitutionType.SCHOOL)) {
                                inst.getTypes().add(InstitutionType.SCHOOL);
                        }
                        inst.setPaymentStatus(PaymentStatus.COMPLETED);
                        inst.setIsVerified(true);

                        // Specific images for schools (recruit only if empty to preserve updates)
                        if (inst.getImageUrl() == null || inst.getImageUrl().isEmpty()) {
                                String imageUrl = "https://images.unsplash.com/photo-1523050335192-ce1dee71a04f?w=800&h=400&fit=crop&q=80";
                                if (name.contains("Indus"))
                                        imageUrl = "https://images.unsplash.com/photo-1523050335192-ce1dee71a04f?w=800&h=400&fit=crop&q=80";
                                else if (name.contains("Valley"))
                                        imageUrl = "https://images.unsplash.com/photo-1497633762265-9d179a990aa6?w=800&h=400&fit=crop&q=80";
                                else if (name.contains("Greenwood"))
                                        imageUrl = "https://images.unsplash.com/photo-1509062522246-3755977927d7?w=800&h=400&fit=crop&q=80";
                                else if (name.contains("Mallya"))
                                        imageUrl = "https://images.unsplash.com/photo-1511632765486-a01980e01a18?w=800&h=400&fit=crop&q=80";
                                else if (name.contains("Bishop"))
                                        imageUrl = "https://images.unsplash.com/photo-1524178232363-1fb2b075b655?w=800&h=400&fit=crop&q=80";
                                inst.setImageUrl(imageUrl);
                        }

                        inst.setUser(user);

                        // Set default visibility preferences
                        inst.setShowFees(false);
                        inst.setShowPlacements(false);

                        institutionRepository.save(inst);
                        System.out.println("✓ Seeded/Updated School: " + name + " [Board: " + board + ", Grades: "
                                        + gradeRange + "]");
                        // Add 4 courses for School
                        createRequestedCourse(inst, "Primary Division (Grade 1-5)", "5 Years", 120000.0, "Age 6+",
                                        CourseCategory.PRIMARY, DegreeLevel.PRIMARY, CourseMode.FULL_TIME, 40,
                                        "Merit/Direct");
                        createRequestedCourse(inst, "Middle School (Grade 6-8)", "3 Years", 150000.0, "Grade 5 Pass",
                                        CourseCategory.SECONDARY, DegreeLevel.UPPER_PRIMARY, CourseMode.FULL_TIME, 40,
                                        "Entrance Exam");
                        createRequestedCourse(inst, "Secondary School (Grade 9-10)", "2 Years", 180000.0,
                                        "Grade 8 Pass", CourseCategory.SECONDARY, DegreeLevel.SECONDARY,
                                        CourseMode.FULL_TIME, 40, "Entrance Exam");
                        createRequestedCourse(inst, "Sr. Secondary (Grade 11-12)", "2 Years", 200000.0, "Grade 10 Pass",
                                        CourseCategory.HIGHER_SECONDARY, DegreeLevel.HIGHER_SECONDARY,
                                        CourseMode.FULL_TIME, 40, "Entrance Exam");
                }

        }

        private void seedBangaloreColleges() {
                // {Name, Email, Password, Type, Location}
                String[][] collegeData = {
                                // MBA
                                { "IIM Bangalore", "iimb@example.com", "IIMB123", "MBA_COLLEGE", "Bannerghatta Road" },
                                { "XIME Bangalore", "xime@example.com", "XIME123", "MBA_COLLEGE", "Electronic City" },
                                { "Alliance University", "alliance@example.com", "Alliance123", "MBA_COLLEGE",
                                                "Anekal" },
                                { "Christ University", "christ@example.com", "Christ123", "MBA_COLLEGE", "Hosur Road" },
                                { "SIBM Bangalore", "sibm@example.com", "SIBM123", "MBA_COLLEGE", "Electronic City" },
                                // Engineering
                                { "RV College of Engineering", "rvce@example.com", "RVCE123", "ENGINEERING_COLLEGE",
                                                "Mysore Road" },
                                { "BMS College of Engineering", "bmsce@example.com", "BMSCE123", "ENGINEERING_COLLEGE",
                                                "Basavanagudi" },
                                { "PES University", "pes@example.com", "PES123", "ENGINEERING_COLLEGE",
                                                "Banashankari" },
                                { "M.S. Ramaiah Institute of Technology", "msrit@example.com", "MSRIT123",
                                                "ENGINEERING_COLLEGE", "MSR Nagar" },
                                { "Bangalore Institute of Technology", "bit@example.com", "BIT123",
                                                "ENGINEERING_COLLEGE", "V.V. Puram" },
                                // Design
                                { "Srishti Manipal Institute", "srishti@example.com", "Srishti123", "DESIGN_COLLEGE",
                                                "Yelahanka" },
                                { "NIFT Bangalore", "nift@example.com", "NIFT123", "DESIGN_COLLEGE", "HSR Layout" },
                                { "NICC International College", "nicc@example.com", "NICC123", "DESIGN_COLLEGE",
                                                "Kalyan Nagar" },
                                { "JD Institute of Fashion Technology", "jdinstitute@example.com", "JD123",
                                                "DESIGN_COLLEGE", "Brigade Road" },
                                { "LISAA School of Design", "lisaa@example.com", "LISAA123", "DESIGN_COLLEGE",
                                                "Koramangala" }
                };

                for (String[] data : collegeData) {
                        String name = data[0];
                        String email = data[1];
                        String password = data[2];
                        String typeStr = data[3];
                        String location = data[4];

                        if (userRepository.findByEmail(email).isPresent()) {
                                System.out.println(name + " user already exists.");
                                continue;
                        }

                        // Map String to InstitutionType
                        InstitutionType type;
                        if (typeStr.equals("MBA_COLLEGE"))
                                type = InstitutionType.COLLEGE; // We use COLLEGE and name keywords for dashboard tabs
                        else if (typeStr.equals("ENGINEERING_COLLEGE"))
                                type = InstitutionType.COLLEGE;
                        else
                                type = InstitutionType.COLLEGE;

                        // Create User
                        User user = new User();
                        user.setUsername(name.toLowerCase().replace(" ", "_").replace(".", ""));
                        user.setEmail(email);
                        user.setPassword(passwordEncoder.encode(password));
                        user.setRole(User.Role.INSTITUTION);
                        user.setEnabled(true);
                        user = userRepository.save(user);

                        // Create Institution
                        Institution inst = new Institution();
                        inst.setName(name);
                        inst.setLocation(location + ", Bangalore");
                        inst.setDescription(name + " is a leading institution in "
                                        + typeStr.replace("_", " ").toLowerCase() + " in Bangalore.");
                        inst.setWebsite("https://example.com/" + name.toLowerCase().replace(" ", "-").replace(".", ""));
                        inst.setRating(4.2 + (Math.random() * 0.7));
                        inst.setType(type);
                        inst.getTypes().add(type);

                        // Add sub-type specific identifiers for our dashboard filters if needed
                        // (Our AdminDashboardController uses name matching for Engineering, MBA,
                        // Design)

                        inst.setPaymentStatus(PaymentStatus.COMPLETED);
                        inst.setIsVerified(true);
                        inst.setIsFeatured(Math.random() > 0.7);
                        // Variety of images for colleges
                        String imageUrl = "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80";
                        if (name.contains("IIM"))
                                imageUrl = "https://images.unsplash.com/photo-1523580494863-79636722d57c?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("XIME"))
                                imageUrl = "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("Alliance"))
                                imageUrl = "https://images.unsplash.com/photo-1541339907198-e08756ebafe3?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("Christ"))
                                imageUrl = "https://images.unsplash.com/photo-1523050335192-ce1dee71a04f?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("SIBM"))
                                imageUrl = "https://images.unsplash.com/photo-1523240795612-9a054b0db644?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("RV"))
                                imageUrl = "https://images.unsplash.com/photo-1581092160562-40aa08e78837?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("BMS"))
                                imageUrl = "https://images.unsplash.com/photo-1517245386807-bb43f82c33c4?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("PES"))
                                imageUrl = "https://images.unsplash.com/photo-1564981797816-1043664bf78d?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("Ramaiah"))
                                imageUrl = "https://images.unsplash.com/photo-1562774053-701939374585?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("Srishti"))
                                imageUrl = "https://images.unsplash.com/photo-1499750310107-5fef28a66643?w=800&h=400&fit=crop&q=80";
                        else if (name.contains("NIFT"))
                                imageUrl = "https://images.unsplash.com/photo-1558655146-d09347e92766?w=800&h=400&fit=crop&q=80";

                        inst.setImageUrl(imageUrl);
                        inst.setUser(user);

                        // College visibility defaults
                        inst.setShowFees(true);
                        inst.setShowPlacements(true);

                        // Mock placement stats
                        inst.setPlacementRate(85.0 + (Math.random() * 10));
                        inst.setHighestPackage(12.0 + (Math.random() * 40));
                        inst.setAveragePackage(5.0 + (Math.random() * 10));

                        institutionRepository.save(inst);
                        System.out.println("✓ Seeded: " + name + " with admin: " + email);

                        // Add 4 courses for College
                        if (name.contains("IIM") || name.contains("XIME") || name.contains("Alliance")
                                        || name.contains("Christ") || name.contains("SIBM")) {
                                createRequestedCourse(inst, name + " - MBA in Finance", "2 Years", 1500000.0,
                                                "Graduate with 50%", CourseCategory.MBA, DegreeLevel.PG,
                                                CourseMode.FULL_TIME, 60, "CAT/XAT/MAT");
                                createRequestedCourse(inst, name + " - MBA in Marketing", "2 Years", 1500000.0,
                                                "Graduate with 50%", CourseCategory.MBA, DegreeLevel.PG,
                                                CourseMode.FULL_TIME, 60, "CAT/XAT/MAT");
                                createRequestedCourse(inst, name + " - MBA in HR", "2 Years", 1400000.0,
                                                "Graduate with 50%", CourseCategory.MBA, DegreeLevel.PG,
                                                CourseMode.FULL_TIME, 60, "CAT/XAT/MAT");
                                createRequestedCourse(inst, name + " - MBA in Operations", "2 Years", 1400000.0,
                                                "Graduate with 50%", CourseCategory.MBA, DegreeLevel.PG,
                                                CourseMode.FULL_TIME, 60, "CAT/XAT/MAT");
                        } else if (name.contains("Engineering") || name.contains("University")
                                        || name.contains("Technology") || name.contains("BIT") || name.contains("BMS")
                                        || name.contains("RV") || name.contains("PES")) {
                                createRequestedCourse(inst, "B.Tech Computer Science", "4 Years", 400000.0,
                                                "12th Science", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                                CourseMode.FULL_TIME, 120, "KCET/COMEDK");
                                createRequestedCourse(inst, "B.Tech Electronics & Communication", "4 Years", 350000.0,
                                                "12th Science", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                                CourseMode.FULL_TIME, 120, "KCET/COMEDK");
                                createRequestedCourse(inst, "B.Tech Mechanical Engineering", "4 Years", 300000.0,
                                                "12th Science", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                                CourseMode.FULL_TIME, 60, "KCET/COMEDK");
                                createRequestedCourse(inst, "B.Tech Artificial Intelligence", "4 Years", 450000.0,
                                                "12th Science", CourseCategory.ENGINEERING, DegreeLevel.UG,
                                                CourseMode.FULL_TIME, 60, "KCET/COMEDK");
                        }
                }
        }

}
