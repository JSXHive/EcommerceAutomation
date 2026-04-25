pipeline {
    agent any

    tools {
        maven 'Maven-3.8.1'
        jdk 'JDK-11'
    }

    environment {
        // Environment variables
        MAVEN_OPTS = '-Xmx2048m'
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                echo 'Code checked out successfully'
            }
        }

        stage('Clean Workspace') {
            steps {
                cleanWs()
                echo 'Workspace cleaned'
            }
        }

        stage('Install Dependencies') {
            steps {
                sh 'mvn clean install -DskipTests'
                echo 'Dependencies installed'
            }
        }

        stage('Run Tests') {
            parallel {
                stage('Chrome Tests') {
                    steps {
                        sh 'mvn test -DsuiteXmlFile=testng.xml -Dbrowser=chrome'
                    }
                }
                stage('Firefox Tests') {
                    steps {
                        sh 'mvn test -DsuiteXmlFile=testng.xml -Dbrowser=firefox'
                    }
                }
                stage('Edge Tests') {
                    steps {
                        sh 'mvn test -DsuiteXmlFile=testng.xml -Dbrowser=edge'
                    }
                }
            }
        }

        stage('Generate Reports') {
            steps {
                publishHTML([
                    reportDir: 'test-output/reports',
                    reportFiles: 'ExtentReport_*.html',
                    reportName: 'Extent Report',
                    reportTitles: 'Test Execution Report'
                ])
            }
        }

        stage('Archive Artifacts') {
            steps {
                archiveArtifacts artifacts: 'test-output/**/*', fingerprint: true
            }
        }
    }

    post {
        always {
            echo 'Test execution completed'
            emailext(
                subject: "Test Execution Report - ${env.JOB_NAME} - ${env.BUILD_NUMBER}",
                body: "Please find the test execution report attached.\n\nBuild URL: ${env.BUILD_URL}",
                to: 'qa-team@company.com',
                attachmentsPattern: 'test-output/reports/*.html'
            )
        }
        success {
            echo 'Pipeline executed successfully!'
        }
        failure {
            echo 'Pipeline execution failed!'
        }
    }
}