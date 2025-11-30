# ✅ Created Users Summary

## Successfully Created Users

All 4 users have been successfully created in the database!

---

## 🔑 User Credentials

### 1. **Admin User** 👨‍💼
- **Name:** Admin User
- **Email:** `admin@indiantrademart.com`
- **Password:** `Admin@123`
- **Phone:** 9999999901
- **Role:** ADMIN
- **Table:** `admins`
- **Status:** Active ✅

---

### 2. **HR Manager** 👥
- **Name:** HR Manager
- **Email:** `hr@indiantrademart.com`
- **Password:** `HR@123`
- **Phone:** 9999999902
- **Role:** SUPPORT
- **Table:** `users`
- **Status:** Active ✅

---

### 3. **CTO Tech Lead** 💻
- **Name:** CTO Tech Lead
- **Email:** `cto@indiantrademart.com`
- **Password:** `CTO@123`
- **Phone:** 9999999903
- **Role:** CTO
- **Table:** `users`
- **Status:** Active ✅

---

### 4. **Employee User** 👔
- **Name:** Employee User
- **Email:** `employee@indiantrademart.com`
- **Password:** `Employee@123`
- **Phone:** 9999999904
- **Role:** DATA_ENTRY (Employee Portal - Data Management)
- **Table:** `users`
- **Status:** Active ✅

---

## 🧪 Testing Login

### Login Endpoint
```
POST http://localhost:8080/auth/login
```

### Request Body (JSON)
```json
{
  "email": "admin@indiantrademart.com",
  "password": "Admin@123"
}
```

### Example using curl
```bash
# Admin Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@indiantrademart.com",
    "password": "Admin@123"
  }'

# HR Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "hr@indiantrademart.com",
    "password": "HR@123"
  }'

# CTO Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "cto@indiantrademart.com",
    "password": "CTO@123"
  }'

# Employee Login
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "employee@indiantrademart.com",
    "password": "Employee@123"
  }'
```

---

## 📊 Database Verification

### Check Users Table
```sql
SELECT id, name, email, role, is_verified, is_active 
FROM users 
WHERE email LIKE '%indiantrademart.com';
```

### Check Admins Table
```sql
SELECT id, name, email, role, is_active, verified 
FROM admins 
WHERE email LIKE '%indiantrademart.com';
```

---

## 🎯 Quick Reference Table

| #  | Role        | Email                          | Password     | Phone      | Table    |
|----|-------------|--------------------------------|--------------|------------|----------|
| 1  | Admin       | admin@indiantrademart.com      | Admin@123    | 9999999901 | admins   |
| 2  | HR/Support  | hr@indiantrademart.com         | HR@123       | 9999999902 | users    |
| 3  | CTO         | cto@indiantrademart.com        | CTO@123      | 9999999903 | users    |
| 4  | Data Entry  | employee@indiantrademart.com   | Employee@123 | 9999999904 | users    |

---

## ⚠️ Important Notes

1. **OTP Verification:** Users may need OTP verification before login (check email simulation settings)
2. **Email Simulation:** If `EMAIL_SIMULATION=true` in `.env`, check backend logs for OTP
3. **Admin Access:** Admin user has full system access
4. **Database Tables:** 
   - Admin users → `admins` table
   - Other users → `users` table

---

## 🔧 Troubleshooting

### Can't Login?
- Check if users are active: `is_active = 1`
- Check if OTP verification is required
- Check backend logs for authentication errors

### Need to Reset Password?
Use forgot password endpoint:
```bash
POST http://localhost:8080/auth/forgot-password
```

### Need to Delete Users?
```sql
-- Delete from admins table
DELETE FROM admins WHERE email = 'admin@indiantrademart.com';

-- Delete from users table
DELETE FROM users WHERE email IN (
  'hr@indiantrademart.com',
  'cto@indiantrademart.com',
  'employee@indiantrademart.com'
);
```

---

**Created on:** 2025-11-19  
**Backend URL:** http://localhost:8080  
**Database:** MySQL (indiantrademart)
