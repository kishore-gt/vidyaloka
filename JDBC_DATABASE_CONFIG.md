# JDBC & Database Configuration Details

## 📊 Current Database Configuration

### **Active Database: H2 (In-Memory)**

The application is currently configured to use **H2 Database** (in-memory) for development purposes.

---

## 🔧 H2 Database Configuration

### **Connection Details**

| Property | Value | Description |
|----------|-------|-------------|
| **JDBC URL** | `jdbc:h2:mem:vidyalokadb` | In-memory H2 database named "vidyalokadb" |
| **Driver Class** | `org.h2.Driver` | H2 Database JDBC Driver |
| **Username** | `sa` | Default H2 system administrator |
| **Password** | *(empty)* | No password set |
| **Dialect** | `org.hibernate.dialect.H2Dialect` | Hibernate SQL dialect for H2 |

### **H2 Console Access**

- **Enabled**: ✅ Yes
- **Console Path**: `/h2-console`
- **Web Access**: Allowed from other machines
- **Full URL**: `http://localhost:8080/h2-console`

### **H2 Console Login Credentials**

When accessing the H2 console, use:
- **JDBC URL**: `jdbc:h2:mem:vidyalokadb`
- **Username**: `sa`
- **Password**: *(leave empty)*

---

## 🗄️ MySQL Configuration (Available but Commented)

MySQL configuration is available in `application.properties` but currently commented out. To switch to MySQL:

### **MySQL Connection Details**

| Property | Value | Description |
|----------|-------|-------------|
| **JDBC URL** | `jdbc:mysql://localhost:3306/vidyaloka` | MySQL database on localhost, port 3306 |
| **Database Name** | `vidyaloka` | Database name |
| **Username** | `root` | MySQL root user |
| **Password** | `Kishore@123` | MySQL password |
| **Dialect** | `org.hibernate.dialect.MySQLDialect` | Hibernate SQL dialect for MySQL |

### **To Switch to MySQL:**

1. **Comment out H2 configuration** in `application.properties`:
   ```properties
   # H2 Database Configuration (In-Memory)
   #spring.datasource.url=jdbc:h2:mem:vidyalokadb
   #spring.datasource.driverClassName=org.h2.Driver
   #spring.datasource.username=sa
   #spring.datasource.password=
   #spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
   ```

2. **Uncomment MySQL configuration**:
   ```properties
   # MySQL Configuration
   spring.datasource.url=jdbc:mysql://localhost:3306/vidyaloka
   spring.datasource.username=root
   spring.datasource.password=Kishore@123
   spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
   ```

3. **Create the database** in MySQL:
   ```sql
   CREATE DATABASE vidyaloka;
   ```

4. **Restart the application**

---

## 📦 Database Dependencies

### **Maven Dependencies** (from `pom.xml`)

#### **H2 Database**
```xml
<dependency>
    <groupId>com.h2database</groupId>
    <artifactId>h2</artifactId>
    <scope>runtime</scope>
</dependency>
```

#### **MySQL Connector**
```xml
<dependency>
    <groupId>com.mysql</groupId>
    <artifactId>mysql-connector-j</artifactId>
    <scope>runtime</scope>
</dependency>
```

#### **Spring Data JPA**
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

---

## ⚙️ JPA/Hibernate Configuration

### **Current Settings**

| Property | Value | Description |
|----------|-------|-------------|
| **Show SQL** | `true` | Logs all SQL queries to console |
| **DDL Auto** | `create-drop` | Creates tables on startup, drops on shutdown |
| **Database Platform** | `H2Dialect` | Hibernate dialect for H2 |

### **DDL Auto Options**

- `create-drop`: Drop and create schema on startup/shutdown
- `create`: Create schema on startup (drops existing)
- `update`: Update schema if needed
- `validate`: Validate schema only
- `none`: No schema management

**⚠️ Note**: `create-drop` is suitable for development. For production, use `validate` or `update` with database migrations (Flyway/Liquibase).

---

## 🔐 Security Configuration for H2 Console

The H2 console is accessible without authentication in development. In `SecurityConfig.java`:

```java
.requestMatchers("/h2-console/**").permitAll()
.csrf(csrf -> csrf.ignoringRequestMatchers("/h2-console/**"))
.headers(headers -> headers.frameOptions(frameOptions -> frameOptions.disable()))
```

**⚠️ Security Note**: This configuration is for development only. For production:
- Disable H2 console
- Use MySQL or PostgreSQL
- Implement proper authentication

---

## 📋 Database Tables

The application creates the following tables automatically (via JPA entities):

