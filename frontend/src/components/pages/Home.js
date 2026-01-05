import React, { useEffect, useState } from 'react';
import { Container, Row, Col, Card, Button, Form, InputGroup } from 'react-bootstrap';
import { FaSearch, FaGraduationCap, FaBook, FaComments, FaNewspaper } from 'react-icons/fa';
import { Link } from 'react-router-dom';
import './Home.css';

const Home = () => {
  const [searchQuery, setSearchQuery] = useState('');
  const [featuredColleges, setFeaturedColleges] = useState([
    {
      id: 1,
      name: 'NEW HORIZON COLLEGE OF ENGINEERING',
      location: 'Bangalore',
      rating: 4.5,
      description: 'A premier engineering college with state-of-the-art infrastructure and excellent placement records.',
      image: 'https://via.placeholder.com/300x200?text=NHCE'
    },
    {
      id: 2,
      name: 'KRUPANIDHI COLLEGE OF MANAGEMENT',
      location: 'Bangalore',
      rating: 4.2,
      description: 'One of the top management colleges in Bangalore with a focus on industry-relevant education.',
      image: 'https://via.placeholder.com/300x200?text=KCM'
    },
    {
      id: 3,
      name: 'CGC University',
      location: 'Mohali',
      rating: 4.0,
      description: 'A leading university offering diverse programs in engineering, management, and other disciplines.',
      image: 'https://via.placeholder.com/300x200?text=CGC'
    },
    {
      id: 4,
      name: 'SDMIMD',
      location: 'Mysore',
      rating: 4.3,
      description: 'A premier management institute known for its academic excellence and corporate interface.',
      image: 'https://via.placeholder.com/300x200?text=SDMIMD'
    }
  ]);

  const stats = [
    { count: '25,000+', label: 'Colleges' },
    { count: '1,50,000+', label: 'Courses' },
    { count: '1,00,000+', label: 'Reviews' },
    { count: '500+', label: 'Exams' }
  ];

  const categories = [
    { name: 'MBA', icon: <FaGraduationCap className="display-4 mb-3" />, link: '/colleges?category=mba' },
    { name: 'Engineering', icon: <FaBook className="display-4 mb-3" />, link: '/colleges?category=engineering' },
    { name: 'Medical', icon: <FaBook className="display-4 mb-3" />, link: '/colleges?category=medical' },
    { name: 'Design', icon: <FaBook className="display-4 mb-3" />, link: '/colleges?category=design' },
    { name: 'Study Abroad', icon: <FaBook className="display-4 mb-3" />, link: '/study-abroad' },
    { name: 'Q&A', icon: <FaComments className="display-4 mb-3" />, link: '/qna' },
    { name: 'Articles', icon: <FaNewspaper className="display-4 mb-3" />, link: '/articles' },
  ];

  return (
    <div className="home-page">
      {/* Hero Section */}
      <section className="hero-section py-5 text-white">
        <Container>
          <Row className="justify-content-center">
            <Col lg={10} className="text-center">
              <h1 className="display-4 fw-bold mb-4">Find Colleges, Courses & Exams that are Best for You</h1>
              
              <div className="search-box p-4 bg-white rounded shadow">
                <Form className="d-flex">
                  <InputGroup className="mb-3">
                    <Form.Control
                      placeholder="Search for colleges, courses, exams, Q&A, articles..."
                      value={searchQuery}
                      onChange={(e) => setSearchQuery(e.target.value)}
                      className="py-3"
                    />
                    <Button variant="primary" className="px-4">
                      <FaSearch className="me-2" /> Search
                    </Button>
                  </InputGroup>
                </Form>
                
                <div className="d-flex flex-wrap justify-content-center gap-2">
                  {['MBA', 'B.Tech', 'MBBS', 'BBA', 'B.Arch', 'Study Abroad'].map((tag) => (
                    <Button key={tag} variant="outline-secondary" size="sm" className="rounded-pill">
                      {tag}
                    </Button>
                  ))}
                </div>
              </div>
              
              <div className="stats-container mt-5">
                <Row className="g-4">
                  {stats.map((stat, index) => (
                    <Col key={index} xs={6} md={3}>
                      <div className="stat-item">
                        <h3 className="fw-bold">{stat.count}</h3>
                        <p className="mb-0">{stat.label}</p>
                      </div>
                    </Col>
                  ))}
                </Row>
              </div>
            </Col>
          </Row>
        </Container>
      </section>

      {/* Categories Section */}
      <section className="py-5 bg-light">
        <Container>
          <h2 className="text-center mb-5">Explore by Category</h2>
          <Row className="g-4">
            {categories.map((category, index) => (
              <Col key={index} xs={6} sm={4} md={3} lg={2} className="text-center">
                <Card className="h-100 category-card">
                  <Link to={category.link} className="text-decoration-none text-dark">
                    <Card.Body>
                      <div className="text-primary">{category.icon}</div>
                      <Card.Title>{category.name}</Card.Title>
                    </Card.Body>
                  </Link>
                </Card>
              </Col>
            ))}
          </Row>
        </Container>
      </section>

      {/* Featured Colleges */}
      <section className="py-5">
        <Container>
          <div className="d-flex justify-content-between align-items-center mb-4">
            <h2>Featured Colleges</h2>
            <Link to="/colleges" className="btn btn-outline-primary">View All</Link>
          </div>
          
          <Row className="g-4">
            {featuredColleges.map((college) => (
              <Col key={college.id} md={6} lg={3}>
                <Card className="h-100 shadow-sm">
                  <div className="position-relative">
                    <Card.Img variant="top" src={college.image} alt={college.name} />
                    <div className="position-absolute top-0 end-0 m-2">
                      <span className="badge bg-warning text-dark">
                        ⭐ {college.rating}
                      </span>
                    </div>
                  </div>
                  <Card.Body>
                    <Card.Title className="h6">{college.name}</Card.Title>
                    <Card.Text className="text-muted small">
                      <i className="bi bi-geo-alt"></i> {college.location}
                    </Card.Text>
                    <Card.Text className="small text-truncate">
                      {college.description}
                    </Card.Text>
                    <div className="d-flex justify-content-between align-items-center">
                      <Link to={`/colleges/${college.id}`} className="btn btn-sm btn-outline-primary">
                        Learn More
                      </Link>
                      <small className="text-muted">100+ Reviews</small>
                    </div>
                  </Card.Body>
                </Card>
              </Col>
            ))}
          </Row>
        </Container>
      </section>

      {/* Call to Action */}
      <section className="py-5 bg-primary text-white">
        <Container className="text-center">
          <h2 className="mb-4">Get Expert Guidance for Your Career</h2>
          <p className="lead mb-4">Talk to our career counselors to find the best college and course for you</p>
          <Button variant="light" size="lg" className="px-4">
            Get Free Counseling
          </Button>
        </Container>
      </section>
    </div>
  );
};

export default Home;
