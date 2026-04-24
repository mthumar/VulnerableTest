# 🔐 SecureTrade Demo

**SecureTrade Demo** is a deliberately vulnerable full-stack web application designed for security professionals, developers, and DevOps engineers to practice **detecting, exploiting, and fixing security vulnerabilities** using industry-standard tools and techniques.

---

## 🎯 What This Project Demonstrates

This project simulates real-world security flaws across the entire application stack—from the frontend UI down to the database and container infrastructure. It is meant to be used as a sandbox for:
- Learning how to detect vulnerabilities using **SAST**, **SCA**, **DAST**, and **Container Scanning** tools.
- Understanding the mechanics of common attacks (like SQLi, XSS, and IDOR).
- Practicing how to implement secure coding practices to remediate these flaws.

### 🚨 Intentional Vulnerabilities Included:

| Vulnerability Type | Description | Location | CWE / CVE |
|--------------------|-------------|----------|-----------|
| **Vulnerable Dependency** | Uses Log4j `2.14.1` which is vulnerable to Log4Shell. | `pom.xml`, `AuthService.java` | CVE-2021-44228 |
| **SQL Injection (SQLi)** | Raw query concatenation used in the repository layer. | `UserRepository.java`, `TradeRepository.java` | CWE-89 |
| **Cross-Site Scripting (XSS)** | Renders unsanitized user input using `innerHTML`/`$.html()`. | `app.js` | CWE-79 |
| **Insecure Direct Object Reference (IDOR)** | No authorization check to ensure a user is only viewing their own profile. | `UserController.java` | CWE-639 |
| **Insecure Cryptography** | User passwords are stored and compared in plain text. | `User.java`, `UserService.java` | CWE-256 |
| **Session Fixation** | Session is not invalidated and regenerated upon login. | `AuthController.java` | CWE-384 |
| **Insecure Cookies** | Session cookies are missing `Secure` and `HttpOnly` flags. | `SessionConfig.java` | CWE-614 |
| **Cross-Site Request Forgery (CSRF)** | CSRF protection is explicitly disabled. | `SecurityConfig.java` | CWE-352 |
| **Information Disclosure** | Verbose error messages (including stack traces) are returned to the client. | `AuthController.java` | CWE-209 |
| **Vulnerable JS Library** | Uses outdated jQuery `2.1.4` with known vulnerabilities. | `index.html`, `login.html`, `dashboard.html` | CVE-2020-11022 |
| **Container Vulnerabilities** | Uses an outdated base image (`openjdk:8-jdk`) and runs as `root`. | `Dockerfile` | Multiple |

---

## ▶️ How to Run It

You can run the application either directly via Maven or using Docker Compose.

### Option 1: Running with Docker Compose (Recommended)
This will build the vulnerable Docker image and start the application with the frontend mounted.
```bash
# Start the application in detached mode
docker-compose up -d --build
```
The application will be accessible at: **http://localhost:8080**

### Option 2: Running Locally with Maven
Ensure you have **Java 8** and **Maven** installed.
```bash
# Navigate to the backend directory
cd backend

# Compile and run the Spring Boot application
mvn clean spring-boot:run
```
The backend will run on `http://localhost:8080`. You can then open the `frontend/index.html` file directly in your browser or serve the frontend directory using a simple HTTP server.

---

## 🧪 Testing the Application

### Seed Data
The application database is an in-memory H2 database that resets on startup. You can log in using the following pre-configured credentials:
- **Admin**: `admin` / `admin123`
- **User 1**: `user1` / `password123`
- **User 2**: `user2` / `qwerty`

### Exploring the App
1. Go to `http://localhost:8080` (or open the frontend files).
2. Click **Login** and authenticate with the seed data above.
3. Once logged in, you will be taken to the Dashboard where you can view your trades and search for other trades.

---

## 🔍 Security Scanning Setup

The project includes a `Jenkinsfile` demonstrating a typical DevSecOps pipeline. You can also run these scans locally:

### 1. Static Application Security Testing (SAST)
```bash
cd backend
mvn clean verify sonar:sonar
```

### 2. Software Composition Analysis (SCA)
```bash
cd backend
mvn org.owasp:dependency-check-maven:check
```

### 3. Container Scanning
```bash
docker build -t securetrade-demo:latest .
trivy image securetrade-demo:latest
```

### 4. Dynamic Application Security Testing (DAST)
```bash
docker run -t owasp/zap2docker-stable zap-baseline.py -t http://localhost:8080/ -r baseline-report.html
```

---

## ⚠️ Disclaimer

> [!WARNING]
> This project is **intentionally vulnerable** and highly insecure by design. 
> **DO NOT** deploy this application in a production environment or expose it to the public internet. It is intended for educational purposes only.
