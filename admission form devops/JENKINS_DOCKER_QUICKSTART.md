# Quick Start: Jenkins with Docker

Complete guide to set up and run Jenkins in Docker containers.

---

## Prerequisites

- Docker installed (https://docs.docker.com/get-docker/)
- Docker Compose installed (https://docs.docker.com/compose/install/)
- Git installed
- Your GitHub repository prepared

---

## Quick Start (5 minutes)

### Step 1: Start Jenkins Stack

```bash
# Navigate to project directory
cd admission form devops

# Start all services
docker-compose up -d

# Verify all containers are running
docker-compose ps
```

Expected output:
```
NAME                COMMAND                  SERVICE             STATUS
jenkins-master      "/sbin/entrypoint.sh …"  jenkins             Up 2 minutes
selenium-hub        "/opt/bin/entry_point…"  selenium-hub        Up 2 minutes
selenium-chrome     "/opt/bin/entry_point…"  chrome              Up 2 minutes
selenium-firefox    "/opt/bin/entry_point…"  firefox             Up 2 minutes
sonarqube          "/opt/sonarqube/docker…"  sonarqube           Up 1 minute
postgres-sonarqube  "docker-entrypoint.sh…"  postgres            Up 2 minutes
nginx-proxy         "/docker-entrypoint.sh"  nginx               Up 1 minute
```

### Step 2: Access Jenkins

Open in browser:
```
http://localhost:8080/jenkins
```

### Step 3: Get Initial Admin Password

```bash
# Retrieve the initial admin password
docker exec jenkins-master cat /var/jenkins_home/secrets/initialAdminPassword

# Copy the password and paste in browser
```

### Step 4: Complete Setup

1. Paste the admin password
2. Click "Install suggested plugins" (wait 5-10 minutes)
3. Create first admin user
4. Complete Setup

---

## Configuration Steps

### Step 1: Configure Jenkins for Project

1. **Manage Jenkins** → **Configure System**

2. **Set GitHub Credentials**
   - Credentials → System → Global credentials
   - Add Credentials:
     - Kind: Username with password
     - Username: Your GitHub username
     - Password: Your GitHub Personal Access Token
     - ID: github-credentials

3. **Configure Email**
   - Email Notification:
     - SMTP server: smtp.gmail.com
     - Username: your-email@gmail.com
     - Password: Your Gmail App Password
     - SMTP Port: 587
     - Use SSL: ✓

### Step 2: Create Pipeline Job

1. **New Item**
   - Name: `admission-form-pipeline`
   - Type: **Pipeline**

2. **Configure**
   - GitHub Project: `https://github.com/your-username/admission-form-devops`
   
3. **Build Triggers**
   - ✓ GitHub hook trigger for GITScm polling

4. **Pipeline**
   - Definition: Pipeline script from SCM
   - SCM: Git
   - Repository URL: `https://github.com/your-username/admission-form-devops.git`
   - Credentials: github-credentials
   - Branch: `*/main`
   - Script Path: `Jenkinsfile`

5. **Save**

### Step 3: Test Build

1. Click **Build Now**
2. Watch progress in **Build History**
3. Check **Console Output** for logs

---

## Access Services

| Service | URL | Username | Password |
|---------|-----|----------|----------|
| Jenkins | `http://localhost:8080/jenkins` | admin | *see setup* |
| SonarQube | `http://localhost:9000/sonarqube` | admin | admin |
| Selenium Hub | `http://localhost:4444` | - | - |
| Chrome VNC | `localhost:7900` | - | secret |
| Firefox VNC | `localhost:7901` | - | secret |

---

## Common Docker Commands

### View Logs

```bash
# Jenkins logs
docker logs jenkins-master

# All services
docker-compose logs -f

# Specific service
docker logs selenium-chrome
```

### Execute Commands in Container

```bash
# Maven command in Jenkins
docker exec jenkins-master mvn --version

# Bash shell in Jenkins
docker exec -it jenkins-master /bin/bash
```

### Complete Cleanup

```bash
# Stop all services
docker-compose down

# Remove all volumes (data)
docker-compose down -v

# Remove images
docker image prune -a
```

---

## Troubleshooting

### Issue: Jenkins won't start

```bash
# View logs
docker logs jenkins-master

# Check if port 8080 is in use
netstat -an | grep 8080 (macOS/Linux)
netstat -ano | findstr :8080 (Windows)

# Kill process on port 8080
lsof -i :8080 | grep -v PID | awk '{print $2}' | xargs kill -9 (macOS/Linux)
```

### Issue: Tests fail in Docker

```bash
# Ensure Selenium containers are running
docker ps | grep selenium

# Check Selenium Hub is accessible
curl http://localhost:4444/wd/hub/status

# View Chrome container logs
docker logs selenium-chrome
```

### Issue: Out of memory

```bash
# Increase Docker resources
# Docker Desktop → Preferences → Resources → Memory
# Set to 4GB or more

# Or in docker-compose.yml:
jenkins:
  environment:
    - JAVA_OPTS=-Xmx4096m -Xms1024m
```

### Issue: GitHub webhook not triggering

```bash
# Verify Jenkins is accessible from GitHub
curl -I http://your-jenkins-url/github-webhook/

# Check firewall rules
# GitHub must be able to reach your Jenkins instance
```

---

## Performance Tuning

### Increase Jenkins Memory

Edit `docker-compose.yml`:
```yaml
jenkins:
  environment:
    - JAVA_OPTS=-Xmx4096m -Xms1024m -XX:+UseParallelGC
```

### Increase Selenium Nodes

Add more Selenium nodes in `docker-compose.yml`:
```yaml
chrome-2:
  image: selenium/node-chrome:latest
  environment:
    - SE_EVENT_BUS_HOST=selenium-hub
  # ... rest of configuration
```

### Enable Docker in Docker (DinD)

Jenkins can build Docker images:
```yaml
jenkins:
  volumes:
    - /var/run/docker.sock:/var/run/docker.sock
```

---

## Backup and Recovery

### Backup Jenkins Data

```bash
# Create backup
docker cp jenkins-master:/var/jenkins_home ./jenkins_backup_$(date +%Y%m%d)

# Or with tar
docker exec jenkins-master tar czf - /var/jenkins_home | gzip > jenkins_backup_$(date +%Y%m%d).tar.gz
```

### Restore Jenkins Data

```bash
# Stop Jenkins
docker-compose down

# Copy backup
cp -r jenkins_backup_20230101 jenkins_home

# Remove named volume
docker volume rm admission-form-devops_jenkins_home

# Create new volume with backup
docker volume create --driver local admission-form-devops_jenkins_home
docker cp jenkins_home/. admission-form-devops_jenkins_home:/.

# Start Jenkins
docker-compose up -d
```

---

## Production Deployment

### Security Considerations

1. **Enable HTTPS**
   - Generate SSL certificate
   - Uncomment SSL configuration in `nginx.conf`
   - Update `docker-compose.yml` volumes for SSL

2. **Secure Jenkins**
   - Enable authentication
   - Set up authorization
   - Disable anonymous access
   - Use API tokens instead of passwords

3. **Network Security**
   - Use private Docker networks
   - Expose only through reverse proxy
   - Implement firewall rules

### Environment Variables

Create `.env` file:
```env
JENKINS_MEMORY=4096m
JENKINS_PORT=8080
SONAR_ADMIN_PASSWORD=strong_password
GITHUB_TOKEN=ghp_xxxxxxxxxxxxx
SMTP_PASSWORD=your_app_password
```

Reference in `docker-compose.yml`:
```yaml
environment:
  - JAVA_OPTS=-Xmx${JENKINS_MEMORY}
  - GITHUB_TOKEN=${GITHUB_TOKEN}
```

### Health Checks

All services include health checks. Monitor:
```bash
# Check service health
docker-compose ps

# More detailed
docker inspect jenkins-master | grep -A 10 '"Health"'
```

---

## Monitoring and Maintenance

### Regular Tasks

- **Weekly**: Check disk space for logs
- **Monthly**: Update plugins and Docker images
- **Quarterly**: Review and optimize pipeline
- **Yearly**: Plan capacity upgrades

### Useful Monitoring

```bash
# Disk usage
docker exec jenkins-master du -sh /var/jenkins_home

# Container stats
docker stats jenkins-master

# Network traffic
docker stats --no-stream
```

---

## Advanced: Multi-branch Pipeline

For multiple branches (develop, staging, main):

```groovy
pipeline {
    trigger: githubPush()
    
    when {
        branch 'main'
    }
    // Pipeline stages
}
```

---

## Support & Documentation

- Jenkins Documentation: https://www.jenkins.io/doc/
- Docker Documentation: https://docs.docker.com/
- Docker Compose: https://docs.docker.com/compose/
- SonarQube: https://docs.sonarqube.org/

---

## Next Steps

1. ✅ Start Docker Compose
2. ✅ Access Jenkins UI
3. ✅ Complete initial setup
4. ✅ Configure GitHub credentials
5. ✅ Create pipeline job
6. ✅ Set up webhook
7. ✅ Run first build
8. ✅ Monitor results

---

## Quick Reference Commands

```bash
# Start services
docker-compose up -d

# Stop services
docker-compose down

# View logs
docker-compose logs -f jenkins

# Execute command
docker exec jenkins-master mvn --version

# Access Jenkins shell
docker exec -it jenkins-master /bin/bash

# Clean everything
docker-compose down -v

# Backup
docker cp jenkins-master:/var/jenkins_home ./backup

# Restore
docker cp ./backup jenkins-master:/var/jenkins_home
```

---

**Last Updated**: March 24, 2024
**Version**: 1.0.0

Ready to run Jenkins! 🚀
