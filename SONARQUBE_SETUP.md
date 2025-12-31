# SonarQube Setup Guide

## Installation

### Step 1: Download and Install SonarQube

1. Download SonarQube from: https://www.sonarqube.org/downloads/
2. Extract the archive
3. Navigate to the `bin` directory

### Step 2: Start SonarQube

**Linux/macOS:**
```bash
./sonar.sh start
```

**Windows:**
```bash
StartSonar.bat
```

### Step 3: Access SonarQube

1. Open browser: http://localhost:9000
2. Default credentials:
   - Username: `admin`
   - Password: `admin`
3. Change password on first login

## Configuration

### Step 1: Create Project Token

1. Log in to SonarQube
2. Go to **My Account** > **Security**
3. Click **Generate Token**
4. Name: `jenkins-token`
5. Type: **Global Analysis Token**
6. Click **Generate**
7. **Copy the token** (you won't see it again!)

### Step 2: Create Project

1. Click **Create Project** > **Manually**
2. Project key: `library-management`
3. Display name: `Library Management System`
4. Click **Set Up**

### Step 3: Configure Analysis

1. Select **Maven** as build tool
2. Follow the instructions to run analysis:
   ```bash
   mvn sonar:sonar \
     -Dsonar.projectKey=library-management \
     -Dsonar.host.url=http://localhost:9000 \
     -Dsonar.login=YOUR_TOKEN
   ```

## Integration with Jenkins

### Step 1: Configure SonarQube in Jenkins

1. Go to **Manage Jenkins** > **Configure System**
2. In **SonarQube servers**:
   - Name: `SonarQube`
   - Server URL: `http://localhost:9000`
   - Server authentication token: (Add the token created above)

### Step 2: Configure SonarQube Scanner

1. Go to **Manage Jenkins** > **Global Tool Configuration**
2. In **SonarQube Scanner**:
   - Name: `SonarQube Scanner`
   - Install automatically (or provide path)

## Quality Gates

SonarQube uses quality gates to determine if code meets quality standards:

- **Pass**: Code quality is acceptable
- **Fail**: Code quality issues need to be addressed

The Jenkins pipeline will wait for the quality gate before proceeding.

## Code Quality Metrics

SonarQube analyzes:
- **Bugs**: Code defects
- **Vulnerabilities**: Security issues
- **Code Smells**: Maintainability issues
- **Coverage**: Test coverage percentage
- **Duplications**: Code duplication

## Viewing Reports

1. Go to your project in SonarQube
2. View:
   - **Overview**: Summary of issues
   - **Issues**: Detailed list of problems
   - **Measures**: Metrics and coverage
   - **Code**: Source code with highlighted issues

## Troubleshooting

### SonarQube Won't Start
- Check Java version (requires Java 11+)
- Verify port 9000 is not in use
- Check logs in `logs/sonar.log`

### Analysis Fails
- Verify SonarQube server is accessible
- Check token is correct
- Ensure project key matches configuration

### Quality Gate Always Fails
- Review quality gate conditions
- Fix code issues reported
- Increase test coverage if needed

