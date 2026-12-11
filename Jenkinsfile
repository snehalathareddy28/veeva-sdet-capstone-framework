pipeline {
    agent any
    stages {
        stage('Build & Compile') {
            steps {
                sh 'mvn clean test-compile'
            }
        }
        stage('API CRUD & Schema Suite') {
            steps {
                sh 'mvn test -pl api-tests'
            }
        }
        stage('UI BDD Smoke Suite') {
            steps {
                sh 'mvn test -pl ui-bdd-tests -Psmoke -Dheadless=true'
            }
        }
    }
    post {
        always {
            archiveArtifacts artifacts: '**/target/cucumber-reports/**', allowEmptyArchive: true
        }
    }
}
