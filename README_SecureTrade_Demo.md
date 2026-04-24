# 🔐 SecureTrade Demo

A deliberately vulnerable full-stack project designed to practice **detecting and fixing security vulnerabilities** using industry-standard tools.

---

## 🎯 Objective

This project is built to:
- Simulate real-world vulnerabilities (like session hijacking, Log4j, outdated JS, etc.)
- Learn how to detect them using tools like:
  - SAST (Static Analysis)
  - SCA (Dependency Scanning)
  - DAST (Runtime Scanning)
  - Container & Infra scanning
- Fix vulnerabilities and make the application secure

---

## 🏗️ Tech Stack

- Backend: Spring Boot (Java)
- Frontend: HTML + JavaScript
- Build: Maven
- Container: Docker (optional)
- CI/CD: Jenkins (optional)

---

## 📁 Project Structure

securetrade-demo/
├── backend/
│   ├── controller/
│   ├── service/
│   ├── repository/
│   └── config/
├── frontend/
│   └── index.html
├── Dockerfile
├── pom.xml
└── Jenkinsfile

---

## 🚨 Intentional Vulnerabilities

This project includes the following insecure implementations:

### 1. Session Management Flaw
- Session not regenerated after login
- Cookies missing `Secure` and `HttpOnly`

### 2. SQL Injection
- Raw query concatenation in repository layer

### 3. Vulnerable Dependency
- Log4j version `2.14.1` (Log4Shell vulnerable)

### 4. Frontend Vulnerability
- Outdated jQuery version

### 5. Container Vulnerability
- Outdated base image (Java 8)

---

## ▶️ Running the Application

### Backend
cd backend
mvn spring-boot:run

App will run at:
http://localhost:8080

---

## 🔍 Security Scanning Setup

### 1. SAST (Static Code Analysis)
mvn clean verify sonar:sonar

### 2. Dependency Scanning
mvn org.owasp:dependency-check:check

### 3. Frontend Scanning
npm audit

### 4. DAST (Runtime Testing)
zap-baseline.py -t http://localhost:8080

### 5. Container Scanning
docker build -t securetrade-demo .
trivy image securetrade-demo

---

## 🔧 Fixing Vulnerabilities

- Regenerate session after login
- Enable secure cookies
- Use parameterized queries
- Upgrade Log4j
- Update JS libraries
- Use updated Docker base image

---

## 🔁 CI/CD Integration (Jenkins)

Pipeline should include:
1. Build
2. SAST scan
3. Dependency scan
4. Container scan
5. DAST scan

---

## ⚠️ Disclaimer

This project is intentionally vulnerable.
DO NOT deploy in production.
