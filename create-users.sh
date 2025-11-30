#!/bin/bash
# ============================================================================
# Create Test Users - Admin, HR, CTO, Employee
# ============================================================================
# Run this script after starting the backend on localhost:8080

BASE_URL="http://localhost:8080"

echo ""
echo "🚀 Creating test users for Indian Trade Mart Backend..."
echo ""

# Function to create user
create_user() {
    local endpoint=$1
    local name=$2
    local email=$3
    local phone=$4
    local password=$5
    local role=$6
    
    echo "Creating $role - $name ($email)..."
    
    response=$(curl -s -X POST "$BASE_URL$endpoint" \
        -H "Content-Type: application/json" \
        -d "{
            \"name\": \"$name\",
            \"email\": \"$email\",
            \"phone\": \"$phone\",
            \"password\": \"$password\"
        }")
    
    if [ $? -eq 0 ]; then
        echo "✅ $role created: $response"
        echo ""
    else
        echo "❌ Failed to create $role"
        echo ""
    fi
    
    sleep 1
}

# ============================================================================
# Create Users
# ============================================================================

# 1. Admin User
create_user "/auth/admin/register" \
    "Admin User" \
    "admin@indiantrademart.com" \
    "9999999901" \
    "Admin@123" \
    "ADMIN"

# 2. HR (Support) User
create_user "/auth/support/register" \
    "HR Manager" \
    "hr@indiantrademart.com" \
    "9999999902" \
    "HR@123" \
    "HR (SUPPORT)"

# 3. CTO User
create_user "/auth/cto/register" \
    "CTO Tech Lead" \
    "cto@indiantrademart.com" \
    "9999999903" \
    "CTO@123" \
    "CTO"

# 4. Employee (Data Entry User)
create_user "/auth/data-entry/register" \
    "Employee User" \
    "employee@indiantrademart.com" \
    "9999999904" \
    "Employee@123" \
    "EMPLOYEE (DATA_ENTRY)"

echo ""
echo "✅ All users created successfully!"
echo ""
echo "📋 User Credentials:"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo "1. Admin     : admin@indiantrademart.com     | Admin@123"
echo "2. HR        : hr@indiantrademart.com        | HR@123"
echo "3. CTO       : cto@indiantrademart.com       | CTO@123"
echo "4. Employee  : employee@indiantrademart.com  | Employee@123"
echo "━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━"
echo ""
