
pipeline {
    agent any

    stages {
        stage('Build & Compile') {
            steps {
                bat 'mvn clean test-compile'
            }
        }

        stage('API CRUD & Schema Suite') {
            steps {
                bat 'mvn test -pl api-tests -am'
            }
        }

        stage('UI BDD Smoke Suite') {
            steps {
                bat 'mvn test -pl ui-bdd-tests -am -Psmoke -Dheadless=true'
            }
        }
    }

    post {
        always {
            archiveArtifacts artifacts: '**/target/cucumber-reports/**',
                             allowEmptyArchive: true
        }
    }
}
