# Jenkins Setup Guide for Library Management System

## Prerequisites

1. Jenkins installed and running (http://localhost:8080)
2. Java 21 JDK installed
3. Maven 3.8+ installed
4. SonarQube server running (http://localhost:9000)
5. Git repository configured

## Step 1: Install Required Jenkins Plugins

1. Go to **Manage Jenkins** > **Manage Plugins**
2. Install the following plugins:
   - **Pipeline**
   - **Git**
   - **Maven Integration**
   - **SonarQube Scanner**
   - **JaCoCo**
   - **HTML Publisher**
   - **Email Extension**
   - **JUnit**

## Step 2: Configure Global Tools

1. Go to **Manage Jenkins** > **Global Tool Configuration**

2. **JDK Configuration:**
   - Name: `JDK21`
   - JAVA_HOME: `/path/to/java-21` (or select "Install automatically")

3. **Maven Configuration:**
   - Name: `Maven3`
   - MAVEN_HOME: `/path/to/maven` (or select "Install automatically")

4. **SonarQube Scanner Configuration:**
   - Name: `SonarQube Scanner`
   - Install automatically or provide path

## Step 3: Configure SonarQube Server

1. Go to **Manage Jenkins** > **Configure System**

2. In **SonarQube servers** section:
   - Click **Add SonarQube**
   - Name: `SonarQube`
   - Server URL: `http://localhost:9000`
   - Server authentication token: (Add your SonarQube token from SonarQube > My Account > Security)

## Step 4: Create Pipeline Job

1. Click **New Item** on Jenkins dashboard
2. Enter job name: `library-management-pipeline`
3. Select **Pipeline** and click **OK**

4. **Pipeline Configuration:**
   - Definition: **Pipeline script from SCM**
   - SCM: **Git**
   - Repository URL: Your Git repository URL
   - Credentials: Add if repository is private
   - Branch: `*/main` or `*/master`
   - Script Path: `Jenkinsfile`

5. Click **Save**

## Step 5: Configure SonarQube Credentials

1. Go to **Manage Jenkins** > **Credentials** > **System** > **Global credentials**
2. Add new credential:
   - Kind: **Secret text**
   - Secret: Your SonarQube token
   - ID: `sonarqube-token`
   - Description: `SonarQube Authentication Token`

## Step 6: Configure Email Notifications (Optional)

1. Go to **Manage Jenkins** > **Configure System**
2. In **Extended E-mail Notification** section:
   - SMTP server: Your SMTP server
   - Default user e-mail suffix: `@yourdomain.com`
   - Configure other email settings as needed

## Step 7: Run the Pipeline

1. Go to your pipeline job
2. Click **Build Now**
3. Monitor the build progress in the console output
4. View test results, coverage reports, and SonarQube analysis

## Pipeline Stages Overview

The Jenkinsfile defines the following stages:

1. **Checkout**: Retrieves code from Git
2. **Build**: Compiles the project
3. **Test**: Runs unit tests and publishes results
4. **Code Coverage**: Generates JaCoCo reports
5. **SonarQube Analysis**: Performs code quality analysis
6. **Package**: Creates JAR artifact
7. **Quality Gate**: Waits for SonarQube quality gate

## Troubleshooting

### Build Fails at SonarQube Stage
- Verify SonarQube server is running
- Check SonarQube token is correct
- Ensure SonarQube scanner is configured

### Tests Fail
- Check Java version (must be 21)
- Verify Maven dependencies are downloaded
- Review test output in console

### Code Coverage Not Generated
- Ensure JaCoCo plugin is installed
- Check that tests are running successfully
- Verify JaCoCo configuration in pom.xml

