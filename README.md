# 🚀 Habit Tracker – End-to-End DevOps CI/CD & GitOps Project

<p align="center">
  <b>Building, Automating, Deploying and Managing a Cloud-Native Application</b>
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange?style=for-the-badge&logo=openjdk" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.3.4-brightgreen?style=for-the-badge&logo=springboot" />
  <img src="https://img.shields.io/badge/Docker-Containerization-blue?style=for-the-badge&logo=docker" />
  <img src="https://img.shields.io/badge/Jenkins-CI%2FCD-red?style=for-the-badge&logo=jenkins" />
  <img src="https://img.shields.io/badge/Kubernetes-K3s-blue?style=for-the-badge&logo=kubernetes" />
  <img src="https://img.shields.io/badge/ArgoCD-GitOps-orange?style=for-the-badge&logo=argo" />
</p>

---

## 🌐 Live Application

**[🚀 Open Habit Tracker Application](http://13.234.19.85/)**

A cloud-hosted habit management application deployed on AWS EC2 using Kubernetes.

---

## 📌 About the Project

Habit Tracker is a Java Spring Boot application built and deployed using an end-to-end DevOps CI/CD and GitOps workflow.

The project demonstrates how modern DevOps tools work together to automate application building, testing, code quality analysis, Docker image publishing, Kubernetes deployment and continuous delivery.

The application uses PostgreSQL for persistent data storage and runs with multiple Kubernetes replicas for improved availability.

**The main objective:** Build a complete automated deployment workflow that takes application code from GitHub to a live cloud environment with minimal manual intervention.

## ✨ Application Features

- ➕ Create and manage daily habits.
- ✅ Mark habits as completed.
- 🔥 Track current and longest streaks.
- 📊 View habit statistics.
- 🗑️ Delete existing habits.
- 💾 Persist habit records using PostgreSQL.

## 🛠️ Technology Stack

| Technology | Implementation |
|---|---|
| Java 21 | Application development |
| Spring Boot | Backend framework |
| Maven | Build and testing |
| PostgreSQL 16 | Persistent database |
| Git & GitHub | Source code management |
| Jenkins | CI/CD automation |
| SonarCloud | Code quality analysis |
| Docker | Containerization |
| Docker Hub | Image registry |
| Kubernetes (K3s) | Container orchestration |
| Helm | Kubernetes package management |
| Argo CD | GitOps continuous delivery |
| AWS EC2 | Cloud infrastructure |
| Ubuntu | Server operating system |

## 🏗️ Project Architecture

```mermaid
flowchart TD
    A[Developer] --> B[GitHub Repository]
    B --> C[Jenkins CI/CD]
    C --> D[Maven Build & Tests]
    D --> E[SonarCloud Analysis]
    E --> F[Quality Gate]
    F --> G[Docker Build]
    G --> H[Docker Hub]
    C --> I[GitOps Update]
    I --> J[Argo CD]
    J --> K[K3s Kubernetes]
    K --> O["Traefik Ingress (HTTP 80)"]
    O --> P["Kubernetes Service (NodePort 30080)"]
    P --> L[Spring Boot Application]
    L --> M[PostgreSQL Database]
    M --> N[Persistent Storage]
```

## ⚙️ CI/CD Pipeline

The Jenkins pipeline automates the application delivery process.

| Stage | Description |
|---|---|
| Checkout | Retrieves source code from GitHub |
| Build | Compiles the Spring Boot application |
| Testing | Executes automated Maven tests |
| SonarCloud | Performs static code analysis |
| Quality Gate | Checks code quality conditions |
| Docker Build | Creates the application image |
| Docker Push | Publishes images to Docker Hub |
| GitOps Update | Updates the deployment image tag |
| Deployment | Argo CD synchronizes Kubernetes resources |

**Latest verified Jenkins result: `SUCCESS`**

## 🔍 Code Quality – SonarCloud

SonarCloud is integrated into the Jenkins pipeline to analyze source code and enforce Quality Gate conditions.

- Organization: `gilllavish25`
- Project: `gilllavish25_habit-tracker-cicd`

**[View SonarCloud Dashboard](https://sonarcloud.io/project/overview?id=gilllavish25_habit-tracker-cicd)**

## 🐳 Docker & Docker Hub

The application is packaged using a multi-stage Docker build.

- Java 21 build environment.
- Lightweight Java runtime image.
- Non-root container execution.
- Commit-specific image tagging.
- Automated image publishing through Jenkins.

**[View Docker Hub Repository](https://hub.docker.com/r/gilllavish25/habit-tracker)**

Image repository:

`gilllavish25/habit-tracker`

## ☸️ Kubernetes Deployment

The application is deployed on K3s Kubernetes running on AWS EC2.

| Component | Configuration |
|---|---|
| Namespace | habitapp |
| Deployment | habitapp |
| Application replicas | 2 |
| Container port | 8080 |
| Service type | NodePort |
| Kubernetes NodePort (internal Service) | 30080 |
| Database | PostgreSQL 16 |
| Persistent storage | 2 GiB |
| Storage class | local-path |

### Reliability and Resource Management

- Kubernetes readiness and liveness probes.
- Configured CPU and memory requests and limits.
- Multiple application replicas.
- Rolling deployment updates.
- PostgreSQL persistent volume.
- Application health monitoring.

## 📦 Helm Deployment

Helm manages the Kubernetes application configuration and deployment.

Chart location:

`helm/habit-tracker`

Useful commands:

```bash
helm lint helm/habit-tracker

helm list -n habitapp

kubectl get pods,svc,pvc -n habitapp
```

## 🔄 GitOps with Argo CD

Argo CD continuously monitors the GitHub repository and synchronizes the desired application configuration with the Kubernetes cluster.

**Configuration:**

- Application: `habitapp`
- Branch: `main`
- Helm chart: `helm/habit-tracker`
- Namespace: `habitapp`
- Automated synchronization: Enabled
- Self-healing: Enabled

**Latest verified deployment:**

- Sync Status: `Synced`
- Health Status: `Healthy`
- Stable application image: `33663c3`

## 📊 Project Verification

| Verification | Result |
|---|---|
| GitHub source update | Successful |
| Jenkins CI/CD pipeline | SUCCESS |
| Docker Hub image publishing | Successful |
| GitOps repository update | Successful |
| Argo CD synchronization | Synced |
| Argo CD health | Healthy |
| Kubernetes application replicas | 2 Running |
| PostgreSQL pod | Running |
| PostgreSQL PVC | Bound |
| Kubernetes rollout | Successful |
| Resource metrics | Available |
| Public application | Verified |

## 📂 Repository Structure

```text
habit-tracker-cicd/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
│
├── helm/
│   └── habit-tracker/
│       ├── Chart.yaml
│       ├── values.yaml
│       └── templates/
│
├── Dockerfile
├── Jenkinsfile
├── pom.xml
├── sonar-project.properties
├── .dockerignore
├── .gitignore
└── README.md
```

## ☁️ AWS Infrastructure

The complete application is hosted on an AWS EC2 Ubuntu server.

| Service | Port |
|---|---|
| Spring Boot | 8080 |
| Jenkins | 8082 |
| Traefik Ingress (public HTTP) | 80 |
| Kubernetes NodePort (internal Service) | 30080 |
| Kubernetes API | 6443 |

Administrative ports should be restricted to authorized IP addresses.

---

## 👨‍💻 Author

**Lavish Gill**

Computer Science Student | Aspiring DevOps Engineer

GitHub: [@gilllavish25](https://github.com/gilllavish25)

---

<p align="center">
  <b>🚀 Automate. Deploy. Monitor. Improve.</b>
</p>

<p align="center">
  <i>Learning by building real-world DevOps projects.</i>
</p>
