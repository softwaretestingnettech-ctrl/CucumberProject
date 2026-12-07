pipeline {
 agent any
 stages {
 stage('Checkout') {
 steps {
 echo 'Fetching code from GitHub'
 checkout scm
 }
 }stage('Build') {
 steps {
 echo 'Building Maven project'
 bat 'mvn clean compile'
 }
 }
 stage('Test') {
 steps {
 echo 'Executing TestNG test cases'
 bat 'mvn test'
 }
 }
 }
 post {
 success {
 echo 'Build Successful!'

}
 failure {
 echo 'Build Failed!'
 }
 always {
 echo 'Pipeline Execution Completed'
 }
 }
}