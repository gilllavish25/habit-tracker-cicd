pipeline {
    agent any

    options {
        skipDefaultCheckout(true)
        timestamps()
        disableConcurrentBuilds()
    }

    environment {
        APP_IMAGE = 'gilllavish25/habit-tracker'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'git log -1 --oneline'
            }
        }

        stage('Verify Tools') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
                sh 'docker --version'
            }
        }

        stage('Build and Unit Tests') {
            steps {
                sh 'mvn -B clean verify'
            }
        }

        stage('SonarCloud Analysis and Quality Gate') {
            steps {
                withSonarQubeEnv('SonarCloud') {
                    withCredentials([string(
                        credentialsId: 'sonarcloud-token',
                        variable: 'SONAR_TOKEN'
                    )]) {
                        sh '''
                            mvn -B sonar:sonar \
                              -Dsonar.projectKey=gilllavish25_habit-tracker-cicd \
                              -Dsonar.organization=gilllavish25 \
                              -Dsonar.host.url=https://sonarcloud.io \
                              -Dsonar.qualitygate.wait=true \
                              -Dsonar.qualitygate.timeout=300
                        '''
                    }
                }
            }
        }

        stage('Docker Image Build') {
            steps {
                script {
                    env.IMAGE_TAG = sh(
                        script: 'git rev-parse --short HEAD',
                        returnStdout: true
                    ).trim()
                }

                sh '''
                    docker build \
                      -t habit-tracker:${IMAGE_TAG} \
                      -t ${APP_IMAGE}:${IMAGE_TAG} \
                      -t ${APP_IMAGE}:latest .
                '''
            }
        }

        stage('Push to Docker Hub') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'dockerhub-creds',
                    usernameVariable: 'DOCKERHUB_USERNAME',
                    passwordVariable: 'DOCKERHUB_PASSWORD'
                )]) {
                    sh '''
                        set +x
                        printf '%s' "$DOCKERHUB_PASSWORD" |
                          docker login --username "$DOCKERHUB_USERNAME" --password-stdin

                        docker push "$APP_IMAGE:$IMAGE_TAG"
                        docker push "$APP_IMAGE:latest"

                        docker logout
                    '''
                }
            }
        }

        stage('GitOps Update') {
            steps {
                withCredentials([usernamePassword(
                    credentialsId: 'github-deploy-token',
                    usernameVariable: 'GIT_USERNAME',
                    passwordVariable: 'GIT_TOKEN'
                )]) {
                    sh '''
                        set +x
                        set -eu

                        ASKPASS="$(mktemp)"
                        TMP_DIR="$(mktemp -d)"
                        trap 'rm -f "$ASKPASS"; rm -rf "$TMP_DIR"' EXIT

                        cat > "$ASKPASS" <<'EOF'
#!/bin/sh
case "$1" in
    *Username*) printf '%s\n' "$GIT_USERNAME" ;;
    *Password*) printf '%s\n' "$GIT_TOKEN" ;;
    *) exit 1 ;;
esac
EOF
                        chmod 700 "$ASKPASS"
                        export GIT_ASKPASS="$ASKPASS"
                        export GIT_TERMINAL_PROMPT=0

                        git clone --branch main https://github.com/gilllavish25/habit-tracker-cicd.git "$TMP_DIR/repo"
                        cd "$TMP_DIR/repo"

                        git config user.name "Lavish Gill"
                        git config user.email "lavishgill25@gmail.com"

                        sed -i "s/^  tag: .*/  tag: ${IMAGE_TAG}/" helm/habit-tracker/values.yaml

                        git diff --check
                        git add helm/habit-tracker/values.yaml

                        if git diff --cached --quiet; then
                            echo "Helm image tag is already up to date."
                        else
                            git commit -m "chore(gitops): deploy ${IMAGE_TAG} [skip ci]"
                            git push origin main
                        fi
                    '''
                }
            }
        }

    }

    post {
        always {
            junit testResults: 'target/surefire-reports/*.xml',
                  allowEmptyResults: true

            archiveArtifacts artifacts: 'target/*.jar',
                             fingerprint: true,
                             allowEmptyArchive: true
        }

        success {
            echo 'HabitApp CI/CD pipeline completed successfully!'
        }

        failure {
            echo 'Pipeline failed. Check the console output.'
        }
    }
}