1. **users** - User accounts and authentication
2. **institutions** - Colleges, universities, schools
3. **courses** - Educational courses
4. **exams** - Entrance exams
5. **nursery_schools** - Nursery/pre-school information
6. **rankings** - College rankings
7. **articles** - News and articles
8. **questions** - Q&A forum questions
9. **answers** - Answers to questions
10. **reviews** - Institution reviews
11. **scholarships** - Scholarship information

---

## 🚀 How to Access H2 Console

1. **Start the application**
2. **Open browser** and navigate to: `http://localhost:8080/h2-console`
3. **Enter connection details**:
   - JDBC URL: `jdbc:h2:mem:vidyalokadb`
   - Username: `sa`
   - Password: *(leave empty)*
4. **Click "Connect"**

### **Sample SQL Queries for H2 Console**

```sql
-- View all users
SELECT * FROM users;

-- View all institutions
SELECT * FROM institutions;

-- View all courses
SELECT * FROM courses;

-- View all exams
SELECT * FROM exams;

-- View all nursery schools
SELECT * FROM nursery_schools;

-- Count records
SELECT COUNT(*) FROM institutions;
SELECT COUNT(*) FROM courses;
SELECT COUNT(*) FROM users;
```

---

## 📝 Application Properties File Location

**File**: `src/main/resources/application.properties`

### **Current Configuration** (H2 Active)

```properties
# H2 Database Configuration (In-Memory)
spring.datasource.url=jdbc:h2:mem:vidyalokadb
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# H2 Console (for debugging)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
spring.h2.console.settings.web-allow-others=true

# JPA / Hibernate
spring.jpa.show-sql=true
spring.jpa.hibernate.ddl-auto=create-drop
```

### **MySQL Configuration** (Commented)

```properties
# MySQL Configuration (Uncomment to use MySQL)
#spring.datasource.url=jdbc:mysql://localhost:3306/vidyaloka
#spring.datasource.username=root
#spring.datasource.password=Kishore@123
#spring.jpa.database-platform=org.hibernate.dialect.MySQLDialect
```

---

## 🔄 Data Initialization

The application uses `ComprehensiveDataInitializer` (implements `CommandLineRunner`) to populate the database with sample data on startup:

- Institutions (colleges, universities)
- Courses
- Exams
- Rankings
- Articles
- Nursery Schools
- Users (if needed)

**Location**: `src/main/java/com/vidyaloka/config/ComprehensiveDataInitializer.java`

---

## 📊 Database Connection Pool

Spring Boot uses **HikariCP** as the default connection pool (included with Spring Boot Starter Data JPA).

### **Default Pool Settings**:
- **Maximum Pool Size**: 10 connections
- **Minimum Idle**: 5 connections
- **Connection Timeout**: 30 seconds

### **To Customize Pool Settings** (add to `application.properties`):

```properties
# Connection Pool Configuration
spring.datasource.hikari.maximum-pool-size=20
spring.datasource.hikari.minimum-idle=5
spring.datasource.hikari.connection-timeout=30000
spring.datasource.hikari.idle-timeout=600000
spring.datasource.hikari.max-lifetime=1800000
```

---

## 🛠️ Troubleshooting

### **Issue: Cannot connect to H2 Console**

**Solution**:
1. Ensure application is running
2. Check URL: `http://localhost:8080/h2-console`
3. Verify JDBC URL: `jdbc:h2:mem:vidyalokadb`
4. Check SecurityConfig allows `/h2-console/**`

### **Issue: MySQL Connection Failed**

**Solution**:
1. Ensure MySQL server is running
2. Verify database exists: `CREATE DATABASE vidyaloka;`
3. Check username/password
4. Verify MySQL connector dependency is present
5. Check MySQL port (default: 3306)

### **Issue: Tables not created**

**Solution**:
1. Check `spring.jpa.hibernate.ddl-auto` setting
2. Verify JPA entities have `@Entity` annotation
3. Check application logs for errors
4. Ensure database connection is successful

---

## 📚 Additional Resources

- **H2 Database**: https://www.h2database.com/
- **MySQL**: https://dev.mysql.com/
- **Spring Data JPA**: https://spring.io/projects/spring-data-jpa
- **Hibernate**: https://hibernate.org/

---

## ✅ Summary

| Aspect | Current Status |
|--------|---------------|
| **Database** | H2 (In-Memory) |
| **JDBC URL** | `jdbc:h2:mem:vidyalokadb` |
| **Username** | `sa` |
| **Password** | *(empty)* |
| **H2 Console** | Enabled at `/h2-console` |
| **MySQL Ready** | ✅ Yes (commented in config) |
| **JPA/Hibernate** | ✅ Configured |
| **Data Initialization** | ✅ Automatic on startup |
| **SQL Logging** | ✅ Enabled (`show-sql=true`) |

---

**Last Updated**: December 2024

