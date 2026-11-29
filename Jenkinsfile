pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    environment {
        DOCKERHUB = credentials('dockerhub-cred')
        IMAGE = "${DOCKERHUB_USR}/backend-app"
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-cred',
                    url: 'https://github.com/Mahahammamia/Hammamia-Maha.git'
            }
        }
        stage('Build & Test Maven') {
            steps {
                sh 'mvn clean package'
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest .'
            }
        }
        stage('Docker Push') {
            steps {
                sh 'docker tag backend-app:latest $IMAGE:latest'
                sh 'echo $DOCKERHUB_PSW | docker login -u $DOCKERHUB_USR --password-stdin'
                sh 'docker push $IMAGE:latest'
            }
        }
        stage('Deploiement MySQL') {
            steps {
                sh 'docker network create devops-net || true'
                sh 'docker rm -f mysql || true'
                sh 'docker run -d --name mysql --network devops-net -e MYSQL_ROOT_PASSWORD=root -e MYSQL_DATABASE=devops_db mysql:8.0'
            }
        }
        stage('Deploiement backend-app') {
            steps {
                sh 'docker rm -f backend-app || true'
                sh 'docker pull $IMAGE:latest'
                sh 'docker run -d --name backend-app --network devops-net -p 8081:8081 $IMAGE:latest'
            }
        }
        stage('Verification') {
            steps {
                sh 'sleep 30'
                sh 'docker ps'
                sh 'docker logs backend-app'
            }
        }
    }
}
