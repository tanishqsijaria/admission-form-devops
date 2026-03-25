# Jenkins CI/CD Setup Guide for Symbiosis Admission Form

## Overview
This guide will help you set up a complete Jenkins CI/CD pipeline for automated building, testing, and deployment of the admission form project.

---

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [Jenkins Installation](#jenkins-installation)
3. [GitHub Integration](#github-integration)
4. [Job Configuration](#job-configuration)
5. [Pipeline Stages Explained](#pipeline-stages-explained)
6. [Troubleshooting](#troubleshooting)

---

## Prerequisites

### System Requirements
- Jenkins Server (2.387 or higher)
- Java JDK 11 or higher
- Maven 3.6.0 or higher
- Git installed on Jenkins server
- Chrome/Chromium or Firefox for Selenium tests

### Required Jenkins Plugins
```
1. Pipeline (Declarative)
2. GitHub Integration
3. Email Extension Plugin
4. HTML Publisher Plugin
5. JUnit Plugin
6. Git Plugin
```

---

## Jenkins Installation

### Step 1: Install Jenkins

#### Windows
```bash
# Download Jenkins WAR file
# https://jenkins.io/download/

# Or install using Chocolatey
choco install jenkins

# Start Jenkins
# Jenkins runs on http://localhost:8080
```

#### macOS
```bash
# Using Homebrew
brew install jenkins-lts

# Start Jenkins
brew services start jenkins-lts
```

#### Linux (Ubuntu/Debian)
```bash
# Add Jenkins repository
wget -q -O - https://pkg.jenkins.io/debian-stable/jenkins.io.key | sudo apt-key add -
sudo sh -c 'echo deb https://pkg.jenkins.io/debian-stable binary/ > /etc/apt/sources.list.d/jenkins.list'

# Install Jenkins
sudo apt-get update
sudo apt-get install jenkins

# Start Jenkins
sudo systemctl start jenkins
sudo systemctl enable jenkins

# Access: http://localhost:8080
```

### Step 2: Initial Configuration

1. **Access Jenkins**: Open `http://localhost:8080`
2. **Unlock Jenkins**: 
   - Find unlock key in `/var/lib/jenkins/secrets/initialAdminPassword`
   - Copy and paste in browser
3. **Install Suggested Plugins**: Click "Install suggested plugins"
4. **Create Admin User**: Complete the form
5. **Configure Jenkins URL**: Keep default or set to your domain

### Step 3: Install Required Plugins

1. Go to: **Manage Jenkins** → **Plugin Manager**
2. Search and install:
   - Pipeline
   - GitHub Integration
   - Email Extension
   - HTML Publisher
   - JUnit
   - Git

---

## GitHub Integration

### Step 1: Create GitHub Personal Access Token

1. Go to GitHub → **Settings** → **Developer settings** → **Personal access tokens**
2. Click **Generate new token**
3. Select scopes:
   - `repo` (full control of private repositories)
   - `admin:repo_hook` (write access to hooks)
   - `admin:org_hook` (write access to organization hooks)
4. Copy the token (save it securely)

### Step 2: Add Credentials to Jenkins

1. Go to Jenkins → **Manage Jenkins** → **Manage Credentials**
2. Click **Jenkins** (global store)
3. Click **Add Credentials**
4. Fill in:
   - Kind: **Username with password**
   - Username: `<your-github-username>`
   - Password: `<your-personal-access-token>`
   - ID: `github-credentials`
5. Click **Create**

### Step 3: Create GitHub Webhook

1. Go to GitHub repository → **Settings** → **Webhooks**
2. Click **Add webhook**
3. Payload URL: `http://your-jenkins-url/github-webhook/`
4. Content type: `application/json`
5. Events: Select "Push events" and "Pull requests"
6. Click **Add webhook**

### Step 4: Verify Webhook

Check the webhook delivery status in GitHub:
- Recent Deliveries tab should show successful requests (200 OK)

---

## Job Configuration

### Method 1: Create Pipeline Job from Jenkinsfile (Recommended)

1. **Create New Job**
   - Go to Jenkins home page
   - Click **New Item**
   - Enter name: `admission-form-pipeline`
   - Select **Pipeline**
   - Click **OK**

2. **Configure Pipeline**
   - **GitHub Project URL**: `https://github.com/your-username/admission-form-devops`
   - **Build Triggers**: 
     - Check "GitHub hook trigger for GITScm polling"
   - **Pipeline**:
     - Definition: Select "Pipeline script from SCM"
     - SCM: Select "Git"
     - Repository URL: `https://github.com/your-username/admission-form-devops.git`
     - Credentials: Select "github-credentials"
     - Branch: `*/main`
     - Script Path: `Jenkinsfile`

3. **Save and Test**
   - Click **Save**
   - Click **Build Now** to test

### Method 2: Declarative Pipeline in Jenkins UI

1. Create New Item → **Pipeline**
2. In **Pipeline** section:
   - Definition: "Pipeline script"
   - Copy-paste content from Jenkinsfile
3. **Save**

---

## Pipeline Stages Explained

### Stage 1: Checkout
- Clones code from GitHub repository
- Verifies branch and commit history
- Prepares workspace

### Stage 2: Build Web
- Validates HTML, CSS, JavaScript files
- Checks for file integrity
- Optionally runs HTMLHint/CSSLint

### Stage 3: Build Tests
- Runs `mvn clean install` for test project
- Downloads all Maven dependencies
- Compiles test code

### Stage 4: Code Quality Analysis
- Runs code quality checks
- Can integrate with SonarQube
- Generates code metrics

### Stage 5: Run Tests
- Executes Selenium test suite
- Runs all 4 test cases
- Captures test results

### Stage 6: Archive Results
- Publishes JUnit test reports
- Generates HTML test reports
- Archives logs and artifacts

### Stage 7: Deploy Web (main branch only)
- Deploys web files to production
- Can use: File copy, Docker, S3, or other methods

### Stage 8: Performance Test (main branch only)
- Runs performance tests
- Can integrate JMeter or Lighthouse

---

## Email Notifications

### Configure Email Settings

1. Go to **Manage Jenkins** → **Configure System**
2. Scroll to **Email Notification**
3. Fill in:
   - **SMTP server**: `smtp.gmail.com` (for Gmail)
   - **Default user e-mail suffix**: `@gmail.com`
   - **SMTP Port**: `587`
   - **Username**: Your Gmail address
   - **Password**: Your Gmail app password
   - **Use SSL**: ✓ Checked
4. Click **Test by sending email** to verify

### Extended Email Notification (E-mail Extension Plugin)

1. Go to **Manage Jenkins** → **Configure System**
2. Scroll to **Extended E-mail Notification**
3. Configure:
   - **SMTP server**: Same as above
   - **SMTP port**: `587`
   - **SMTP username**: Your email
   - **SMTP password**: Your password
   - **Use SSL**: ✓ Checked
4. Set **Default Recipients**: `your-email@example.com`

---

## Viewing Results

### Test Reports
- After build completes, go to: **Build Number** → **Test Report**
- Shows:
  - Number of tests passed/failed
  - Duration
  - Stack traces for failures

### HTML Report
- Go to: **Build Number** → **Surefire Test Report**
- Detailed HTML report with all test details

### Build Logs
- Go to: **Build Number** → **Console Output**
- See complete build log with all stages

### Artifacts
- Go to: **Build Number** → **Build Artifacts**
- Download logs and reports

---

## Troubleshooting

### Issue: Build fails with "Maven not found"
**Solution**:
```bash
# On Jenkins server
# Add Maven to PATH or configure in Jenkins
# Manage Jenkins → Configure System → Maven installations
# Add Maven with path: /usr/local/maven or C:\Program Files\Maven
```

### Issue: Selenium tests timeout
**Solution**:
```
# In Jenkinsfile, modify timeout:
timeout(time: 120, unit: 'MINUTES')  // Increase from 60

# Or in pom.xml extend timeout for tests
```

### Issue: GitHub webhook not triggering builds
**Solution**:
1. Verify webhook URL is correct in GitHub settings
2. Check Recent Deliveries tab in GitHub webhook settings
3. Enable "GitHub hook trigger for GITScm polling" in Jenkins job
4. Verify credentials are correct

### Issue: Tests fail in Jenkins but pass locally
**Solution**:
```bash
# This is often due to ChromeDriver issues
# Solutions:
1. Install Chrome/Chromium on Jenkins server
2. Use headless mode in tests:
   --headless --disable-gpu
3. Install xvfb on Linux for headless display
   sudo apt-get install xvfb
```

### Issue: Email not sending
**Solution**:
1. Verify SMTP credentials in configuration
2. Check Jenkins logs: `/var/log/jenkins/jenkins.log` (Linux)
3. For Gmail, use App Password instead of regular password
4. Enable "Less secure app access" if not using App Password
5. Test email configuration: Manage Jenkins → Test Configuration

### Issue: Out of disk space
**Solution**:
```bash
# Clean old builds
# Manage Jenkins → Configure System → Discard old builds
# Set: Keep last 10 builds (adjust as needed)

# Or manually clean:
cd /var/lib/jenkins/jobs/admission-form-pipeline/builds
rm -rf * (keep only recent builds)
```

---

## Advanced Configuration

### Running Tests in Docker Container

Create a `docker-compose.yml` for Jenkins:

```yaml
version: '3'
services:
  jenkins:
    image: jenkins/jenkins:latest
    ports:
      - "8080:8080"
      - "50000:50000"
    volumes:
      - jenkins_home:/var/jenkins_home
      - /var/run/docker.sock:/var/run/docker.sock
    environment:
      - JAVA_OPTS=-Xmx2048m

  chrome:
    image: selenium/standalone-chrome
    ports:
      - "4444:4444"

volumes:
  jenkins_home:
```

### Parallel Testing

Modify Jenkinsfile to run tests in parallel:

```groovy
stage('Run Tests') {
    parallel {
        stage('Test Suite 1') {
            steps {
                sh 'mvn test -Dtest=TestForm#testPositiveFormSubmission'
            }
        }
        stage('Test Suite 2') {
            steps {
                sh 'mvn test -Dtest=TestForm#testNegativeFormSubmissionInvalidEmail'
            }
        }
    }
}
```

### SonarQube Integration

Add to Jenkinsfile:

```groovy
stage('SonarQube Analysis') {
    steps {
        sh '''
            mvn sonar:sonar \
              -Dsonar.projectKey=admission-form \
              -Dsonar.sources=src \
              -Dsonar.host.url=http://sonarqube:9000 \
              -Dsonar.login=${SONAR_TOKEN}
        '''
    }
}
```

---

## Maintenance

### Backup Jenkins Configuration

```bash
# Linux/macOS
tar -czf jenkins_backup.tar.gz /var/lib/jenkins

# Windows
# Backup: C:\Program Files\Jenkins
```

### Update Plugins

1. Go to **Manage Jenkins** → **Plugin Manager**
2. Updates tab shows available plugin updates
3. Click **Download now and install after restart**
4. Jenkins restarts automatically

### Monitor Build History

1. Go to job → **Trend Report**
2. Shows build history and success rate

---

## Security Best Practices

1. **Enable Authentication**
   - Manage Jenkins → Configure Global Security
   - Select "Jenkins' own user database"

2. **Set Up Authorization**
   - Use "Role-based Authorization Strategy" plugin
   - Assign different roles to users

3. **Secure Credentials**
   - Use Jenkins Credentials for all secrets
   - Never hardcode passwords in Jenkinsfile

4. **Use HTTPS**
   - Configure reverse proxy (Nginx, Apache)
   - Install SSL certificate

5. **Regular Updates**
   - Keep Jenkins and plugins updated
   - Review security advisories

---

## Quick Reference

| Command | Purpose |
|---------|---------|
| `mvn test` | Run all tests |
| `mvn clean` | Clean build directory |
| `mvn install` | Install dependencies |
| `mvn build-helper:parse-version versions:set` | Update version |

---

## Support Resources

- **Jenkins Documentation**: https://www.jenkins.io/doc/
- **GitHub Integration**: https://plugins.jenkins.io/github/
- **Pipeline Documentation**: https://www.jenkins.io/doc/book/pipeline/
- **Email Extension Plugin**: https://plugins.jenkins.io/email-ext/

---

## Next Steps

1. ✅ Install Jenkins
2. ✅ Integrate with GitHub
3. ✅ Create pipeline job
4. ✅ Configure email notifications
5. ✅ Set up webhook
6. ✅ Run first build
7. ✅ Monitor and optimize

---

**Last Updated**: March 24, 2024
**Version**: 1.0.0
