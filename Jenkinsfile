pipeline {
    agent any
    
    tools {
        maven 'Maven 3.8.6'
        jdk 'Java 8'
    }

    stages {
        stage('Build') {
            steps {
                dir('backend') {
                    sh 'mvn clean package -DskipTests'
                }
            }
        }
        
        stage('SAST Analysis') {
            steps {
                dir('backend') {
                    // This will find the plain-text password, SQL injections, etc.
                    sh 'mvn sonar:sonar -Dsonar.projectKey=securetrade-demo'
                }
            }
        }
        
        stage('SCA Scan') {
            steps {
                dir('backend') {
                    // This will find the Log4Shell vulnerability
                    sh 'mvn org.owasp:dependency-check-maven:check'
                }
            }
        }
        
        stage('Container Build') {
            steps {
                sh 'docker build -t securetrade-demo:latest .'
            }
        }
        
        stage('Container Scan') {
            steps {
                // This will find vulnerabilities in the base image
                sh 'trivy image securetrade-demo:latest'
            }
        }
        
        stage('DAST Baseline') {
            steps {
                // In a real pipeline, the app would be deployed to a staging env first
                sh '''
                docker run -t owasp/zap2docker-stable zap-baseline.py \
                    -t http://localhost:8080/ \
                    -r baseline-report.html
                '''
            }
        }
    }
    
    post {
        always {
            archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
            // Archive scan reports here
        }
    }
}
