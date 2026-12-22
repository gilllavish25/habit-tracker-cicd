# 🚀 Habit Tracker — End-to-End DevOps CI/CD & GitOps

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-Application-6DB33F?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Docker-Containerization-2496ED?style=for-the-badge&logo=docker" />
  <img src="https://img.shields.io/badge/Jenkins-CI%2FCD-D24939?style=for-the-badge&logo=jenkins" />
  <img src="https://img.shields.io/badge/Kubernetes-K3s-326CE5?style=for-the-badge&logo=kubernetes" />
  <img src="https://img.shields.io/badge/Argo%20CD-GitOps-EF7B4D?style=for-the-badge&logo=argo" />
</p>

<p align="center">
  <b>A complete DevOps implementation demonstrating automated CI/CD, code quality analysis, containerization, Kubernetes orchestration, Helm deployment and GitOps using Argo CD.</b>
</p>

---

# 🌐 LIVE APPLICATION — TRY IT NOW!

<p align="center">
  <a href="http://13.234.19.85:30080">
    <img src="https://img.shields.io/badge/🚀%20OPEN%20LIVE%20HABIT%20TRACKER-00A86B?style=for-the-badge&logoColor=white" />
  </a>
</p>

<p align="center">
  <b>Live Demo:</b>
  <a href="http://13.234.19.85:30080">http://13.234.19.85:30080</a>
</p>

**Deployment:** AWS EC2 | K3s Kubernetes | Helm | Docker

---

## 📌 Project Overview

Habit Tracker is a Java Spring Boot application deployed through an automated DevOps pipeline.

The project demonstrates how application source code can be built, tested, analyzed, containerized and deployed using modern DevOps practices.

Jenkins automates the CI/CD workflow, SonarQube Cloud performs code quality analysis, Docker packages the application, Kubernetes manages the deployment, Helm manages Kubernetes resources and Argo CD implements GitOps synchronization.

## 🎯 Project Objectives

- Develop and deploy a Java Spring Boot application.
- Implement application containerization using Docker.
- Maintain source code and deployment configuration using GitHub.
- Automate build and testing using Jenkins.
- Integrate SonarQube Cloud for code quality analysis.
- Automate Docker image publishing to Docker Hub.
- Deploy the application on Kubernetes using K3s.
- Manage Kubernetes deployments using Helm.
- Implement GitOps continuous delivery using Argo CD.
- Make the application publicly accessible through AWS EC2.

## 🛠️ Technology Stack

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| Spring Boot | Backend framework |
| Maven | Build and dependency management |
| Git & GitHub | Version control |
| Jenkins 2.580.3 | CI/CD automation |
| SonarQube Cloud | Code quality analysis |
| Docker | Containerization |
| Docker Hub | Image registry |
| K3s Kubernetes | Container orchestration |
| Helm 4.3.3 | Kubernetes package management |
| Argo CD | GitOps deployment |
| AWS EC2 | Cloud infrastructure |
| Ubuntu 26.04 LTS | Server operating system |

## 🏗️ Architecture

```mermaid
flowchart TD
    A[Developer] --> B[GitHub Repository]
    B --> C[Jenkins CI/CD]
    C --> D[Maven Build and Tests]
    D --> E[SonarQube Cloud]
    E --> F[Quality Gate]
    F --> G[Docker Image Build]
    G --> H[Docker Hub]
    H --> I[K3s Kubernetes]
    J[Helm Chart in GitHub] --> K[Argo CD]
    K --> I
    I --> L[Habit Tracker Live Application]
```

### CI/CD Workflow

1. Developer maintains application code in GitHub.
2. Jenkins checks out the latest source code.
3. Maven builds the application and executes tests.
4. SonarQube Cloud analyzes the source code.
5. Jenkins evaluates the Quality Gate.
6. Docker builds the application image.
7. Jenkins pushes the image to Docker Hub.
8. K3s Kubernetes runs the containerized application.
9. Helm manages the Kubernetes deployment.
10. Argo CD monitors GitHub and synchronizes Kubernetes resources.

## ✨ Application Features

- Create new habits.
- View daily habits.
- Mark habits as completed.
- Track current streaks.
- Track longest streaks.
- View habit statistics.
- Delete existing habits.

**Note:** The current application uses in-memory storage. Habit records are not permanently persisted across application restarts.

## 📂 Repository Structure

```text
habit-tracker-cicd/
│
├── src/
│   ├── main/
│   └── test/
│
├── helm/
│   └── habit-tracker/
│       ├── Chart.yaml
│       ├── values.yaml
│       └── templates/
│           ├── deployment.yaml
│           ├── service.yaml
│           └── NOTES.txt
│
├── pom.xml
├── Dockerfile
├── Jenkinsfile
├── sonar-project.properties
├── .dockerignore
├── .gitignore
└── README.md
```

