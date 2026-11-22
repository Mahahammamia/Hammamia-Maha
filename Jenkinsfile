pipeline {
    agent any
    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }
    stages {
        stage('Checkout') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-cred',
                    url: 'https://github.com/Mahahammamia/Hammamia-Maha.git'
            }
        }
        stage('Build Maven') {
            steps {
                sh 'mvn clean compile'
            }
        }
    }
}
