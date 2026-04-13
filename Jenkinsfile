pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    environment {
        IMAGE_NAME = "food-app"
        DOCKERHUB_USER = "Telepathy-004"
    }

    stages {

        stage('Clone') {
            steps {
                git branch: 'main', url: 'https://github.com/Telepathy-004/online-food-ordering-system.git'
            }
        }

        stage('Build & Test') {
            steps {
                bat 'mvn clean package'
            }
        }

        stage('Build Docker Image') {
            steps {
                bat 'docker build -t %IMAGE_NAME% .'
            }
        }

        stage('Tag Image') {
            steps {
                bat 'docker tag %IMAGE_NAME% %DOCKERHUB_USER%/%IMAGE_NAME%'
            }
        }

        stage('Push Image') {
            steps {
                bat 'docker push %DOCKERHUB_USER%/%IMAGE_NAME%'
            }
        }

        stage('Deploy to Kubernetes') {
            steps {
                bat 'kubectl apply -f deployment.yaml'
                bat 'kubectl apply -f service.yaml'
            }
        }
    }
}