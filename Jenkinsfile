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
