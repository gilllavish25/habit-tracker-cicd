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
            echo 'HabitApp CI pipeline completed successfully!'
        }

        failure {
            echo 'HabitApp CI pipeline failed. Check the build logs.'
        }
    }
}
