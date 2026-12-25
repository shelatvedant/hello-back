pipeline {
    agent any

    options {
        disableConcurrentBuilds()
        buildDiscarder(logRotator(numToKeepStr: '10'))
    }

    triggers {
        // Regarde toutes les 2 minutes environ s'il y a un nouveau commit
        pollSCM('H/2 * * * *')
    }

    stages {
        stage('Compilation') {
            steps {
                // S'arrête à l'étape "build" du Dockerfile
                sh 'docker build --target build .'
            }
        }

        stage('Image Docker') {
            steps {
                sh 'docker build -t hello-back:$BUILD_NUMBER -t hello-back:latest .'
            }
        }

        stage('Déploiement') {
            steps {
                // Démarre aussi la base si elle est arrêtée
                // --wait : échoue si le conteneur ne devient pas "healthy"
                sh '''
                    cd "$APP_DIR"
                    docker compose -f docker-compose.yml -f docker-compose.app.yml \\
                        up -d --no-build --wait --wait-timeout 120 back
                '''
            }
        }
    }

    post {
        success {
            echo "Image hello-back:${env.BUILD_NUMBER} déployée"
        }
        failure {
            echo 'Échec : regarde les lignes ci-dessus pour trouver l\'erreur'
        }
    }
}
