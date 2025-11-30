# Create Test Users - Quick Start Guide

This guide explains how to create Admin, HR, CTO, and Employee users for local development.

## Prerequisites

1. **Backend must be running** on `http://localhost:8080`
2. **Database (MySQL)** must be connected and running

## Method 1: PowerShell Script (Windows) ⚡

```powershell
# Run the PowerShell script
.\create-users.ps1
```

## Method 2: Bash Script (Linux/Mac) 🐧

```bash
# Make the script executable
chmod +x create-users.sh

# Run the script
./create-users.sh
```

## Method 3: Manual API Calls (Using curl) 🔧

### 1. Create Admin User
```bash
curl -X POST http://localhost:8080/auth/admin/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Admin User",
    "email": "admin@indiantrademart.com",
    "phone": "9999999901",
    "password": "Admin@123"
  }'
```

### 2. Create HR (Support) User
```bash
curl -X POST http://localhost:8080/auth/support/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "HR Manager",
    "email": "hr@indiantrademart.com",
    "phone": "9999999902",
    "password": "HR@123"
  }'
```

### 3. Create CTO User
```bash
curl -X POST http://localhost:8080/auth/cto/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "CTO Tech Lead",
    "email": "cto@indiantrademart.com",
    "phone": "9999999903",
    "password": "CTO@123"
  }'
```

### 4. Create Employee (Regular User)
```bash
curl -X POST http://localhost:8080/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Employee User",
    "email": "employee@indiantrademart.com",
    "phone": "9999999904",
    "password": "Employee@123"
  }'
```

## Created User Credentials 🔐

| Role     | Email                          | Password     | Phone      |
|----------|--------------------------------|--------------|------------|
| Admin    | admin@indiantrademart.com      | Admin@123    | 9999999901 |
| HR       | hr@indiantrademart.com         | HR@123       | 9999999902 |
| CTO      | cto@indiantrademart.com        | CTO@123      | 9999999903 |
| Employee | employee@indiantrademart.com   | Employee@123 | 9999999904 |

## Verify Users Created ✅

### Using MySQL CLI
```sql
USE indiantrademart;
SELECT id, name, email, role, is_verified, is_active FROM users;
```

### Using API
```bash
# Get all users (requires admin token)
curl http://localhost:8080/api/users
```

## Login to Test 🧪

Use these credentials in your frontend or Postman to test login:

**Login Endpoint:** `POST http://localhost:8080/auth/login`

**Request Body:**
```json
{
  "email": "admin@indiantrademart.com",
  "password": "Admin@123"
}
```

## Troubleshooting 🔧

### Issue: "Email already exists"
- Users are already created, skip creation or use different emails

### Issue: "Connection refused"
- Backend is not running. Start backend first:
  ```bash
  mvn spring-boot:run
  ```

### Issue: "Database error"
- MySQL is not running or credentials are wrong
- Check `application.properties` for database config

## Clean Up (Delete Users) 🧹

To delete test users:
```sql
DELETE FROM users WHERE email IN (
  'admin@indiantrademart.com',
  'hr@indiantrademart.com',
  'cto@indiantrademart.com',
  'employee@indiantrademart.com'
);
```

---

**Need Help?** Check the main `README.md` or backend logs for more details.
