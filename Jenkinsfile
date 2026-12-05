def execCommand(String command) {
    if (isUnix()) {
        sh command
    } else {
        bat command
    }
}

pipeline {
    agent any
    tools { maven 'maven' }
    triggers { githubPush() }
    options {
        disableConcurrentBuilds()
        skipDefaultCheckout()
    }
    stages {
        stage('Checkout') {
            steps { checkout scm }
        }
        stage('Build') {
            steps {
                dir('POV-JAVA') {
                    script { execCommand('mvn -B -DskipTests clean package') }
                }
            }
        }
        stage('Image Docker') {
            steps { script { execCommand('docker build -t lab30-pos:local POV-JAVA') } }
        }
        stage('Déploiement') {
            steps {
                script {
                    int existing = isUnix()
                        ? sh(script: 'docker container inspect test-pos', returnStatus: true)
                        : bat(script: 'docker container inspect test-pos', returnStatus: true)
                    if (existing == 0) {
                        execCommand('docker rm -f test-pos')
                    }
                    execCommand('docker run --name test-pos -d -p 127.0.0.1:8585:8282 lab30-pos:local')
                }
            }
        }
    }
}
