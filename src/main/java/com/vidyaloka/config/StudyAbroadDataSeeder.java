package com.vidyaloka.config;

import com.vidyaloka.model.Institution;
import com.vidyaloka.model.Institution.InstitutionType;
import com.vidyaloka.repository.InstitutionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StudyAbroadDataSeeder implements CommandLineRunner {

        private final InstitutionRepository institutionRepository;

        public StudyAbroadDataSeeder(InstitutionRepository institutionRepository) {
                this.institutionRepository = institutionRepository;
        }

        @Override
        public void run(String... args) throws Exception {
                if (institutionRepository.findByCountryIsNotNull().isEmpty()) {
                        seedStudyAbroadData();
                }
        }

        private void seedStudyAbroadData() {
                // USA Universities
                createInstitution("Harvard University", "Cambridge, MA, USA", "USA",
                                "Harvard University is a private Ivy League research university in Cambridge, Massachusetts.",
                                1636, "https://www.harvard.edu", 4.9, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1544144433-d50aff500b91?w=800&h=400&fit=crop&q=80");

                createInstitution("Stanford University", "Stanford, CA, USA", "USA",
                                "Stanford University is a private research university in Stanford, California.",
                                1885, "https://www.stanford.edu", 4.8, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1581093450021-4a7360e9a6b5?w=800&h=400&fit=crop&q=80");

                createInstitution("Massachusetts Institute of Technology (MIT)", "Cambridge, MA, USA", "USA",
                                "MIT is a private land-grant research university in Cambridge, Massachusetts.",
                                1861, "https://www.mit.edu", 4.9, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1517694712202-14dd9538aa97?w=800&h=400&fit=crop&q=80");

                // UK Universities
                createInstitution("University of Oxford", "Oxford, UK", "UK",
                                "The University of Oxford is a collegiate research university in Oxford, England.",
                                1096, "https://www.ox.ac.uk", 4.9, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1510070112810-d4e9a46d9e91?w=800&h=400&fit=crop&q=80");

                createInstitution("University of Cambridge", "Cambridge, UK", "UK",
                                "The University of Cambridge is a collegiate research university in Cambridge, United Kingdom.",
                                1209, "https://www.cam.ac.uk", 4.8, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1523050335192-ce1dee71a04f?w=800&h=400&fit=crop&q=80");

                // Canada Universities
                createInstitution("University of Toronto", "Toronto, Canada", "Canada",
                                "The University of Toronto is a public research university in Toronto, Ontario, Canada.",
                                1827, "https://www.utoronto.ca", 4.7, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1519452575417-564c1401ecc0?w=800&h=400&fit=crop&q=80");

                createInstitution("McGill University", "Montreal, Canada", "Canada",
                                "McGill University is a public research university in Montreal, Quebec, Canada.",
                                1821, "https://www.mcgill.ca", 4.6, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1503676260728-1c00da094a0b?w=800&h=400&fit=crop&q=80");

                // Australia Universities
                createInstitution("University of Melbourne", "Melbourne, Australia", "Australia",
                                "The University of Melbourne is a public research university located in Melbourne, Australia.",
                                1853, "https://www.unimelb.edu.au", 4.6, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1523580494863-79636722d57c?w=800&h=400&fit=crop&q=80");

                // Germany Universities
                createInstitution("Technical University of Munich", "Munich, Germany", "Germany",
                                "TUM is a public research university in Munich, Germany.",
                                1868, "https://www.tum.de", 4.7, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1541339907198-e08756ebafe3?w=800&h=400&fit=crop&q=80");

                // France Universities
                createInstitution("Sorbonne University", "Paris, France", "France",
                                "Sorbonne University is a public research university in Paris, France.",
                                1257, "https://www.sorbonne-universite.fr", 4.7, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1551631580-5a3d46387084?w=800&h=400&fit=crop&q=80");

                createInstitution("École Polytechnique", "Palaiseau, France", "France",
                                "École Polytechnique is a prestigious public institution of higher education and research in France.",
                                1794, "https://www.polytechnique.edu", 4.8, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1592280771884-4278b98f2d57?w=800&h=400&fit=crop&q=80");

                // Singapore Universities
                createInstitution("National University of Singapore (NUS)", "Singapore", "Singapore",
                                "NUS is a national research university in Singapore.",
                                1905, "https://www.nus.edu.sg", 4.9, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1594968130836-817a3a30dbf8?w=800&h=400&fit=crop&q=80");

                createInstitution("Nanyang Technological University (NTU)", "Singapore", "Singapore",
                                "NTU is a national research university in Singapore.",
                                1981, "https://www.ntu.edu.sg", 4.8, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1563204787-846c483cb62b?w=800&h=400&fit=crop&q=80");

                // New Zealand Universities
                createInstitution("University of Auckland", "Auckland, New Zealand", "New Zealand",
                                "The University of Auckland is the largest university in New Zealand.",
                                1883, "https://www.auckland.ac.nz", 4.6, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1589133462828-095ef861c028?w=800&h=400&fit=crop&q=80");

                // Ireland Universities
                createInstitution("Trinity College Dublin", "Dublin, Ireland", "Ireland",
                                "Trinity College Dublin is Ireland's oldest university.",
                                1592, "https://www.tcd.ie", 4.7, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1582649062391-7db552309825?w=800&h=400&fit=crop&q=80");

                // Netherlands Universities
                createInstitution("University of Amsterdam", "Amsterdam, Netherlands", "Netherlands",
                                "The University of Amsterdam is a public research university located in Amsterdam, Netherlands.",
                                1632, "https://www.uva.nl", 4.7, InstitutionType.UNIVERSITY,
                                "https://images.unsplash.com/photo-1549646467-3c26913c7a6e?w=800&h=400&fit=crop&q=80");
        }

        private void createInstitution(String name, String location, String country, String desc,
                        Integer year, String website, Double rating, InstitutionType type, String imageUrl) {
                Institution inst = new Institution();
                inst.setName(name);
                inst.setLocation(location);
                inst.setCountry(country);
                inst.setDescription(desc);
                inst.setEstablishedYear(year);
                inst.setWebsite(website);
                inst.setRating(rating);
                inst.setType(type);
                inst.setImageUrl(imageUrl);
                inst.setIsVerified(true);
                inst.setIsFeatured(true);
                inst.setTotalStudents(20000); // Dummy data
                inst.setFacultyCount(1500); // Dummy data

                institutionRepository.save(inst);
                System.out.println("✓ Seeded Study Abroad Inst: " + name);
        }
}
