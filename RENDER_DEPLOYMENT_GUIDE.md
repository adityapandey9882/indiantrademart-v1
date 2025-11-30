# Render Deployment Guide - Indian Trade Mart Backend

## 📋 Prerequisites

- Render account (https://render.com)
- Netlify account for frontend
- GitHub repository with your code
- Razorpay account (for payments)
- Gmail account for SMTP

## 🗄️ Step 1: Create MySQL Database on Render

1. Go to https://dashboard.render.com
2. Click **Create +** → **MySQL**
3. Fill in details:
   - **Name**: `indiantrademart-mysql`
   - **Database**: `indiantrademart`
   - **User**: `admin` (or your choice)
   - **Region**: Choose closest to your users (e.g., Singapore)
   - **Plan**: Free tier (sufficient for development)

4. Click **Create Database**
5. Wait for database to be created (5-10 minutes)
6. Copy the **Internal Database URL** from the dashboard
   - Format: `mysql://user:password@host:port/database`

## 🚀 Step 2: Create Web Service on Render

1. Click **Create +** → **Web Service**
2. Connect your GitHub repository:
   - Select repo: `indiantrademartmain-backend-main`
   - Branch: `main`

3. Fill in service details:
   - **Name**: `indiantrademart-api`
   - **Environment**: `Java`
   - **Region**: Same as MySQL database
   - **Build Command**: `./gradlew build` or `mvn clean package -DskipTests`
   - **Start Command**: `java -jar target/itech-backend-0.0.1-SNAPSHOT.jar`
   - **Plan**: Free tier

4. Click **Create Web Service**

## 🔧 Step 3: Configure Environment Variables

In Render dashboard, go to your web service → **Environment**

Add the following variables:

```
# Database Configuration (MySQL)
DATABASE_URL=jdbc:mysql://YOUR_MYSQL_HOST:3306/indiantrademart?useSSL=true&requireSSL=true&serverTimezone=Asia/Kolkata&createDatabaseIfNotExist=true
DB_USERNAME=YOUR_MYSQL_USER
DB_PASSWORD=YOUR_MYSQL_PASSWORD
DB_DRIVER=com.mysql.cj.jdbc.Driver

# Flyway Configuration
FLYWAY_ENABLED=true
FLYWAY_LOCATIONS=classpath:db/migration/mysql
DDL_AUTO=validate

# Server Configuration
PORT=8080
RENDER_URL=https://YOUR_SERVICE_NAME.onrender.com

# JWT Configuration
JWT_SECRET=your-generated-secret-key-64-chars-minimum
JWT_EXPIRATION=86400000
JWT_REFRESH_EXPIRATION=604800000

# Email Configuration
SMTP_USERNAME=your-gmail@gmail.com
SMTP_PASSWORD=your-gmail-app-password
EMAIL_SIMULATION=false

# Razorpay Configuration
RAZORPAY_KEY_ID=your-razorpay-key
RAZORPAY_KEY_SECRET=your-razorpay-secret

# API Configuration
API_BASE_URL=https://YOUR_SERVICE_NAME.onrender.com

# Keep-Alive (prevents Render free tier from sleeping)
KEEP_ALIVE_ENABLED=true

# Logging
LOG_LEVEL=INFO
SPRING_PROFILES_ACTIVE=production
```

### Getting Specific Values:

**MySQL Connection String:**
- Get from Render dashboard MySQL instance
- Format: `mysql://username:password@host:3306/database`
- Convert to: `jdbc:mysql://host:3306/database?useSSL=true&requireSSL=true&serverTimezone=Asia/Kolkata`

**JWT Secret:**
```bash
# Generate strong key locally (Unix/Mac/Linux)
openssl rand -base64 64

# Windows (PowerShell)
[Convert]::ToBase64String([System.Security.Cryptography.RandomNumberGenerator]::GetBytes(48))
```

**Gmail App Password:**
1. Go to https://myaccount.google.com/apppasswords
2. Select Mail and Windows (or your device)
3. Generate and copy the 16-character password

**Razorpay Keys:**
1. Go to https://dashboard.razorpay.com/settings/api-keys
2. Copy Test or Live keys (use Test for development)

## 🌐 Step 4: Connect Netlify Frontend

In your Netlify environment variables, add:

```
REACT_APP_API_URL=https://YOUR_SERVICE_NAME.onrender.com
REACT_APP_API_BASE_URL=https://YOUR_SERVICE_NAME.onrender.com/api
```

Update `application.properties` CORS settings:
```properties
spring.web.cors.allowed-origins=https://your-netlify-domain.netlify.app,https://your-admin-netlify-domain.netlify.app
```

## ✅ Step 5: Deploy and Verify

1. **Push code to GitHub**:
   ```bash
   git add .
   git commit -m "Production deployment"
   git push origin main
   ```

2. **Monitor deployment** in Render dashboard:
   - Watch the Build & Deployment logs
   - Wait for "Service is live" message

3. **Test backend**:
   ```bash
   curl https://YOUR_SERVICE_NAME.onrender.com/api/products/my-products \
     -H "Authorization: Bearer YOUR_TOKEN"
   ```

4. **Check logs** if issues occur:
   - Go to Service → Logs in Render dashboard
   - Look for errors related to database connection or migrations

## 🔍 Troubleshooting

### Database Connection Issues
- Verify DATABASE_URL format
- Check DB_USERNAME and DB_PASSWORD are correct
- Ensure MySQL instance is running (not in suspended state)
- Test connection: `mysql -h host -u user -p password`

### Migration Failures
- Check FLYWAY_LOCATIONS points to `classpath:db/migration/mysql`
- Verify MySQL migrations exist in `src/main/resources/db/migration/mysql`
- Check DDL_AUTO is set to `validate` in production

### API Not Responding
- Check SERVICE_URL is accessible
- Verify CORS_ORIGINS include your Netlify domain
- Check logs for startup errors
- May need to restart service: Render dashboard → Restart

### Free Tier Sleep Issues
- Enable KEEP_ALIVE_ENABLED=true
- This periodically pings the service to prevent sleep
- Alternative: Upgrade to paid plan

## 📊 Monitoring

Enable Render metrics:
- Go to Service → Metrics
- Monitor CPU, Memory, Disk usage
- Watch for errors in Logs

## 🔐 Security Best Practices

1. ✅ **Never commit secrets** to repository
2. ✅ **Use environment variables** for all sensitive data
3. ✅ **Enable SSL/TLS** (automatic on Render)
4. ✅ **Rotate JWT secret** periodically
5. ✅ **Use strong passwords** for database
6. ✅ **Keep dependencies updated**
7. ✅ **Enable application logging** for debugging

## 📝 Additional Resources

- Render Documentation: https://render.com/docs
- Spring Boot on Render: https://render.com/docs/deploy-spring-boot
- MySQL on Render: https://render.com/docs/mysql
- Flyway Documentation: https://flywaydb.org/documentation

## 🆘 Support

- Render Status: https://status.render.com
- Render Support: support@render.com
- Check logs frequently for error messages
- Monitor resource usage on Free tier

---

**Last Updated**: November 27, 2025
**MySQL Version**: 8.0+
**Render Plan**: Free/Paid (recommendations apply to Free tier)
