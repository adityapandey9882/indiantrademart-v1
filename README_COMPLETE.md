# 🚀 Indian Trade Mart Backend - Complete Documentation

**Enterprise REST API for B2B E-Commerce Marketplace**

A comprehensive Spring Boot-based backend system powering the Indian Trade Mart B2B marketplace platform with advanced features like multi-role authentication, vendor management, payments, analytics, and more.

---

## 📚 Table of Contents

- [Project Overview](#-project-overview)
- [Technology Stack](#-tech-stack)
- [Project Structure](#-project-structure)
- [Prerequisites](#-prerequisites)
- [Setup & Installation](#-setup--installation)
- [Configuration](#-configuration)
- [Running the Application](#-running-the-application)
- [API Endpoints](#-api-endpoints)
- [Authentication](#-authentication)
- [Database](#-database)
- [Deployment](#-deployment)
- [Troubleshooting](#-troubleshooting)

---

## 📋 Project Overview

Indian Trade Mart Backend is a fully-featured B2B marketplace API built with Spring Boot 3.x and modern Java technologies. It provides complete business logic for an e-commerce platform with multiple user roles, payment processing, analytics, and vendor management.

**API Base URL:** `https://indiantrademart-backend.onrender.com`

### 🎯 Key Features

✅ **Multi-Role Authentication** - Buyer, Vendor, Admin, Support, CTO, Data Entry, Finance  
✅ **Complete E-Commerce System** - Products, Cart, Orders, Payments  
✅ **Vendor Management** - Registration, Verification, Analytics, Commission Tracking  
✅ **Payment Gateway Integration** - Razorpay Payment Processing  
✅ **Advanced Analytics** - User, Product, Order, Revenue Analytics  
✅ **Category Management** - Hierarchical Structure (Main → Sub → Micro)  
✅ **Admin Dashboard** - Complete System Management  
✅ **File Upload & Storage** - Product Images, Documents  
✅ **Email Notifications** - Order Updates, Alerts  
✅ **Real-time Features** - WebSocket Support  
✅ **Search & Filtering** - Advanced Product Search  
✅ **Review & Rating System** - Customer Feedback  

---

## 🛠️ Tech Stack

### Backend Framework
- **Spring Boot 3.5.3** - Java Framework for REST APIs
- **Spring Data JPA** - ORM for Database Operations
- **Spring Security** - Authentication & Authorization
- **Spring Web** - REST Controller Support
- **Spring Mail** - Email Service Integration
- **Spring Boot Actuator** - Monitoring & Health Checks
- **Spring WebFlux** - Async HTTP Client for External APIs

### Database & ORM
- **PostgreSQL** - Primary Production Database
- **MySQL** - Alternative Database Support
- **H2 Database** - In-Memory Database for Testing
- **Flyway** - Database Schema Migrations
- **HikariCP** - Connection Pooling

### Security & Authentication
- **JWT (JJWT)** - Token-Based Authentication
- **BCrypt** - Password Hashing
- **Spring Security OAuth2** - OAuth Support
- **CORS** - Cross-Origin Resource Sharing

### Caching & Performance
- **Caffeine Cache** - High-Performance In-Memory Caching
- **Redis (Optional)** - Distributed Caching
- **Spring Boot Cache** - Cache Abstraction

### Integration & External Services
- **Razorpay** - Payment Gateway Integration
- **Gmail/SendGrid** - Email Service
- **Apache HttpClient 5** - HTTP Requests
- **Jackson** - JSON Processing

### Development & Utilities
- **Lombok** - Reduce Boilerplate Code
- **OpenAPI/Springdoc** - API Documentation (Swagger)
- **SLF4J** - Logging Framework
- **Commons FileUpload** - File Upload Handling

### Testing
- **JUnit 5** - Unit Testing
- **Mockito** - Mocking Framework
- **Spring Boot Test** - Integration Testing
- **Spring Security Test** - Security Testing

### Build & Deployment
- **Maven 3.8+** - Build Tool
- **Docker** - Containerization
- **Render/Heroku** - Cloud Deployment

---

## 📁 Project Structure

```
indiantrademartmain-backend-main/
│
├── src/main/java/com/itech/itech_backend/
│   ├── config/                              # Configuration Classes
│   │   ├── OpenAPIConfig.java              # Swagger/OpenAPI Configuration
│   │   ├── SecurityConfig.java             # Spring Security Configuration
│   │   ├── WebConfig.java                  # Web Configuration
│   │   ├── WebSocketConfig.java            # WebSocket Configuration
│   │   ├── RedisConfig.java                # Redis Cache Configuration
│   │   └── CorsConfig.java                 # CORS Configuration
│   │
│   ├── controller/                          # Root Level Controllers
│   │   ├── ApiWelcomeController.java       # API Welcome & Info Endpoints
│   │   ├── MigrationController.java        # Database Migration Endpoints
│   │   └── SubdomainController.java        # Subdomain Handling
│   │
│   ├── exception/                           # Exception Handling
│   │   ├── GlobalExceptionHandler.java     # Global Exception Handler
│   │   ├── CustomException.java            # Custom Exception Classes
│   │   └── ErrorResponse.java              # Error Response DTO
│   │
│   ├── filter/                              # HTTP Filters
│   │   ├── JwtAuthenticationFilter.java    # JWT Token Validation Filter
│   │   ├── CorsFilter.java                 # CORS Filter
│   │   └── RequestLoggingFilter.java       # Request Logging Filter
│   │
│   ├── interceptor/                         # Request Interceptors
│   │   ├── AuthInterceptor.java            # Authentication Interceptor
│   │   └── LoggingInterceptor.java         # Logging Interceptor
│   │
│   ├── middleware/                          # Middleware Classes
│   │   └── RateLimitingMiddleware.java     # Rate Limiting
│   │
│   ├── security/                            # Security Related Classes
│   │   ├── JwtTokenProvider.java           # JWT Token Generation & Validation
│   │   ├── CustomUserDetailsService.java   # User Details Service
│   │   ├── SecurityUtil.java               # Security Utilities
│   │   └── PasswordEncoder.java            # Password Encoding
│   │
│   ├── util/                                # Utility Classes
│   │   ├── EmailUtil.java                  # Email Sending Utility
│   │   ├── FileUploadUtil.java             # File Upload Handling
│   │   ├── DateUtil.java                   # Date/Time Utilities
│   │   ├── ValidationUtil.java             # Input Validation
│   │   ├── OtpUtil.java                    # OTP Generation & Validation
│   │   └── ResponseUtil.java               # Response Building Utility
│   │
│   ├── enums/                               # Enum Classes
│   │   ├── UserRole.java                   # User Role Enum
│   │   ├── UserType.java                   # User Type Enum
│   │   ├── OrderStatus.java                # Order Status Enum
│   │   ├── PaymentStatus.java              # Payment Status Enum
│   │   └── ProductStatus.java              # Product Status Enum
│   │
│   ├── service/                             # Base Services (Legacy)
│   │   └── BaseService.java                # Base Service Class
│   │
│   ├── services/                            # Common Services
│   │   ├── OtpService.java                 # OTP Management Service
│   │   ├── EmailService.java               # Email Service
│   │   ├── FileStorageService.java         # File Storage Service
│   │   └── CacheService.java               # Cache Management Service
│   │
│   └── modules/                             # Feature Modules (Main Business Logic)
│       │
│       ├── admin/                          # ✅ Admin Management Module
│       │   ├── controller/
│       │   │   ├── AdminController.java
│       │   │   ├── AdminDashboardController.java
│       │   │   ├── AdminAnalyticsController.java
│       │   │   └── SiteConfigurationController.java
│       │   ├── service/
│       │   │   └── AdminService.java
│       │   ├── dto/
│       │   │   ├── AdminDashboardDTO.java
│       │   │   └── AdminResponseDTO.java
│       │   ├── model/
│       │   │   └── AdminEntity.java
│       │   └── repository/
│       │       └── AdminRepository.java
│       │
│       ├── analytics/                      # 📊 Analytics & Reporting Module
│       │   ├── controller/
│       │   │   ├── AnalyticsController.java
│       │   │   ├── AnalyticsDashboardController.java
│       │   │   └── AdminAnalyticsController.java
│       │   ├── service/
│       │   │   └── AnalyticsService.java
│       │   ├── model/
│       │   │   └── AnalyticsData.java
│       │   └── repository/
│       │       └── AnalyticsRepository.java
│       │
│       ├── buyer/                          # 👥 Buyer Management Module
│       │   ├── controller/
│       │   │   ├── BuyerController.java
│       │   │   ├── BuyerCategoryController.java
│       │   │   ├── BuyerLeadController.java
│       │   │   └── CartController.java
│       │   ├── service/
│       │   │   ├── BuyerService.java
│       │   │   └── CartService.java
│       │   ├── model/
│       │   │   ├── BuyerProfile.java
│       │   │   ├── CartItem.java
│       │   │   └── Cart.java
│       │   └── repository/
│       │       ├── BuyerRepository.java
│       │       └── CartRepository.java
│       │
│       ├── category/                       # 📂 Category Management Module
│       │   ├── controller/
│       │   │   ├── CategoryController.java
│       │   │   ├── PublicCategoryController.java
│       │   │   └── BuyerCategoryController.java
│       │   ├── service/
│       │   │   └── CategoryService.java
│       │   ├── model/
│       │   │   ├── Category.java
│       │   │   └── SubCategory.java
│       │   └── repository/
│       │       └── CategoryRepository.java
│       │
│       ├── chat/                           # 💬 Chat & Communication Module
│       │   ├── controller/
│       │   │   ├── ChatController.java
│       │   │   ├── ChatbotController.java
│       │   │   └── ChatbotAdminController.java
│       │   ├── service/
│       │   │   └── ChatService.java
│       │   ├── model/
│       │   │   ├── Message.java
│       │   │   └── Conversation.java
│       │   └── repository/
│       │       └── ChatRepository.java
│       │
│       ├── city/                           # 🏙️ Location Module (Cities)
│       │   ├── controller/
│       │   │   ├── CityController.java
│       │   │   └── StateController.java
│       │   ├── service/
│       │   │   └── LocationService.java
│       │   ├── model/
│       │   │   ├── City.java
│       │   │   └── State.java
│       │   └── repository/
│       │       └── CityRepository.java
│       │
│       ├── company/                        # 🏢 Company Management Module
│       │   ├── controller/
│       │   │   └── CompanyController.java
│       │   ├── service/
│       │   │   └── CompanyService.java
│       │   ├── model/
│       │   │   └── Company.java
│       │   └── repository/
│       │       └── CompanyRepository.java
│       │
│       ├── core/                           # 🔐 Core/Auth Module
│       │   ├── controller/
│       │   │   ├── AuthController.java
│       │   │   ├── ApiAuthController.java
│       │   │   └── RootController.java
│       │   ├── service/
│       │   │   ├── AuthService.java
│       │   │   └── UnifiedAuthService.java
│       │   ├── model/
│       │   │   ├── User.java
│       │   │   └── OtpRequest.java
│       │   └── repository/
│       │       ├── UserRepository.java
│       │       └── OtpRepository.java
│       │
│       ├── dataentry/                      # 📝 Data Entry Module
│       │   ├── controller/
│       │   │   ├── DataEntryController.java
│       │   │   └── ExcelImportController.java
│       │   ├── service/
│       │   │   └── DataEntryService.java
│       │   └── model/
│       │       └── DataEntry.java
│       │
│       ├── directory/                      # 📋 Business Directory Module
│       │   ├── controller/
│       │   │   └── DirectoryController.java
│       │   ├── service/
│       │   │   └── DirectoryService.java
│       │   └── model/
│       │       └── DirectoryListing.java
│       │
│       ├── document/                       # 📄 Document Management Module
│       │   ├── controller/
│       │   │   ├── KycDocumentController.java
│       │   │   └── PanVerificationController.java
│       │   ├── service/
│       │   │   └── DocumentService.java
│       │   └── model/
│       │       ├── KycDocument.java
│       │       └── PanDocument.java
│       │
│       ├── employee/                       # 👨‍💼 Employee Module
│       │   ├── controller/
│       │   │   └── EmployeeProfileController.java
│       │   ├── service/
│       │   │   └── EmployeeService.java
│       │   ├── model/
│       │   │   └── Employee.java
│       │   └── repository/
│       │       └── EmployeeRepository.java
│       │
│       ├── imports/                        # 📥 Import/Export Module
│       │   ├── controller/
│       │   │   ├── ImportController.java
│       │   │   └── ExcelImportController.java
│       │   ├── service/
│       │   │   └── ImportService.java
│       │   └── model/
│       │       └── ImportJob.java
│       │
│       ├── notification/                   # 🔔 Notification Module
│       │   ├── controller/
│       │   │   └── NotificationController.java
│       │   ├── service/
│       │   │   └── NotificationService.java
│       │   ├── model/
│       │   │   └── Notification.java
│       │   └── repository/
│       │       └── NotificationRepository.java
│       │
│       ├── order/                          # 📦 Order Management Module
│       │   ├── controller/
│       │   │   ├── OrderController.java
│       │   │   ├── CheckoutController.java
│       │   │   └── InquiryController.java
│       │   ├── service/
│       │   │   ├── OrderService.java
│       │   │   └── CheckoutService.java
│       │   ├── model/
│       │   │   ├── Order.java
│       │   │   ├── OrderItem.java
│       │   │   └── OrderHistory.java
│       │   └── repository/
│       │       ├── OrderRepository.java
│       │       └── OrderItemRepository.java
│       │
│       ├── payment/                        # 💳 Payment Processing Module
│       │   ├── controller/
│       │   │   ├── PaymentController.java
│       │   │   ├── SubscriptionController.java
│       │   │   └── RazorpayWebhookController.java
│       │   ├── service/
│       │   │   ├── PaymentService.java
│       │   │   └── RazorpayService.java
│       │   ├── model/
│       │   │   ├── Payment.java
│       │   │   ├── SubscriptionPlan.java
│       │   │   └── Invoice.java
│       │   └── repository/
│       │       ├── PaymentRepository.java
│       │       └── SubscriptionRepository.java
│       │
│       ├── performance/                    # ⚡ Performance Metrics Module
│       │   ├── controller/ 
│       │   │   └── PerformanceController.java
│       │   ├── service/
│       │   │   └── PerformanceService.java
│       │   └── model/
│       │       └── PerformanceMetric.java
│       │
│       ├── pricing/                        # 💰 Pricing Module
│       │   ├── controller/
│       │   │   └── PricingController.java
│       │   ├── service/
│       │   │   └── PricingService.java
│       │   └── model/
│       │       └── PricingRule.java
│       │
│       ├── product/                        # 🛍️ Product Management Module
│       │   ├── controller/
│       │   │   ├── ProductController.java
│       │   │   ├── ProductSearchController.java
│       │   │   ├── ProductVideoController.java
│       │   │   ├── ReviewController.java
│       │   │   └── WishlistController.java
│       │   ├── service/
│       │   │   ├── ProductService.java
│       │   │   ├── ProductSearchService.java
│       │   │   └── ReviewService.java
│       │   ├── model/
│       │   │   ├── Product.java
│       │   │   ├── ProductImage.java
│       │   │   ├── Review.java
│       │   │   ├── Rating.java
│       │   │   └── Wishlist.java
│       │   └── repository/
│       │       ├── ProductRepository.java
│       │       ├── ReviewRepository.java
│       │       └── WishlistRepository.java
│       │
│       ├── rfq/                            # 📋 RFQ (Request For Quote) Module
│       │   ├── controller/
│       │   │   ├── QuoteController.java
│       │   │   └── InquiryController.java
│       │   ├── service/
│       │   │   └── QuoteService.java
│       │   ├── model/
│       │   │   ├── Quote.java
│       │   │   └── Inquiry.java
│       │   └── repository/
│       │       ├── QuoteRepository.java
│       │       └── InquiryRepository.java
│       │
│       ├── security/                       # 🔒 Additional Security Module
│       │   ├── controller/
│       │   │   └── SecurityController.java
│       │   ├── service/
│       │   │   └── SecurityService.java
│       │   └── model/
│       │       └── SecurityAudit.java
│       │
│       ├── shared/                         # 🔄 Shared DTOs & Models
│       │   ├── dto/
│       │   │   ├── JwtResponse.java
│       │   │   ├── LoginRequestDto.java
│       │   │   ├── RegisterRequestDto.java
│       │   │   ├── UserProfileDTO.java
│       │   │   ├── PaginationDTO.java
│       │   │   ├── ErrorResponseDTO.java
│       │   │   ├── SuccessResponseDTO.java
│       │   │   └── ApiResponse.java
│       │   ├── model/
│       │   │   ├── BaseEntity.java
│       │   │   └── BaseAudit.java
│       │   └── repository/
│       │       └── BaseRepository.java
│       │
│       ├── support/                        # 🆘 Support & Ticket Module
│       │   ├── controller/
│       │   │   ├── SupportTicketController.java
│       │   │   ├── ContactMessageController.java
│       │   │   └── ChatController.java
│       │   ├── service/
│       │   │   └── SupportService.java
│       │   ├── model/
│       │   │   ├── SupportTicket.java
│       │   │   ├── TicketMessage.java
│       │   │   └── ContactMessage.java
│       │   └── repository/
│       │       └── SupportTicketRepository.java
│       │
│       ├── vendor/                         # 🏪 Vendor Management Module
│       │   ├── controller/
│       │   │   ├── VendorController.java
│       │   │   ├── VendorDashboardController.java
│       │   │   ├── VendorAnalyticsController.java
│       │   │   ├── VendorProfileController.java
│       │   │   ├── VendorPackageController.java
│       │   │   └── VendorsController.java
│       │   ├── service/
│       │   │   ├── VendorService.java
│       │   │   ├── VendorAnalyticsService.java
│       │   │   └── CommissionService.java
│       │   ├── model/
│       │   │   ├── Vendor.java
│       │   │   ├── VendorProfile.java
│       │   │   ├── VendorCommission.java
│       │   │   ├── VendorPackage.java
│       │   │   └── VendorSales.java
│       │   └── repository/
│       │       ├── VendorRepository.java
│       │       └── CommissionRepository.java
│       │
│       └── workflow/                       # 🔄 Workflow & Approval Module
│           ├── controller/
│           │   └── WorkflowController.java
│           ├── service/
│           │   └── WorkflowService.java
│           ├── model/
│           │   └── WorkflowState.java
│           └── repository/
│               └── WorkflowRepository.java
│
├── src/main/resources/
│   ├── application.properties               # Default Configuration
│   ├── application-local.properties         # Local Development Config
│   ├── application-prod.properties          # Production Config
│   ├── application-render.properties        # Render.com Specific Config
│   ├── application-docker.properties        # Docker Config
│   ├── db/migration/                        # Flyway Database Migrations
│   │   ├── V1__initial_schema.sql
│   │   ├── V2__add_user_tables.sql
│   │   ├── V3__add_product_tables.sql
│   │   └── ... (more migrations)
│   ├── log4j2.xml                          # Logging Configuration
│   ├── schema.sql                          # Database Schema
│   └── data.sql                            # Initial Data
│
├── src/test/java/                          # Unit & Integration Tests
│   └── com/itech/itech_backend/
│       └── (Test classes matching source structure)
│
├── docker/
│   ├── Dockerfile                          # Docker Image Configuration
│   └── docker-compose.yml                  # Docker Compose Setup
│
├── config/
│   ├── prometheus.yml                      # Prometheus Monitoring Config
│   └── grafana/
│       └── dashboards/
│           └── main.json                   # Grafana Dashboard
│
├── .env.example                            # Environment Variables Template
├── .gitignore                              # Git Ignore Configuration
├── pom.xml                                 # Maven Dependencies
├── Dockerfile                              # Production Docker Image
├── docker-compose.yml                      # Docker Compose
├── Makefile                                # Build Commands
├── render.yaml                             # Render Deployment Config
└── README.md                               # Project README

```

---

## 🔐 Authentication Endpoints

### User Registration & Registration Variants

```
POST    /auth/register                      Register regular buyer user
POST    /auth/register1                     Alternative register endpoint
POST    /auth/vendor/register               Register new vendor/seller
POST    /auth/admin/register                Register new admin user
POST    /auth/support/register              Register support staff
POST    /auth/cto/register                  Register CTO (Chief Technical Officer)
POST    /auth/data-entry/register           Register data entry staff (with OTP)
POST    /auth/data-entry/register-direct    Register data entry staff (direct, no OTP)
POST    /auth/finance/register              Register finance staff
```

**Request Body Example:**
```json
{
  "name": "User Name",
  "email": "user@example.com",
  "phone": "+919876543210",
  "password": "password123"
}
```

### Login Endpoints

```
POST    /auth/login                         Generic login (backward compatible)
POST    /auth/login-otp                     Login with OTP verification
POST    /auth/buyer/login                   Buyer-specific login with role validation
POST    /auth/vendor/login                  Vendor-specific login
POST    /auth/seller/login                  Seller-specific login
POST    /auth/admin/login                   Admin-specific login
POST    /auth/support/login                 Support staff login
POST    /auth/cto/login                     CTO login
POST    /auth/data-entry/login              Data entry staff login
POST    /auth/finance/login                 Finance staff login
```

**Request Body:**
```json
{
  "emailOrPhone": "user@example.com",
  "password": "password123"
}
```

### OTP & Verification

```
POST    /auth/verify                        Verify OTP and get JWT token
POST    /auth/verify-otp                    Alternative OTP verification endpoint
POST    /auth/forgot-password               Request password reset OTP
POST    /auth/verify-forgot-password-otp    Verify reset OTP and reset password
POST    /auth/set-password                  Set password directly
POST    /auth/check-email-role              Check email and get user role
```

### Password Management

```
POST    /auth/change-password               Change current password
```

**Request Body:**
```json
{
  "currentPassword": "old_password",
  "newPassword": "new_password"
}
```

### Profile Management

```
GET     /auth/profile                       Get current logged-in user profile
PUT     /auth/profile                       Update user profile
POST    /auth/logout                        Logout current user
```

**Update Profile Request:**
```json
{
  "name": "Updated Name",
  "phone": "+919876543210",
  "address": "New Address"
}
```

---

## 👥 User Management Endpoints

```
GET     /api/users                          Get all users (paginated)
GET     /api/users/{id}                     Get user by ID
PUT     /api/users/{id}                     Update user details
DELETE  /api/users/{id}                     Delete user account
GET     /api/users/search                   Search users by name/email
POST    /api/users/verify-email             Verify user email
GET     /api/users/{id}/addresses           Get user addresses
POST    /api/users/{id}/addresses           Add new user address
PUT     /api/users/{id}/addresses/{addrId}  Update user address
DELETE  /api/users/{id}/addresses/{addrId}  Delete user address
```

---

## 🛍️ Product Management Endpoints

### Product CRUD Operations

```
GET     /api/products                       Get all products (paginated, with search)
GET     /api/products/{id}                  Get product details by ID
POST    /api/products                       Create new product (Vendor only)
PUT     /api/products/{id}                  Update product details (Vendor/Admin)
DELETE  /api/products/{id}                  Delete product (Vendor/Admin)
POST    /api/products/{id}/upload-image     Upload product image
GET     /api/products/{id}/images           Get all product images
DELETE  /api/products/{id}/images/{imgId}   Delete product image
POST    /api/products/{id}/upload-video     Upload product video
GET     /api/products/{id}/videos           Get product videos
```

### Product Search & Filtering

```
GET     /api/products/search                Search products with filters
POST    /api/products/search                Advanced product search
GET     /api/products/category/{catId}      Get products by category
GET     /api/products/vendor/{vendorId}     Get all vendor products
GET     /api/products/trending              Get trending products
GET     /api/products/new-arrivals          Get new arrival products
GET     /api/products/on-sale               Get discounted products
GET     /api/products/top-rated             Get top-rated products
```

**Search Parameters:**
```
?keyword=search_term
?categoryId=category_id
?priceMin=0&priceMax=10000
&sortBy=name|price|rating|popularity
&sortOrder=asc|desc
&page=1&pageSize=20
```

### Product Approval & Admin

```
POST    /api/products/{id}/approve          Approve product (Admin)
POST    /api/products/{id}/reject           Reject product with reason (Admin)
GET     /api/products/pending               Get pending approval products (Admin)
PUT     /api/products/{id}/status           Update product status
```

---

## 🛒 Cart Management Endpoints

```
GET     /api/cart                           Get current user cart
POST    /api/cart/add                       Add item to cart
PUT     /api/cart/update/{itemId}           Update cart item quantity
DELETE  /api/cart/remove/{itemId}           Remove item from cart
DELETE  /api/cart/clear                     Clear entire cart
POST    /api/cart/apply-coupon              Apply coupon/promo code
DELETE  /api/cart/remove-coupon             Remove applied coupon
GET     /api/cart/summary                   Get cart summary with totals
POST    /api/cart/checkout                  Proceed to checkout
POST    /api/cart/validate                  Validate cart items availability
```

**Add to Cart Request:**
```json
{
  "productId": 1,
  "quantity": 2,
  "selectedVariants": {
    "size": "M",
    "color": "Red"
  }
}
```

---

## 📦 Order Management Endpoints

### Order Operations

```
GET     /api/orders                         Get user orders (paginated)
GET     /api/orders/{id}                    Get order details by ID
GET     /api/orders/track/{orderNumber}     Track order by order number
POST    /api/orders                         Create new order from cart
PUT     /api/orders/{id}                    Update order details
DELETE  /api/orders/{id}                    Cancel order (if eligible)
POST    /api/orders/{id}/cancel             Cancel order with reason
POST    /api/orders/{id}/return             Initiate return request
PUT     /api/orders/{id}/status             Update order status (Admin/Vendor)
```

### Vendor Order Management

```
GET     /api/vendor/orders                  Get vendor's orders
GET     /api/vendor/orders/{id}             Get vendor order details
PUT     /api/vendor/orders/{id}/status      Update vendor order status
GET     /api/vendor/orders/pending          Get pending orders for vendor
GET     /api/vendor/orders/analytics        Get vendor order analytics
POST    /api/vendor/orders/{id}/ship        Mark order as shipped
POST    /api/vendor/orders/{id}/deliver     Mark order as delivered
```

### Order History & Tracking

```
GET     /api/orders/{id}/history            Get order status history
GET     /api/orders/{id}/tracking           Get real-time order tracking
GET     /api/orders/invoice/{orderId}       Generate/download invoice
```

**Create Order Request:**
```json
{
  "shippingAddressId": 1,
  "billingAddressId": 1,
  "paymentMethod": "razorpay",
  "couponCode": "SAVE10",
  "notes": "Please handle with care"
}
```

---

## 💳 Payment Endpoints

### Payment Operations

```
POST    /api/payments                       Create payment (handles order payment)
POST    /api/payments/create-order          Create Razorpay payment order
POST    /api/payments/verify                Verify payment after transaction
GET     /api/payments/history               Get payment history (paginated)
POST    /api/payments/{paymentId}/refund    Request refund for payment
GET     /api/payments/{paymentId}           Get payment details
POST    /api/payments/webhook               Razorpay webhook handler
```

### Subscription & Recurring Payments

```
GET     /api/payments/subscription-plans    Get all subscription plans
GET     /api/payments/subscription-plans/{id} Get subscription plan details
POST    /api/payments/subscription/{planId} Subscribe to plan
DELETE  /api/payments/subscription/{id}     Cancel subscription
GET     /api/payments/my-subscriptions      Get user subscriptions
```

**Create Payment Request:**
```json
{
  "orderId": 1,
  "amount": 5000,
  "currency": "INR",
  "paymentMethod": "razorpay"
}
```

---

## 📂 Category Management Endpoints

### Category Operations

```
GET     /api/categories                     Get all categories (hierarchical)
GET     /api/categories/{id}                Get category details
POST    /api/categories                     Create new category (Admin)
PUT     /api/categories/{id}                Update category (Admin)
DELETE  /api/categories/{id}                Delete category (Admin)
GET     /api/categories/{id}/subcategories  Get subcategories of category
GET     /api/categories/hierarchy           Get complete category hierarchy
GET     /api/categories/search              Search categories
```

### Public Category Endpoints

```
GET     /api/public/categories              Get public categories (no auth required)
GET     /api/public/categories/{id}         Get public category details
GET     /api/public/categories/{id}/products Get products in public category
```

---

## 🏪 Vendor Management Endpoints

### Vendor Registration & Profile

```
GET     /api/vendors                        Get all vendors (paginated)
GET     /api/vendors/{id}                   Get vendor details
POST    /api/vendors                        Register new vendor
PUT     /api/vendors/{id}                   Update vendor profile
DELETE  /api/vendors/{id}                   Delete vendor (Admin)
GET     /api/vendors/{id}/profile           Get vendor full profile
PUT     /api/vendors/{id}/profile           Update vendor profile details
```

### Vendor Dashboard & Analytics

```
GET     /api/vendor/dashboard               Get vendor dashboard data
GET     /api/vendor/analytics               Get vendor analytics
GET     /api/vendor/analytics/sales         Get sales analytics
GET     /api/vendor/analytics/products      Get product performance analytics
GET     /api/vendor/analytics/customers     Get customer analytics
GET     /api/vendor/revenue                 Get vendor revenue data
```

### Vendor Products & Inventory

```
GET     /api/vendor/products                Get vendor's products
GET     /api/vendor/products/{id}           Get vendor product details
POST    /api/vendor/products                Add product to vendor catalog
PUT     /api/vendor/products/{id}           Update vendor product
DELETE  /api/vendor/products/{id}           Remove product from catalog
POST    /api/vendor/products/{id}/inventory Update product inventory
```

### Vendor Commission & Payments

```
GET     /api/vendor/commissions             Get vendor commissions
GET     /api/vendor/commissions/{id}        Get commission details
GET     /api/vendor/payments                Get vendor payment history
POST    /api/vendor/payments/withdraw       Request payment withdrawal
```

### Vendor Packages & Subscriptions

```
GET     /api/vendor/packages                Get available vendor packages
POST    /api/vendor/packages/{id}/subscribe Subscribe to package
GET     /api/vendor/my-packages             Get vendor's active packages
PUT     /api/vendor/packages/{id}/upgrade   Upgrade vendor package
```

---

## 🎛️ Admin & Dashboard Endpoints

### Admin Dashboard

```
GET     /api/admin/dashboard                Get admin dashboard overview
GET     /api/admin/dashboard/stats          Get key statistics
GET     /api/admin/dashboard/charts         Get dashboard charts data
```

### User Management (Admin)

```
GET     /api/admin/users                    Get all users
GET     /api/admin/users/{id}               Get user details
PUT     /api/admin/users/{id}/status        Activate/Deactivate user
DELETE  /api/admin/users/{id}               Delete user (with audit)
GET     /api/admin/users/search             Search users
```

### Vendor Approvals (Admin)

```
GET     /api/admin/vendors/pending          Get pending vendor approvals
POST    /api/admin/vendors/{id}/approve     Approve vendor registration
POST    /api/admin/vendors/{id}/reject      Reject vendor with reason
GET     /api/admin/vendors/all              Get all vendors
```

### Product Approvals (Admin)

```
GET     /api/admin/products/pending         Get pending product approvals
POST    /api/admin/products/{id}/approve    Approve product listing
POST    /api/admin/products/{id}/reject     Reject product with reason
GET     /api/admin/products/all             Get all products
```

### Configuration & Settings (Admin)

```
GET     /api/admin/config                   Get system configuration
PUT     /api/admin/config                   Update system configuration
GET     /api/admin/config/email             Get email configuration
POST    /api/admin/config/test-email        Send test email
```

### Site Management (Admin)

```
GET     /api/site-config                    Get site configuration
PUT     /api/site-config                    Update site configuration
GET     /api/site-config/features           Get enabled features
POST    /api/site-config/features/{id}      Enable/Disable feature
```

---

## 📊 Analytics & Reporting Endpoints

### Analytics Dashboard

```
GET     /api/analytics/dashboard            Get analytics dashboard overview
GET     /api/analytics/charts               Get chart data for dashboard
GET     /api/analytics/metrics              Get key metrics
```

### Sales Analytics

```
GET     /api/analytics/sales                Get sales analytics
GET     /api/analytics/sales/daily          Get daily sales data
GET     /api/analytics/sales/monthly        Get monthly sales data
GET     /api/analytics/sales/yearly         Get yearly sales data
GET     /api/analytics/revenue              Get revenue analytics
```

### User Analytics

```
GET     /api/analytics/users                Get user analytics
GET     /api/analytics/users/growth         Get user growth metrics
GET     /api/analytics/users/retention      Get user retention data
GET     /api/analytics/users/demographics   Get user demographics
```

### Product Analytics

```
GET     /api/analytics/products             Get product analytics
GET     /api/analytics/products/top-sellers Get top-selling products
GET     /api/analytics/products/low-stock   Get low stock products
GET     /api/analytics/products/categories  Get sales by category
```

### Vendor Analytics (Admin View)

```
GET     /api/analytics/vendors              Get all vendors analytics
GET     /api/analytics/vendors/{id}         Get specific vendor analytics
GET     /api/analytics/vendors/performance  Get vendor performance metrics
GET     /api/analytics/vendors/commission   Get commission distribution
```

---

## ⭐ Review & Rating Endpoints

```
GET     /api/reviews                        Get all reviews (paginated)
GET     /api/reviews/product/{productId}    Get reviews for product
POST    /api/reviews                        Add product review
PUT     /api/reviews/{id}                   Update review
DELETE  /api/reviews/{id}                   Delete review
POST    /api/reviews/{id}/helpful           Mark review as helpful
GET     /api/reviews/ratings                Get rating statistics
```

**Add Review Request:**
```json
{
  "productId": 1,
  "orderId": 123,
  "rating": 5,
  "title": "Excellent Product",
  "comment": "Great quality and fast delivery",
  "images": [...]
}
```

---

## ❤️ Wishlist Endpoints

```
GET     /api/wishlist                       Get user wishlist
POST    /api/wishlist/{productId}           Add product to wishlist
DELETE  /api/wishlist/{productId}           Remove product from wishlist
POST    /api/wishlist/move-to-cart          Move wishlist item to cart
GET     /api/wishlist/shared/{shareCode}    Get shared wishlist
```

---

## 📞 Support & Help Endpoints

### Support Tickets

```
GET     /api/support/tickets                Get user support tickets
POST    /api/support/tickets                Create new support ticket
GET     /api/support/tickets/{id}           Get ticket details
PUT     /api/support/tickets/{id}           Update ticket
POST    /api/support/tickets/{id}/reply     Add reply to ticket
POST    /api/support/tickets/{id}/close     Close support ticket
```

### Contact & Inquiries

```
POST    /api/contact                        Send contact message
GET     /api/inquiries                      Get user inquiries
POST    /api/inquiries                      Create new inquiry
GET     /api/inquiries/{id}                 Get inquiry details
POST    /api/inquiries/{id}/quote           Get quote for inquiry
```

### Chatbot

```
POST    /api/chatbot/message                Send message to chatbot
GET     /api/chatbot/faq                    Get FAQ articles
POST    /api/chatbot/faq/search             Search FAQ
```

---

## 💬 Chat & Messaging Endpoints

```
GET     /api/chat/conversations             Get user conversations
POST    /api/chat/conversations             Start new conversation
GET     /api/chat/conversations/{id}        Get conversation messages
POST    /api/chat/conversations/{id}/message Send message
DELETE  /api/chat/conversations/{id}        Delete conversation
GET     /api/chat/search                    Search chat messages
```

---

## 📂 Location Management Endpoints

### State & City

```
GET     /api/locations/states               Get all states
GET     /api/locations/states/{id}          Get state details
GET     /api/locations/states/{id}/cities   Get cities in state
GET     /api/locations/cities               Get all cities
GET     /api/locations/cities/{id}          Get city details
GET     /api/locations/cities/search        Search cities
```

### Public Location API (No Auth Required)

```
GET     /api/public/locations/states        Get public states list
GET     /api/public/locations/cities/{stateId} Get public cities list
```

---

## 📥 File Upload Endpoints

```
POST    /api/upload/image                   Upload single image
POST    /api/upload/images                  Upload multiple images
POST    /api/upload/document                Upload document (PDF, DOC)
POST    /api/upload/video                   Upload video file
GET     /api/upload/files/{id}              Get uploaded file details
DELETE  /api/upload/files/{id}              Delete uploaded file
```

**Response:**
```json
{
  "fileId": "file_12345",
  "fileName": "image.jpg",
  "fileSize": 2048576,
  "fileUrl": "https://cdn.example.com/uploads/image.jpg",
  "uploadedAt": "2025-11-24T10:30:00Z"
}
```

---

## 📋 Import/Export Endpoints

```
POST    /api/import/products                Import products from CSV/Excel
POST    /api/import/categories              Import categories from CSV
POST    /api/import/vendors                 Import vendor data
GET     /api/import/status/{jobId}          Get import job status
POST    /api/export/products                Export products to CSV/Excel
POST    /api/export/orders                  Export orders to CSV/Excel
POST    /api/export/reports                 Export custom reports
```

---

## 🔍 Search Endpoints

```
GET     /api/search                         Global search across all resources
GET     /api/search/products                Search products
GET     /api/search/vendors                 Search vendors
GET     /api/search/categories              Search categories
POST    /api/search/advanced                Advanced search with filters
```

---

## 🏥 Health & Status Endpoints

```
GET     /api/health                         API health check
GET     /actuator/health                    Spring Boot health check
GET     /actuator/health/db                 Database health
GET     /actuator/health/redis              Redis health (if enabled)
GET     /api/info                           System information
GET     /api/status                         API status
```

---

## 🔐 Authentication & Security

### JWT Token Flow

1. **Register/Login** → Get JWT Token
2. **Include Token** in headers: `Authorization: Bearer <token>`
3. **Token Expiration** → Use refresh token
4. **Refresh Token** → Get new JWT token

### Headers Required

```
Authorization: Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...
Content-Type: application/json
X-API-Version: 1.0 (optional)
```

### Response Formats

**Success Response:**
```json
{
  "success": true,
  "data": {...},
  "message": "Operation successful",
  "timestamp": "2025-11-24T10:30:00Z"
}
```

**Error Response:**
```json
{
  "success": false,
  "error": {
    "code": "VALIDATION_ERROR",
    "message": "Email is already registered",
    "details": {...}
  },
  "timestamp": "2025-11-24T10:30:00Z"
}
```

---

## 🗄️ Database

### Supported Databases

- **PostgreSQL** (Production Recommended)
- **MySQL** (Alternative)
- **H2** (Testing)

### Database Migrations

Migrations are handled by **Flyway**. New migrations should be placed in:
```
src/main/resources/db/migration/
```

**Migration Naming Convention:**
```
V{version}__description.sql
Example: V1__initial_schema.sql
```

---

## 📋 Prerequisites

- **Java 21+** - JDK installed
- **Maven 3.8+** - Build tool
- **PostgreSQL 13+** - Database (for production)
- **Git** - Version control
- **Docker** (Optional) - For containerization
- **Node.js 14+** - For frontend development

---

## 🚀 Setup & Installation

### 1️⃣ Clone Repository

```bash
git clone https://github.com/dipanshupandey95/indiantrademart-backend.git
cd indiantrademartmain-backend-main
```

### 2️⃣ Install Dependencies

```bash
mvn clean install
```

### 3️⃣ Configure Environment

```bash
cp .env.example .env
# Edit .env with your configuration
```

### 4️⃣ Create Database

```bash
# For PostgreSQL
createdb indiantrademart

# Or using psql
psql -U postgres
CREATE DATABASE indiantrademart;
```

### 5️⃣ Run Migrations

```bash
# Migrations run automatically on application startup
# Or manually with Maven
mvn flyway:migrate
```

---

## ⚙️ Configuration

### Environment Variables (.env)

```env
# Database Configuration
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/indiantrademart
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=your_password
SPRING_JPA_DATABASE_PLATFORM=org.hibernate.dialect.PostgreSQL10Dialect
DDL_AUTO=validate

# Server Configuration
SERVER_PORT=8080
SERVER_SERVLET_CONTEXT_PATH=/
TOMCAT_THREADS_MAX=200
TOMCAT_THREADS_MIN=10

# JWT Configuration
JWT_SECRET=your_secret_key_min_256_bits_long_for_security
JWT_EXPIRATION=86400000
JWT_REFRESH_EXPIRATION=604800000

# Email Configuration
SMTP_HOST=smtp.gmail.com
SMTP_PORT=587
SMTP_USERNAME=your-email@gmail.com
SMTP_PASSWORD=your-gmail-app-password
EMAIL_FROM=noreply@indiantrademart.com

# Payment Gateway (Razorpay)
RAZORPAY_KEY_ID=your_razorpay_key_id
RAZORPAY_KEY_SECRET=your_razorpay_secret_key

# Deployment
APP_NAME=Indian Trade Mart
ENVIRONMENT=production
DEBUG_MODE=false
```

### application.properties

```properties
# Spring Configuration
spring.application.name=itech-backend
spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=false
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.use_sql_comments=true

# Logging
logging.level.com.itech=DEBUG
logging.level.org.springframework.web=INFO
logging.level.org.hibernate=INFO
logging.pattern.console=%d{yyyy-MM-dd HH:mm:ss} - %logger{36} - %msg%n

# Cache Configuration
spring.cache.type=caffeine
spring.cache.caffeine.spec=maximumSize=500,expireAfterWrite=600s

# File Upload
server.servlet.multipart.max-file-size=50MB
server.servlet.multipart.max-request-size=50MB

# Actuator
management.endpoints.web.exposure.include=health,info,metrics
management.endpoint.health.show-details=when-authorized
```

---

## 💻 Running the Application

### Development Mode

```bash
# Using Maven
mvn clean spring-boot:run

# Application starts at: http://localhost:8080
```

### Production Build

```bash
# Build JAR
mvn clean package -DskipTests

# Run JAR
java -jar target/itech-backend-1.0.jar

# Or with custom port
java -jar target/itech-backend-1.0.jar --server.port=9090
```

### Docker Build & Run

```bash
# Build Docker image
docker build -t indiantrademart-backend:latest .

# Run Docker container
docker run -p 8080:8080 \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/indiantrademart \
  -e SPRING_DATASOURCE_USERNAME=postgres \
  -e SPRING_DATASOURCE_PASSWORD=password \
  indiantrademart-backend:latest

# Using Docker Compose
docker-compose up -d
```

### Health Check

```bash
curl http://localhost:8080/api/health
curl http://localhost:8080/actuator/health
curl http://localhost:8080/api/info
```

---

## 🔌 API Documentation

### Swagger/OpenAPI

After starting the application, visit:

```
http://localhost:8080/swagger-ui.html
```

This provides interactive API documentation where you can:
- View all endpoints
- See request/response schemas
- Try out API calls directly
- Check authentication requirements

### API Specification

```
http://localhost:8080/v3/api-docs
```

---

## 🐳 Docker Deployment

### Docker Compose

```yaml
version: '3.8'
services:
  backend:
    build: .
    ports:
      - "8080:8080"
    environment:
      - SPRING_DATASOURCE_URL=jdbc:postgresql://db:5432/indiantrademart
      - SPRING_DATASOURCE_USERNAME=postgres
      - SPRING_DATASOURCE_PASSWORD=postgres
    depends_on:
      - db
  
  db:
    image: postgres:15-alpine
    environment:
      - POSTGRES_DB=indiantrademart
      - POSTGRES_PASSWORD=postgres
    volumes:
      - postgres_data:/var/lib/postgresql/data

volumes:
  postgres_data:
```

**Run with Docker Compose:**
```bash
docker-compose up -d
```

---

## 🚀 Deployment to Render.com

1. Push code to GitHub
2. Create Render Web Service
3. Connect GitHub repository
4. Set environment variables in Render dashboard
5. Deploy

**Build Command:**
```
mvn clean package
```

**Start Command:**
```
java -jar target/*.jar
```

---

## 🔍 Troubleshooting

### Port Already in Use

```bash
# Check what's using port 8080
lsof -i :8080

# Kill process
kill -9 <PID>

# Or run on different port
java -jar target/*.jar --server.port=8081
```

### Database Connection Failed

1. Verify database is running
2. Check connection string in .env
3. Verify credentials
4. Check firewall settings

```bash
# Test connection
psql -h localhost -U postgres -d indiantrademart
```

### CORS Error

- Check `ALLOWED_ORIGINS` in configuration
- Verify frontend URL is whitelisted
- Check CORS filter configuration

### JWT Token Invalid

- Verify JWT_SECRET in .env
- Check token expiration time
- Ensure token is included in Authorization header

### Out of Memory

```bash
# Increase JVM memory
java -Xmx1024m -Xms512m -jar target/*.jar
```

---

## 📝 Testing

### Run Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=UserControllerTest

# Run with coverage
mvn test jacoco:report
```

### Test Files Location

```
src/test/java/com/itech/itech_backend/
```

---

## 📦 Build & Package

```bash
# Clean build
mvn clean package

# Skip tests
mvn clean package -DskipTests

# Build with specific profile
mvn clean package -P prod

# Build specific module
mvn clean package -pl modules/product
```

---

## 🤝 Git Workflow

```bash
# Create feature branch
git checkout -b feature/feature-name

# Make changes and commit
git add .
git commit -m "Add feature description"

# Push to remote
git push origin feature/feature-name

# Create Pull Request on GitHub
```

---

## 📞 Support & Contact

For issues, questions, or contributions:

- **GitHub Issues:** Report bugs and request features
- **Email:** dipanshu@indiantrademart.com
- **Documentation:** Check Wiki for detailed guides

---

## 📄 License

This project is licensed under the MIT License - see LICENSE file for details.

---

## 👨‍💻 Author

**Dipanshu Kumar Pandey**

---

## 📊 Project Stats

- **63+ Controllers** - Modular endpoint organization
- **25+ Modules** - Feature-rich architecture
- **100+ API Endpoints** - Comprehensive REST API
- **JWT Authentication** - Secure token-based auth
- **Multi-Database Support** - PostgreSQL, MySQL, H2
- **Production Ready** - Deployed on Render.com

---

**Last Updated:** November 24, 2025  
**Version:** 1.0.0  
**Status:** ✅ Production Ready  
**Live URL:** https://indiantrademart-backend.onrender.com
