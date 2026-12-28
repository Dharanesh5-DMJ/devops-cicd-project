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

        stage('Run Application') {
            steps {
                sh 'java -jar target/devops-cicd-project-1.0.jar'
            }
        }
    }
}
