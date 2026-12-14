pipeline {
    agent any
    tools {
        maven "Maven3"
    }

    stages {

        stage('Checkout') {
            steps {
                echo 'Downloading source code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Building Maven Project'
                bat 'mvn clean compile'
            }
        }

        stage('Run Selenium Tests') {
            steps {
                echo 'Executing Selenium Test Cases'
                bat 'mvn test'
            }
        }

        stage('Test Reports') {
            steps {
                junit 'target/surefire-reports/*.xml'
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline Completed Successfully!'
        }

        failure {
            echo 'CI Pipeline Failed!'
        }

        always {
            echo 'Pipeline Execution Finished'
        }
    }
}