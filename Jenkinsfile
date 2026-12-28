pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Source code is available in GitHub'
            }
        }

        stage('Build and Test') {
            steps {
                sh 'mvn clean test package'
            }
        }

        stage('Run Application') {
            steps {
                sh 'java -jar target/devops-cicd-project-1.0.jar'
            }
        }
    }
}
