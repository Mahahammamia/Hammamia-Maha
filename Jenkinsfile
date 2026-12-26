pipeline {
    agent any

    tools {
        jdk 'JAVA_HOME'
        maven 'M2_HOME'
    }

    environment {
        SCANNER_HOME = tool 'SonarScanner'
        DOCKERHUB    = credentials('dockerhub-cred')
    }

    stages {

        stage('Checkout') {
            steps {
                git branch: 'main',
                    credentialsId: 'github-cred',
                    url: 'https://github.com/Mahahammamia/Hammamia-Maha.git'
            }
        }

        stage('Infrastructure (MySQL + SonarQube)') {
            steps {
                sh 'docker compose up -d mysql sonarqube'
                // Attendre que SonarQube soit pret (jusqu'a 5 minutes)
                sh '''
                    for i in $(seq 1 60); do
                      if curl -s http://localhost:9000/api/system/status | grep -q '"status":"UP"'; then
                        echo "SonarQube est pret"; exit 0
                      fi
                      sleep 5
                    done
                    echo "SonarQube n'a pas demarre"; exit 1
                '''
            }
        }

        stage('Backend - Build') {
            steps {
                dir('backend') {
                    sh 'mvn clean compile'
                }
            }
        }

        stage('Backend - Tests') {
            steps {
                dir('backend') {
                    // Tests unitaires JUnit 5 + Mockito, couverture mesuree par JaCoCo
                    sh 'mvn test'
                }
            }
            post {
                always {
                    junit 'backend/target/surefire-reports/*.xml'
                }
            }
        }

        stage('Frontend - Tests') {
            steps {
                dir('frontend') {
                    // Tests Angular (Vitest) + couverture, dans un conteneur Node.js
                    sh '''
                        docker run --rm -u $(id -u):$(id -g) \
                          -e HOME=/tmp -e npm_config_cache=/tmp/.npm \
                          -v "$PWD":/app -w /app node:22-alpine \
                          sh -c "npm ci --no-audit --no-fund && npx ng test --watch=false --coverage"
                    '''
                }
            }
        }

        stage('SonarQube Backend') {
            steps {
                dir('backend') {
                    withSonarQubeEnv('SonarQube') {
                        sh 'mvn sonar:sonar'
                    }
                }
            }
        }

        stage('Quality Gate Backend') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('SonarQube Frontend') {
            steps {
                dir('frontend') {
                    withSonarQubeEnv('SonarQube') {
                        // sonar.qualitygate.wait=true : echoue si le Quality Gate du frontend est FAILED
                        sh '$SCANNER_HOME/bin/sonar-scanner'
                    }
                }
            }
        }

        stage('Package Backend') {
            steps {
                dir('backend') {
                    sh 'mvn package -DskipTests'
                }
            }
        }

        stage('Docker Build') {
            steps {
                sh 'docker build -t backend-app:latest backend'
                sh 'docker build -t frontend-app:latest frontend'
            }
        }

        stage('Docker Push') {
            steps {
                sh 'echo $DOCKERHUB_PSW | docker login -u $DOCKERHUB_USR --password-stdin'
                sh 'docker tag backend-app:latest $DOCKERHUB_USR/backend-app:latest'
                sh 'docker tag frontend-app:latest $DOCKERHUB_USR/frontend-app:latest'
                sh 'docker push $DOCKERHUB_USR/backend-app:latest'
                sh 'docker push $DOCKERHUB_USR/frontend-app:latest'
            }
		                // Images de l'infrastructure (MySQL + SonarQube) publiees sur Docker Hub
                sh 'docker tag mysql:8.0 $DOCKERHUB_USR/mysql-hammamia:8.0'
                sh 'docker tag sonarqube:community $DOCKERHUB_USR/sonarqube-hammamia:community'
                sh 'docker push $DOCKERHUB_USR/mysql-hammamia:8.0'
                sh 'docker push $DOCKERHUB_USR/sonarqube-hammamia:community'
        }

        stage('Deploiement') {
            steps {
                // Supprime les anciens conteneurs (ateliers precedents) puis relance l'application
                sh 'docker rm -f backend-app frontend-app || true'
                sh 'docker compose up -d backend frontend'
            }
        }

        stage('Verification') {
            steps {
                sh 'sleep 40'
                sh 'docker ps'
                sh 'docker logs --tail 30 backend-app'
                sh 'curl -s -o /dev/null -w "Backend  /projet/all : HTTP %{http_code}\\n" http://localhost:8081/projet/all'
                sh 'curl -s -o /dev/null -w "Frontend /           : HTTP %{http_code}\\n" http://localhost:4200/'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'backend/target/*.jar', fingerprint: true
        }
    }
}