## ⚙️ Jenkins CI/CD Pipeline

**Pipeline Job:** `HabitApp-CI-CD`

Jenkins automates the following pipeline stages:

| Stage | Description |
|---|---|
| Checkout | Retrieves source code from GitHub |
| Verify Tools | Verifies Java, Maven and Docker |
| Build and Unit Tests | Executes Maven clean verify |
| SonarCloud Analysis | Performs static code analysis |
| Quality Gate | Waits for the SonarQube analysis result |
| Docker Image Build | Builds Docker container images |
| Push to Docker Hub | Publishes versioned and latest images |

The Jenkins pipeline was successfully executed, including automated Docker Hub image publishing.

## 🔍 SonarQube Cloud Integration

SonarQube Cloud is integrated with Jenkins for static code analysis.

- Project: Habit Tracker
- Organization: `gilllavish25`
- Project Key: `gilllavish25_habit-tracker-cicd`
- Analysis: Maven-based scanner
- Quality Gate: Enforced through pipeline polling

**SonarQube Dashboard:**

https://sonarcloud.io/project/overview?id=gilllavish25_habit-tracker-cicd

## 🐳 Docker and Docker Hub

The application is packaged into a Docker image and published automatically through Jenkins.

**Docker Hub Repository:**

https://hub.docker.com/r/gilllavish25/habit-tracker

**Image:**

```text
gilllavish25/habit-tracker:latest
```

The pipeline also publishes commit-specific image tags for version tracking.

## ☸️ Kubernetes Deployment

The application is deployed using K3s Kubernetes on AWS EC2.

**Cluster Details:**

| Component | Configuration |
|---|---|
| Distribution | K3s |
| Kubernetes version | v1.37.4+k3s1 |
| Namespace | habitapp |
| Deployment | habitapp |
| Replicas | 1 |
| Service Type | NodePort |
| NodePort | 30080 |
| Container Port | 8080 |

**Live Kubernetes Application:**

http://13.234.19.85:30080

The Kubernetes deployment was verified with a Ready pod and successful HTTP 200 response.

## 📦 Helm Deployment

Helm is used to package and manage the Kubernetes application deployment.

**Helm Version:** 4.3.3

**Chart Location:** `helm/habit-tracker`

Validate the chart:

```bash
helm lint helm/habit-tracker
```

Deploy the application:

```bash
helm upgrade --install habitapp helm/habit-tracker \
  --namespace habitapp \
  --create-namespace \
  --wait \
  --timeout 5m
```

Check deployment:

```bash
kubectl get pods -n habitapp
kubectl get deployments -n habitapp
kubectl get services -n habitapp
```

The Helm release was successfully deployed.

## 🔄 Argo CD GitOps

Argo CD automates synchronization between the GitHub repository and Kubernetes.

**Configuration:**

| Setting | Value |
|---|---|
| Application | habitapp |
| Repository | GitHub |
| Branch | main |
| Helm Path | helm/habit-tracker |
| Namespace | habitapp |
| Sync Policy | Automated |
| Self-Heal | Enabled |
| Prune | Disabled |

**Verified Results:**

- Sync Status: Synced
- Health Status: Healthy

Argo CD successfully synchronized the application from GitHub to Kubernetes.

## ☁️ AWS Infrastructure

The project runs on an AWS EC2 Ubuntu server.

| Service | Port |
|---|---:|
| Direct Java application | 8080 |
| Docker application | 8081 |
| Jenkins | 8082 |
| Kubernetes application | 30080 |
| Kubernetes API | 6443 |

**Public Application Endpoint:**

http://13.234.19.85:30080

Administrative services should remain restricted to authorized IP addresses.

## ✅ Project Verification

| Verification | Result |
|---|---|
| GitHub source code push | Successful |
| Jenkins Build #1 | SUCCESS |
| Jenkins Build #2 | SUCCESS |
| Jenkins Build #3 | SUCCESS |
| SonarCloud pipeline integration | Successful |
| Docker Hub publishing | Successful |
| K3s node | Ready |
| Helm chart validation | Passed |
| Helm deployment | Successful |
| Kubernetes pod | Running |
| Kubernetes HTTP test | HTTP 200 |
| Argo CD synchronization | Synced |
| Argo CD health | Healthy |
| Public Kubernetes application | Verified |


## 👨‍💻 Author

**Lavish Gill**

DevOps Project — Habit Tracker CI/CD and GitOps Automation

---

<p align="center">
  <b>Built with ❤️ using DevOps tools and cloud technologies.</b>
</p>

<p align="center">
  <b>Automate. Deploy. Monitor. Improve.</b>
</p>
