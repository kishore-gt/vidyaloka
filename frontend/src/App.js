import React from 'react';
import { BrowserRouter as Router, Routes, Route, Navigate } from 'react-router-dom';
import { ToastContainer } from 'react-toastify';
import 'bootstrap/dist/css/bootstrap.min.css';
import 'react-toastify/dist/ReactToastify.css';
import './App.scss';

// Layout Components
import MainLayout from './components/layout/MainLayout';
import AuthLayout from './components/layout/AuthLayout';

// Pages
import Home from './pages/Home';
import NurseryList from './pages/nursery/List';
import NurseryDetail from './pages/nursery/Detail';
import CompareNurseries from './pages/nursery/Compare';
import AdmissionProcess from './pages/AdmissionProcess';
import Curriculum from './pages/Curriculum';
import Blog from './pages/Blog';
import BlogDetail from './pages/BlogDetail';
import AboutUs from './pages/AboutUs';
import ContactUs from './pages/ContactUs';
import FAQ from './pages/FAQ';
import PrivacyPolicy from './pages/PrivacyPolicy';
import TermsConditions from './pages/TermsConditions';

// Auth Pages
import Login from './pages/auth/Login';
import Register from './pages/auth/Register';
import ForgotPassword from './pages/auth/ForgotPassword';
import ResetPassword from './pages/auth/ResetPassword';

// User Dashboard
import UserDashboard from './pages/user/Dashboard';
import UserProfile from './pages/user/Profile';
import SavedNurseries from './pages/user/SavedNurseries';
import Applications from './pages/user/Applications';
import Reviews from './pages/user/Reviews';

// Admin
import AdminDashboard from './pages/admin/Dashboard';
import ManageNurseries from './pages/admin/nurseries/List';
import AddNursery from './pages/admin/nurseries/Add';
import EditNursery from './pages/admin/nurseries/Edit';
import ManageBlogs from './pages/admin/blogs/List';
import AddBlog from './pages/admin/blogs/Add';
import EditBlog from './pages/admin/blogs/Edit';

// Context
import { AuthProvider } from './context/AuthContext';
import PrivateRoute from './components/routing/PrivateRoute';
import AdminRoute from './components/routing/AdminRoute';

function App() {
  return (
    <AuthProvider>
      <Router>
        <div className="app">
          <Routes>
            {/* Public Routes */}
            <Route path="/" element={<MainLayout />}>
              <Route index element={<Home />} />
              <Route path="nurseries" element={<NurseryList />} />
              <Route path="nursery/:slug" element={<NurseryDetail />} />
              <Route path="compare" element={<CompareNurseries />} />
              <Route path="admission-process" element={<AdmissionProcess />} />
              <Route path="curriculum" element={<Curriculum />} />
              <Route path="blog" element={<Blog />} />
              <Route path="blog/:slug" element={<BlogDetail />} />
              <Route path="about-us" element={<AboutUs />} />
              <Route path="contact-us" element={<ContactUs />} />
              <Route path="faq" element={<FAQ />} />
              <Route path="privacy-policy" element={<PrivacyPolicy />} />
              <Route path="terms-conditions" element={<TermsConditions />} />
              
              {/* Auth Routes */}
              <Route path="auth" element={<AuthLayout />}>
                <Route index element={<Navigate to="login" replace />} />
                <Route path="login" element={<Login />} />
                <Route path="register" element={<Register />} />
                <Route path="forgot-password" element={<ForgotPassword />} />
                <Route path="reset-password/:token" element={<ResetPassword />} />
              </Route>

              {/* User Dashboard Routes */}
              <Route path="user" element={<PrivateRoute />}>
                <Route index element={<UserDashboard />} />
                <Route path="profile" element={<UserProfile />} />
                <Route path="saved-nurseries" element={<SavedNurseries />} />
                <Route path="applications" element={<Applications />} />
                <Route path="reviews" element={<Reviews />} />
              </Route>

              {/* Admin Routes */}
              <Route path="admin" element={<AdminRoute />}>
                <Route index element={<AdminDashboard />} />
                <Route path="nurseries">
                  <Route index element={<ManageNurseries />} />
                  <Route path="add" element={<AddNursery />} />
                  <Route path="edit/:id" element={<EditNursery />} />
                </Route>
                <Route path="blogs">
                  <Route index element={<ManageBlogs />} />
                  <Route path="add" element={<AddBlog />} />
                  <Route path="edit/:id" element={<EditBlog />} />
                </Route>
              </Route>

              {/* 404 Route */}
              <Route path="*" element={<Navigate to="/" replace />} />
            </Route>
          </Routes>
          <ToastContainer position="top-right" autoClose={5000} hideProgressBar={false} newestOnTop closeOnClick rtl={false} pauseOnFocusLoss draggable pauseOnHover />
        </div>
      </Router>
    </AuthProvider>
  );
}

export default App;
