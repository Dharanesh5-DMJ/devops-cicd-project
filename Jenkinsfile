pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Source code checked out from GitHub'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean test package'
            }
        }

        stage('SonarQube Analysis') {
            steps {
                withSonarQubeEnv('SonarQube') {
                    sh '''
                    mvn org.sonarsource.scanner.maven:sonar-maven-plugin:3.11.0.3922:sonar \
                    -Dsonar.projectKey=devops-cicd-project \
                    -Dsonar.projectName=devops-cicd-project
                    '''
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t devops-cicd-app:1.0 .'
            }
        }

        stage('Docker Run') {
            steps {
                sh '''
                docker rm -f devops-cicd-container || true
                docker run --name devops-cicd-container devops-cicd-app:1.0
                '''
            }
        }
    }
}
