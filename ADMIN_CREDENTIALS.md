# Admin Account Credentials

This document contains all admin account login credentials for the Vidyaloka system.

---

## Admin Accounts

### 1. Main Admin Account
- **Username:** `admin`
- **Password:** `admin123`
- **Email:** `admin@vidyaloka.com`
- **Role:** ADMIN
- **Status:** Enabled
- **Description:** Primary admin account with full administrative privileges

### 2. Super Admin Account
- **Username:** `superadmin`
- **Password:** `admin123`
- **Email:** `superadmin@vidyaloka.com`
- **Role:** ADMIN
- **Status:** Enabled
- **Description:** Super admin account with read-only and delete privileges

### 3. Custom Super Admin Account
- **Username:** `kishore@eduu`
- **Password:** `123456`
- **Email:** `kishore@eduu`
- **Role:** ADMIN
- **Status:** Enabled
- **Description:** Custom super admin account

---

## Login Information

### Application URL
- **Local Development:** `http://localhost:8081/login`
- **Login Page:** `/login`

### After Login Redirects
- **Admin:** Redirects to `/admin/dashboard` or `/superadmin/dashboard` (for superadmin)
- **Institution:** Redirects to `/dashboard` or `/payment/{id}` if payment is pending
- **Student:** Redirects to `/dashboard`

---

## Account Details Summary

| Username | Password | Email | Role | Status |
|----------|----------|-------|------|--------|
| `admin` | `admin123` | `admin@vidyaloka.com` | ADMIN | Enabled |
| `superadmin` | `admin123` | `superadmin@vidyaloka.com` | ADMIN | Enabled |
| `kishore@eduu` | `123456` | `kishore@eduu` | ADMIN | Enabled |

---

## Admin Features

### Admin Dashboard Access
- Manage institutions
- Approve/reject institution registrations
- View and manage users
- Manage courses, exams, and scholarships
- View system statistics
- Manage content (articles, blogs, quizzes)

### Super Admin Features
- All admin features
- Read-only access to critical data
- Delete operations
- System configuration

---

## Password Security

- All passwords are encrypted using **BCryptPasswordEncoder** before storage
- Passwords are never stored in plain text
- Password verification is done using BCrypt matching

---

## Quick Login Reference

### Most Common Admin Account
```
Username: admin
Password: admin123
```

### Super Admin Account
```
Username: superadmin
Password: admin123
```

### Custom Admin Account
```
Username: kishore@eduu
Password: 123456
```

---

## Notes

1. **Account Creation:** Admin accounts are automatically created on application startup if they don't exist
2. **Password Reset:** The `admin` account password is reset to `admin123` on each application startup
3. **Account Status:** All admin accounts are enabled by default
4. **Role:** All accounts have ADMIN role with full system access

---

## Database Connection (For Reference)

- **Database:** MySQL
- **URL:** `jdbc:mysql://localhost:3306/vidyaloka`
- **Username:** `root`
- **Password:** `Kishore@123`

---

**Last Updated:** Based on ComprehensiveDataInitializer.java
**Application Port:** 8081

