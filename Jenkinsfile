
pipeline {
    agent any

    stages {

        stage('Checkout') {
            steps {
                echo 'Getting code from GitHub'
                checkout scm
            }
        }

        stage('Build') {
            steps {
                echo 'Compiling Java Code'

                bat '''
                    if not exist out mkdir out
                    javac -d out src\\*.java
                    if errorlevel 1 exit /b 1
                '''
            }
        }

        stage('Package') {
            steps {
                echo 'Creating JAR File'

                bat '''
                    jar cfe JavaApplication.jar Main -C out .
                    if errorlevel 1 exit /b 1
                '''
            }
        }

        stage('Archive') {
            steps {
                echo 'Archiving JAR Artifact'

                archiveArtifacts artifacts: 'JavaApplication.jar',
                        fingerprint: true
            }
        }
    }

    post {
        success {
            echo 'CI Pipeline Completed Successfully!'
        }

        failure {
            echo 'Pipeline Failed!'
        }
    }
}
