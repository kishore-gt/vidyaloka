import React, { useState } from 'react';
import { Link, useNavigate } from 'react-router-dom';
import { Navbar, Nav, Form, FormControl, Button, Container, NavDropdown } from 'react-bootstrap';
import { FaSearch, FaUser, FaBook, FaGraduationCap, FaFlask, FaPalette, FaGlobe, FaComments, FaNewspaper } from 'react-icons/fa';

const CustomNavbar = () => {
  const [searchQuery, setSearchQuery] = useState('');
  const navigate = useNavigate();

  const handleSearch = (e) => {
    e.preventDefault();
    if (searchQuery.trim()) {
      navigate(`/search?q=${encodeURIComponent(searchQuery)}`);
    }
  };

  return (
    <Navbar bg="white" expand="lg" className="shadow-sm fixed-top">
      <Container>
        <Navbar.Brand as={Link} to="/" className="fw-bold text-primary">
          Vidyaloka
        </Navbar.Brand>
        
        <Navbar.Toggle aria-controls="basic-navbar-nav" />
        <Navbar.Collapse id="basic-navbar-nav">
          <Nav className="me-auto">
            <NavDropdown title="Colleges" id="colleges-dropdown">
              <NavDropdown.Item as={Link} to="/colleges?type=engineering">
                <FaFlask className="me-2" /> Engineering
              </NavDropdown.Item>
              <NavDropdown.Item as={Link} to="/colleges?type=management">
                <FaGraduationCap className="me-2" /> Management
              </NavDropdown.Item>
              <NavDropdown.Item as={Link} to="/colleges?type=medical">
                <FaUser className="me-2" /> Medical
              </NavDropdown.Item>
              <NavDropdown.Item as={Link} to="/colleges?type=design">
                <FaPalette className="me-2" /> Design
              </NavDropdown.Item>
              <NavDropdown.Divider />
              <NavDropdown.Item as={Link} to="/colleges">View All Colleges</NavDropdown.Item>
            </NavDropdown>
            
            <Nav.Link as={Link} to="/courses">
              <FaBook className="d-lg-none me-2" /> Courses
            </Nav.Link>
            <Nav.Link as={Link} to="/exams">
              <FaGraduationCap className="d-lg-none me-2" /> Exams
            </Nav.Link>
            <Nav.Link as={Link} to="/study-abroad">
              <FaGlobe className="d-lg-none me-2" /> Study Abroad
            </Nav.Link>
            <Nav.Link as={Link} to="/qna">
              <FaComments className="d-lg-none me-2" /> Q&A
            </Nav.Link>
            <Nav.Link as={Link} to="/articles">
              <FaNewspaper className="d-lg-none me-2" /> Articles
            </Nav.Link>
          </Nav>
          
          <Form className="d-flex me-3" onSubmit={handleSearch}>
            <div className="input-group">
              <FormControl
                type="search"
                placeholder="Search colleges, courses, exams..."
                className="form-control"
                aria-label="Search"
                value={searchQuery}
                onChange={(e) => setSearchQuery(e.target.value)}
              />
              <Button variant="outline-primary" type="submit">
                <FaSearch />
              </Button>
            </div>
          </Form>
          
          <div className="d-flex
          ">
            <Button variant="outline-primary" className="me-2" as={Link} to="/login">
              Login
            </Button>
            <Button variant="primary" as={Link} to="/register">
              Sign Up
            </Button>
          </div>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
};

export default CustomNavbar;
