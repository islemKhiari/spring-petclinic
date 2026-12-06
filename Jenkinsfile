pipeline {
    agent any

    tools {
        // Vérifie que le nom 'Maven' correspond à celui configuré dans Administrer Jenkins -> Tools
        maven 'M2_HOME'
    }

    stages {
        stage('GIT') {
            steps {
                // Remplace par l'URL de ton dépôt GitHub et ta branche (main ou master)
                git branch: 'main', url: 'https://github.com/islemKhiari/spring-petclinic'
            }
        }

        stage('Build') {
            steps {
                sh 'mvn clean compile'
            }
        }

        stage('Tests & JaCoCo') {
            steps {
                // Exécute les tests unitaires (y compris OwnerUnitTests) et génère target/site/jacoco/jacoco.xml
                sh 'mvn test -Dtest="!*IntegrationTests"'
            }
        }

        stage('SonarQube') {
            steps {
                withSonarQubeEnv('sq1_server') {
                    sh 'mvn org.sonarsource.scanner.maven:sonar-maven-plugin:sonar'
                }
            }
        }

        stage('Quality Gate') {
            steps {
                timeout(time: 5, unit: 'MINUTES') {
                    waitForQualityGate abortPipeline: true
                }
            }
        }

        stage('Package') {
            steps {
                sh 'mvn package -DskipTests'
            }
        }
    }
}
